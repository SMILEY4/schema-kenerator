package io.github.smiley4.schemakenerator.test

import io.github.smiley4.schemakenerator.core.CoreSteps.initial
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.compileReferencing
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.generateJsonSchema
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.merge
import io.github.smiley4.schemakenerator.jsonschema.jsonDsl.JsonObject
import io.github.smiley4.schemakenerator.reflection.ReflectionSteps.analyzeTypeUsingReflection
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

/**
 * Documents the still-missing feature requested in
 * https://github.com/SMILEY4/schema-kenerator/issues/63 ("How to inline the schema of an Enum
 * instead of referencing it?").
 *
 * There is currently no way to opt an enum out of being referenced: `shouldReference()` in
 * `JsonSchemaCompileUtils`/`SwaggerSchemaCompileUtils` unconditionally treats any schema with an
 * "enum" property as "should reference", with no per-type override, config flag or annotation to
 * request inlining instead - confirmed by reading the code (`isEnum = schema.properties.contains
 * ("enum")`, always included in the final `||` regardless of any other input).
 *
 * This test is EXPECTED TO FAIL until such an opt-out is added. It intentionally asserts the
 * *desired* (currently unimplemented) behavior rather than today's actual behavior, so that it
 * starts passing automatically once the feature exists - at that point, please also add a positive
 * test exercising however the opt-out ends up being configured (e.g. a new annotation or a config
 * flag), this one is just the regression marker for "the feature exists at all".
 */
private enum class Issue63MyEnum { A, B, C }
private data class Issue63Holder(val myProp: Issue63MyEnum)

class GithubIssue63Test : StringSpec({

    "it should be possible to inline an enum's schema instead of referencing it" {
        val schema = initial<Issue63Holder>()
            .analyzeTypeUsingReflection()
            .generateJsonSchema()
            // NOTE: there is currently no step/flag to request inlining enums specifically while
            // still referencing other types - once implemented, apply it here.
            .compileReferencing()
            .merge()

        val myProp = ((schema.json as JsonObject).properties["properties"] as JsonObject).properties["myProp"]

        // desired: the enum's "type"/"enum" schema is inlined directly into "myProp"
        (myProp is JsonObject && myProp.properties.containsKey("enum")) shouldBe true
    }
})
