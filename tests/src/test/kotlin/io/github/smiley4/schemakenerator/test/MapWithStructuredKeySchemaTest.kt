package io.github.smiley4.schemakenerator.test

import io.github.smiley4.schemakenerator.core.CoreSteps.initial
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.compileInlining as jsonCompileInlining
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.generateJsonSchema
import io.github.smiley4.schemakenerator.reflection.ReflectionSteps.analyzeTypeUsingReflection
import io.github.smiley4.schemakenerator.swagger.SwaggerSteps.compileInlining as swaggerCompileInlining
import io.github.smiley4.schemakenerator.swagger.SwaggerSteps.generateSwaggerSchema
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.string.shouldContain
import io.swagger.v3.core.util.Json31

private data class StructuredMapKey(val keyFieldA: String, val keyFieldB: Int)
private data class StructuredMapKeyHolder(val map: Map<StructuredMapKey, Int>)

/**
 * Regression tests for Finding #8 in ANALYSIS_FINDINGS.md: by default, both the json-schema and the
 * swagger generator completely ignore the key type of a `Map` whose keys are a structured/complex
 * type (not a primitive), silently producing a schema as if the map had plain string keys
 * (`{"type":"object","additionalProperties": <value schema>}`).
 *
 * These tests don't pin down one single "correct" representation (that's a design decision for the
 * actual fix) - they just assert the minimal invariant that the key type must not be silently
 * discarded, i.e. it must show up somewhere in the generated schema. Both are EXPECTED TO FAIL today.
 */
class MapWithStructuredKeySchemaTest : StringSpec({

    "json schema for a Map with a structured key type must not discard the key type" {
        val schema = initial<StructuredMapKeyHolder>()
            .analyzeTypeUsingReflection()
            .generateJsonSchema()
            .jsonCompileInlining()

        schema.json.prettyPrint() shouldContain "keyFieldA"
    }

    "swagger schema (default config) for a Map with a structured key type must not discard the key type" {
        val schema = initial<StructuredMapKeyHolder>()
            .analyzeTypeUsingReflection()
            .generateSwaggerSchema()
            .swaggerCompileInlining()

        Json31.pretty(schema.swagger) shouldContain "keyFieldA"
    }

    "swagger schema with mapsWithStructuredKeysAsArrays=true represents the key type (regression, already works today)" {
        val schema = initial<StructuredMapKeyHolder>()
            .analyzeTypeUsingReflection()
            .generateSwaggerSchema {
                mapsWithStructuredKeysAsArrays = true
            }
            .swaggerCompileInlining()

        Json31.pretty(schema.swagger) shouldContain "keyFieldA"
    }
})
