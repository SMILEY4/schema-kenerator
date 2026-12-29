## STATUS: tests written (see "Tests added" section at the very bottom). Fixing is the next step.

# Schema-Kenerator — Analysis Findings (untracked scratch notes)

Working notes from a deep-dive analysis session. Not meant for publication; kept at repo root
(untracked in git unless explicitly added) purely so findings aren't lost between sessions.
Delete/move into actual issues once triaged/fixed.

Status legend: `[ ]` open, `[x]` fixed, `[~]` investigated further / downgraded.

## Pass 1 findings (confirmed with experiments)

### 1. [CRITICAL] Module dependency scope: `implementation` should be `api`
- **Where**: every `build.gradle.kts` that does `implementation(project(":schema-kenerator-core"))`
  (i.e. ALL modules), plus `schema-kenerator-serialization` -> `schema-kenerator-jsonschema`,
  `schema-kenerator-jackson-jsonschema` -> `jackson`+`jsonschema`, `schema-kenerator-jackson-swagger`
  -> `jackson`+`swagger`, `schema-kenerator-validation-swagger` -> `swagger`.
- **Problem**: public API of every module exposes types from these dependencies directly in
  function signatures (e.g. `fun TypeDataGroup.generateJsonSchema()`), but the dependency is
  declared `implementation()` not `api()`.
- **Evidence**: generated Gradle Module Metadata for `schema-kenerator-jsonschema`:
  - `apiElements` variant (used for consumers' compile classpath) depends on ONLY `kotlin-stdlib`.
  - `schema-kenerator-core` only appears in `runtimeElements`.
  - Confirmed via: `./gradlew :schema-kenerator-jsonschema:generateMetadataFileForMavenPublication`
    then inspect `schema-kenerator-jsonschema/build/publications/maven/module.json`.
  - Also visible in plain Maven POM (`pom-default.xml`): core/jsonschema listed with `<scope>runtime</scope>`.
- **Impact**: a consumer adding only `implementation("io.github.smiley4:schema-kenerator-jsonschema:...")`
  gets a compile error (unresolved reference to `TypeDataGroup` etc.) unless they also explicitly
  add `schema-kenerator-core`. This directly undermines the "pick only what you need" module design
  goal. Project's own `tests/` and `examples/` build files manually list every module — looks like an
  existing workaround for this exact issue rather than a deliberate design choice.
- **Fix**: change the relevant `implementation(project(...))` declarations to `api(project(...))`
  wherever the dependency's types appear in the module's public API (effectively: core everywhere,
  jsonschema in serialization, jackson+jsonschema in jackson-jsonschema, jackson+swagger in
  jackson-swagger, swagger in validation-swagger).

### 2. [BUG] `JacksonPropertyStep` mishandles `@JsonProperty` default/sentinel values
- **Where**: `schema-kenerator-jackson/.../JacksonPropertyStep.kt`
- **Bug A (rename)**: `@JsonProperty(required = true)` without an explicit name renames the member
  to `""` (empty string) instead of keeping the original name, because Jackson's default for
  `value()` is `""` ("don't rename") and the code doesn't check for that — unlike the Swagger
  `@Schema` annotation handling elsewhere which correctly uses `isNotBlank()`.
  - Repro: class with `@field:JsonProperty(required = true) val myValue: String?` ->
    `analyzeTypeUsingReflection().handleJacksonAnnotations()` -> member name becomes `""`.
- **Bug B (nullable)**: ANY member annotated with `@JsonProperty(...)` (e.g. just to rename it) gets
  forced to `nullable = true`, because `required` defaults to `false` and the code does
  `nullable = !required` unconditionally whenever the annotation is present, regardless of whether
  `required` was explicitly set.
  - Repro: `@field:JsonProperty("renamed") val myValue: String` (non-null) ->
    `handleJacksonAnnotations()` -> member becomes `nullable = true`.
- **Impact**: very common real-world annotation usage (`@JsonProperty(required = true)`,
  `@JsonProperty("newName")`) silently corrupts generated schemas (empty property names, wrongly
  non-required/nullable fields). High value fix.
- **Minor related gap**: `JacksonIgnoreStep` ignores `@JsonIgnore`'s `value` parameter, so
  `@JsonIgnore(false)` (used to un-ignore an inherited/ignored property) is treated identically to
  `@JsonIgnore(true)` (always ignored).
- **Fix**: check `value.isNotBlank()` before renaming (mirror the Swagger step's pattern); don't
  blindly flip `nullable` based on an annotation attribute whose "unset" value is indistinguishable
  from an explicit `false` via reflection — needs a design decision (e.g. only act on `required=true`,
  never force `nullable=true` back down to `required` semantics implicitly).

### 3. [PERFORMANCE] Super-linear scaling in reflection type analysis
- **Where**: `ReflectionTypeAnalyzerImpl.analyzeClass` — type de-duplication via
  `knownTypeData.find { known.matches(...) }` / `knownTypeData.removeIf { ... }`, both O(n) linear
  scans over all previously-discovered types, invoked for every type encountered.
- **Evidence** (measured, JIT-warmed, min of 5 runs):
  - 200 distinct types -> ~14 ms
  - 800 distinct types (4x) -> ~120 ms (~8.5x, i.e. super-linear, ~O(n^1.5))
- **Impact**: schema generation for large APIs (hundreds/thousands of DTOs) could get noticeably
  slow, especially since this commonly runs at application startup (ktor-openapi-tools use case).
- **Fix**: replace linear scan with a `Map` keyed by `(identifyingName, descriptiveName, typeParameters)`
  for O(1) dedup lookups.

### 4. [MINOR] `JsonSchemaCompileReferenceStep.setNullable` vs `JsonSchemaCompileInlineStep.setNullable`
- The inline-compile variant handles `anyOf`/`oneOf` (adds a null schema entry); the
  reference-compile variant's copy of the same function does not.
- Traced through call paths; currently believe this is dead/unreachable code given how
  `shouldReference` treats ref-only anyOf/oneOf, but it's a landmine if generator logic changes.
  Worth unifying into one shared helper regardless.

### 5. [GAP] CI / tooling
- OWASP `dependencycheck` plugin is applied in every module but never wired into `check`/`build`,
  and `.github/workflows/checks.yml` only runs `./gradlew build` — so dependency vulnerability
  scanning does not actually run automatically in CI. (The manual `commons-codec` CVE pin shows this
  was caught by hand previously, not automatically.)
- No code-coverage tool (Jacoco/Kover) configured anywhere — no visibility into coverage gaps like
  the ones found in this pass.
- `examples/` only has 5 files; doesn't cover the Jackson modules or `schema-kenerator-validation-swagger`
  standalone despite both being published, documented modules.

---

## Pass 2 findings (confirmed with experiments, focused on bug-hunting + test gaps)

### 6. [CRITICAL BUG] `@ArraySchema` silently injects `maxItems: -2147483648` into every annotated property
- **Where**: `schema-kenerator-swagger/.../SwaggerArraySchemaAnnotationStep.kt`, `getMaxItems()`.
- **Root cause**: sentinel/"unset" check uses the wrong constant. Verified via `javap -v` on
  `io.swagger.v3.oas.annotations.media.ArraySchema` (swagger-annotations 2.2.45):
  - `minItems()` default = `2147483647` (`Int.MAX_VALUE`) — code correctly checks `it != Int.MAX_VALUE`.
  - `maxItems()` default = `-2147483648` (`Int.MIN_VALUE`) — code INCORRECTLY checks `it != Int.MAX_VALUE`
    (copy-paste from the minItems check), so the "unset" sentinel for `maxItems` is never detected.
- **Repro** (confirmed live): a property annotated only with `@ArraySchema(uniqueItems = true)` (i.e.
  the user never touches `minItems`/`maxItems` at all) ends up, after
  `generateSwaggerSchema().handleSchemaAnnotations().compileInlining()`, with:
  `minItems=null maxItems=-2147483648 uniqueItems=true`
- **Impact**: ANY use of `@ArraySchema` for ANY purpose (e.g. just to set `uniqueItems`) silently
  produces a spec-invalid, logically-impossible constraint (`"maxItems": -2147483648`) on that array
  property. Breaks strict OpenAPI validators/tooling consuming the generated spec. This is probably
  the single highest-impact bug found across both passes, since it requires no unusual annotation
  attribute combination — just using `@ArraySchema` at all without manually re-specifying all three
  fields every time.
- **Fix**: in `getMaxItems()`, check `it != Int.MIN_VALUE` instead of `it != Int.MAX_VALUE`.
- **Test gap**: no existing test covers `@ArraySchema` with only a subset of its attributes set.

### 7. [BUG] Same "empty string sentinel" bug recurs in `JacksonJsonTypeInfoDiscriminatorNameProvider`
- **Where**: `schema-kenerator-jackson/.../JacksonJsonTypeInfoDiscriminatorNameProvider.kt`
- **Code**: `return annotation.values["property"]?.toString() ?: "type"`
- **Bug**: `annotation.values["property"]` is a `String` (never actually `null` — Jackson's
  `@JsonTypeInfo.property()` default is `""`, not absence), so `?.toString()` never returns `null`
  and the `?: "type"` fallback is dead code. When a user writes
  `@JsonTypeInfo(use = Id.NAME, include = As.PROPERTY)` without an explicit `property = "..."`, the
  discriminator property ends up named `""` (empty string) instead of falling back to a sane default.
- **Repro** (confirmed live): sealed class annotated with
  `@JsonTypeInfo(use = Id.NAME, include = As.PROPERTY)` (no `property=`) + `@JsonSubTypes`, run through
  `analyzeTypeUsingReflection().handleJacksonAnnotations().addJacksonTypeInfoDiscriminatorProperty()`
  -> the base type ends up with a member literally named `''` (empty string).
- **Same root cause as Finding #2 (pass 1)**: Jackson annotation attributes whose "unset" value is an
  empty string, not null, keep tripping up this codebase's annotation-handling steps. Worth a
  systematic sweep of every `annotations.find{...}?.let{ it.values[...] }` pattern in the Jackson
  module for this exact mistake (`JacksonSubTypeStep`, `JacksonIgnorePropertiesStep` etc. looked fine
  on inspection, but weren't experimentally re-verified in pass 2).
- **Side observation (not yet root-caused, logged for later)**: while reproducing this, `TypeDataGroup`
  ended up containing two distinct `TypeData` entries that both logically represent `TypeInfoBase`
  (one reachable via `root`, with empty members; another reachable only by scanning `typeData` by
  name, holding the `''` member). This dedup discrepancy for a self-referential sealed root type is
  worth a dedicated follow-up investigation — may or may not be a distinct bug from the
  `TypeDataUtils.matches`-based dedup discussed in Finding #3.

### 8. [BUG] JSON Schema generation silently drops the key type for non-`String`-keyed `Map`s
- **Where**: `schema-kenerator-jsonschema/.../generator/DefaultJsonSchemaGeneratorModule.kt`,
  `buildMapSchema()`.
- **Bug**: always generates `{"type": "object", "additionalProperties": <valueSchema>}` regardless of
  the map's key type — the key type is never even looked at.
- **Repro** (confirmed live): `data class Holder(val map: Map<CombinedKey, Int>)` where `CombinedKey`
  is `data class CombinedKey(val a: String, val b: Int)` produces:
  ```json
  { "type": "object", "properties": { "map": {
      "type": "object", "additionalProperties": { "type": "integer", ... }
  } } } }
  ```
  — i.e. a schema claiming `map` is a plain string-keyed object of integers, completely losing the
  fact that keys are structured `CombinedKey` objects. This schema will validate data that could never
  actually be produced by serializing a `Map<CombinedKey, Int>`, and will reject the shapes that
  libraries like Jackson actually produce for such maps (which key-serialize via `toString()`, not
  via silently-assumed arbitrary string keys).
- **The Swagger generator's handling of the exact same case is also questionable** (pre-existing,
  found while re-reading `JsonSchemaUtils`/generator code, not re-verified live this pass): existing
  test `MiscTestCases.kt` (`"misc", "map with combined key"` around line ~1360) shows Swagger produces
  `{"type":"array","items":{"anyOf":[{"$ref":".../CombinedKey"},{"type":"integer"}]}}` for the same
  type — an array whose items are *either* a key object *or* an int, which does not represent
  key-value pairing at all and isn't a meaningful schema either.
- **Existing test coverage is actively hiding this**: `MiscTestCases.kt` has a test case for exactly
  this scenario but sets `expectedJson = null`, and the test runner (`GeneralTests.kt`) treats
  `expectedXxx == null` as "skip verification entirely" — so the JSON-schema side of this test
  currently asserts nothing at all, silently.
- **Fix suggestion**: either (a) throw/fail fast for non-string-keyed maps in JSON Schema generation
  (JSON Schema has no good native representation for them), or (b) represent them as
  `{"type":"array","items":{"type":"object","properties":{"key":...,"value":...}}}` (an array of
  key/value pairs), consistently between the JSON Schema and Swagger generators. At minimum, add a
  real assertion to the existing test instead of `expectedJson = null`.

### 9. [BUG] Getter-detection heuristic can fabricate properties from unrelated methods
- **Where**: `schema-kenerator-reflection/.../MemberAnalyzer.kt` (`determineFunctionMemberKind`) +
  `schema-kenerator-core/.../GettersToPropertiesStep.kt` (`getterNameToPropertyName`).
- **Bug**: any zero-(named-)parameter, non-`Unit`-returning function whose name merely starts with
  the literal prefix `"get"` or `"is"` is classified as `MemberKind.GETTER` — there's no check that
  (a) the next character after the prefix is upper-case (the actual Java Bean convention — this is
  what distinguishes `isValid()`/`getName()` from `isbn()`/`getaway()`/`island()`), or (b) that
  `is`-prefixed methods actually return `Boolean` (required by the Bean convention). When
  `gettersToProperties()` is applied (documented, supported feature — see `MergeGettersTest.kt` — for
  Java-style/getter-based classes), any such false positive gets its prefix blindly stripped and
  turned into a brand-new, fabricated property.
- **Repro** (confirmed live): class with `fun getaway(): String = "vacation"` (just a method, not a
  bean getter for any "away" property) -> after
  `analyzeTypeUsingReflection { includeGetters = true; includeFunctions = true }.gettersToProperties()`,
  the resulting schema gains a completely made-up property `away: String`.
- **Impact**: real-world classes commonly have methods like this (`getOrDefault`, `getOrNull` are
  saved by having named parameters -> classified as `FUNCTION`, but zero-arg cases like `getaway`,
  `getInstance()` (singleton factory methods!), `isolate()`, `island()`, `issue()` are not). Only
  triggers when `includeGetters = true`, but that's an explicitly documented, intended configuration
  for interop with Java-style POJOs, so this isn't a purely theoretical edge case.
- **Fix**: require the character after `get`/`is` to exist and be upper-case before treating it as a
  getter prefix, and ideally also require `is`-prefixed methods to return `Boolean`/`Boolean?`.
- **Test gap**: `MergeGettersTest.kt` only tests genuine getters (`getSomeValue`, `isFlagged`); no test
  exercises a coincidentally-named method that should NOT be treated as a getter.

---

## General test-gap observations (pass 2, not necessarily bugs yet — worth adding coverage)
- No test combines `@JsonProperty` with only ONE of {name, required} set (see Finding #2) — this is
  exactly why that bug went unnoticed; every existing Jackson test sets both attributes together.
- No test for `@ArraySchema`/`@Schema`-family annotations with only a subset of attributes set,
  despite the whole annotation-handling pattern in this codebase being built around sentinel/"unset"
  defaults — this class of bug (now found 3 times: `@JsonProperty`, `@ArraySchema`, `@JsonTypeInfo`)
  deserves a dedicated systematic test: for every annotation attribute with a non-obvious
  "unset" default, assert that leaving it unset doesn't change the resulting schema vs. the
  annotation being absent entirely.
- No test for `Map` with a non-`String`/non-primitive key type for JSON Schema generation with a real
  assertion (currently explicitly skipped, see Finding #8).
- No test for methods that coincidentally start with `get`/`is` but aren't bean getters, when
  `includeGetters = true` (Finding #9).
- No test for two distinct classes with identical simple names colliding in `$defs`/`definitions`
  under `compileReferencing()` — I tested this manually (2-way and 3-way collisions) and it behaved
  correctly (`Data`, `Data2`, `Data3`), so this is NOT a bug, but it's also completely untested, so a
  regression here would go unnoticed.
- `JacksonIgnoreStep` has no test for `@JsonIgnore(false)` (see Finding #2's "minor related gap").
- No performance/scalability test exists at all (see Finding #3) — even a simple regression-guard
  test asserting analysis of N types stays roughly linear would have caught this.
- Dependency-scope correctness (Finding #1) has no test at all — e.g. a CI job that does a clean
  `./gradlew publishToMavenLocal` + builds a tiny isolated consumer project against only the
  Gradle Module Metadata `apiElements` variant of each module would catch this class of issue.

---

## Tests added (this session) — all verified to fail/pass as expected, see below

Ran via `./gradlew :tests:test` (full suite, no regressions in the ~780 pre-existing tests) and
`./gradlew :<any-subproject>:check` for the Gradle-level one. Current status: **11 Kotest failures +
1 Gradle task failure, all intentional**, exactly matching the bugs below. None of this should be
"fixed" by editing the tests - fix the production code, then re-run to confirm the same tests go green.

| File | Finding(s) | Expected to currently... |
|---|---|---|
| `tests/.../JacksonPropertySentinelTest.kt` | #2 | 3 tests FAIL (rename-only drops name to `""`, rename-only flips nullable, `@JsonIgnore(false)` still ignores); 3 pass as regression guards |
| `tests/.../SwaggerArraySchemaSentinelTest.kt` | #6 | 2 tests FAIL (`uniqueItems`-only and `minItems`-only both get a bogus `maxItems: -2147483648`); 3 pass as regression guards |
| `tests/.../JacksonTypeInfoDiscriminatorNameTest.kt` | #7 | 1 test FAILS (no explicit `property=` -> discriminator member is `""` instead of falling back to `"type"`); 1 passes as regression guard |
| `tests/.../MapWithStructuredKeySchemaTest.kt` | #8 | 2 tests FAIL (both json-schema and default-config swagger silently drop the map key type); 1 passes (swagger's opt-in `mapsWithStructuredKeysAsArrays` already represents it) |
| `tests/.../GetterHeuristicTest.kt` | #9 | 2 tests FAIL (`getaway()`/`isolate()` wrongly turned into fabricated properties); 2 pass as regression guards (genuine `getX`/`isX` getters) |
| `tests/.../perf/ReflectionAnalysisScalingTest.kt` + `perf/PerfFixtures200.kt` + `perf/PerfFixtures800.kt` | #3 | FAILS (measured ratio ~8.8x for a 4x type-count increase, threshold is 6.0x); generated fixture files, not meant to be hand-edited |
| `build.gradle.kts` (root) — new `verifyApiDependencies` task, wired into every subproject's `check` | #1 | `./gradlew <any-subproject>:check` FAILS with a clear per-module message listing exactly which `api(...)` dependency is missing. Verified it passes cleanly once `implementation(project(...))` is swapped for `api(project(...))` in the affected `build.gradle.kts` files (tested by temporarily patching all 8 of them, confirming the task collection went green, then reverting - production code was NOT left changed). |

### Additional regression tests written for previously-untested-but-currently-correct behavior
(all pass today — guard against future regressions)
- `tests/.../DuplicateSimpleClassNameTest.kt`: two distinct classes sharing a simple name ("Data"
  nested in different outer classes) get distinct, non-colliding `$defs` entries (`Data`, `Data2`,
  `Data3`) under `compileReferencing(pathType = RefType.MINIMAL)`.
- `tests/.../MutualRecursionSchemaTest.kt`: two types that reference each other (not just
  single-type self-reference) analyze and inline-compile without infinite recursion.
- `tests/.../EnumWithConstantBodiesTest.kt`: enum constants overriding an abstract member (each
  becomes its own anonymous JVM subclass) are still detected as plain enum constants, not as
  distinct subtypes, and all constant names show up correctly in the generated `enum` schema.
