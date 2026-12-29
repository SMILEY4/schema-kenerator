package io.github.smiley4.schemakenerator.test

import io.github.smiley4.schemakenerator.core.CoreSteps.initial
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.compileInlining
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.generateJsonSchema
import io.github.smiley4.schemakenerator.jsonschema.jsonDsl.JsonArray
import io.github.smiley4.schemakenerator.jsonschema.jsonDsl.JsonObject
import io.github.smiley4.schemakenerator.jsonschema.jsonDsl.JsonTextValue
import io.github.smiley4.schemakenerator.reflection.ReflectionSteps.analyzeTypeUsingReflection
import io.github.smiley4.schemakenerator.serialization.SerializationSteps.analyzeTypeUsingKotlinxSerialization
import io.github.smiley4.schemakenerator.swagger.SwaggerSteps.compileInlining as swaggerCompileInlining
import io.github.smiley4.schemakenerator.swagger.SwaggerSteps.generateSwaggerSchema
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.nulls.shouldBeNull
import kotlinx.serialization.Serializable
import kotlin.reflect.typeOf

/**
 * Reproduces https://github.com/SMILEY4/ktor-openapi-tools/issues/238
 * ("Map<String, String?> does not generate nullable map values").
 *
 * Root cause (confirmed by reading the code): [io.github.smiley4.schemakenerator.core.data.MapData]
 * correctly captures the nullability of the map's value type during analysis (both for the
 * reflection and the kotlinx-serialization analyzer), but both the json-schema and swagger schema
 * generators' `buildMapSchema()` build the value's schema via a bare reference/placeholder and never
 * propagate that nullability onto it - unlike `buildObjectSchema()`, which does this correctly for
 * regular (non-map) properties.
 *
 * All four "...must be nullable" tests below are EXPECTED TO FAIL until this is fixed. The
 * "...must NOT be nullable" tests are regression guards (already passing today).
 */
@Serializable
private data class MapWithNullableStringValues(val values: Map<String, String?>)

@Serializable
private data class MapWithNonNullStringValues(val values: Map<String, String>)

class GithubIssue238Test : StringSpec({

    "json schema (reflection): Map<String, String?> value type must be nullable" {
        val schema = initial<MapWithNullableStringValues>()
            .analyzeTypeUsingReflection()
            .generateJsonSchema()
            .compileInlining()

        val values = ((schema.json as JsonObject).properties["properties"] as JsonObject).properties["values"] as JsonObject
        val additionalProperties = values.properties["additionalProperties"] as JsonObject
        val type = additionalProperties.properties["type"]

        type shouldBe JsonArray(mutableListOf(JsonTextValue("string"), JsonTextValue("null")))
    }

    "json schema (kotlinx-serialization): Map<String, String?> value type must be nullable" {
        val schema = initial(typeOf<MapWithNullableStringValues>())
            .analyzeTypeUsingKotlinxSerialization()
            .generateJsonSchema()
            .compileInlining()

        val values = ((schema.json as JsonObject).properties["properties"] as JsonObject).properties["values"] as JsonObject
        val additionalProperties = values.properties["additionalProperties"] as JsonObject
        val type = additionalProperties.properties["type"]

        type shouldBe JsonArray(mutableListOf(JsonTextValue("string"), JsonTextValue("null")))
    }

    "swagger schema (reflection): Map<String, String?> value type must be nullable" {
        val schema = initial<MapWithNullableStringValues>()
            .analyzeTypeUsingReflection()
            .generateSwaggerSchema()
            .swaggerCompileInlining()

        val values = schema.swagger.properties["values"]!!
        @Suppress("UNCHECKED_CAST")
        val valueSchema = values.additionalProperties as io.swagger.v3.oas.models.media.Schema<Any>
        // compileInlining converts "nullable" into a "types" array (matching the convention used
        // for regular nullable properties elsewhere), clearing "nullable" back to null afterward.
        valueSchema.types shouldBe setOf("string", "null")
    }

    "swagger schema (kotlinx-serialization): Map<String, String?> value type must be nullable" {
        val schema = initial(typeOf<MapWithNullableStringValues>())
            .analyzeTypeUsingKotlinxSerialization()
            .generateSwaggerSchema()
            .swaggerCompileInlining()

        val values = schema.swagger.properties["values"]!!
        @Suppress("UNCHECKED_CAST")
        val valueSchema = values.additionalProperties as io.swagger.v3.oas.models.media.Schema<Any>
        valueSchema.types shouldBe setOf("string", "null")
    }

    "json schema: Map<String, String> (non-null value) must NOT be nullable (regression, already works today)" {
        val schema = initial<MapWithNonNullStringValues>()
            .analyzeTypeUsingReflection()
            .generateJsonSchema()
            .compileInlining()

        val values = ((schema.json as JsonObject).properties["properties"] as JsonObject).properties["values"] as JsonObject
        val additionalProperties = values.properties["additionalProperties"] as JsonObject
        additionalProperties.properties["type"] shouldBe JsonTextValue("string")
    }

    "swagger schema: Map<String, String> (non-null value) must NOT be nullable (regression, already works today)" {
        val schema = initial<MapWithNonNullStringValues>()
            .analyzeTypeUsingReflection()
            .generateSwaggerSchema()
            .swaggerCompileInlining()

        val values = schema.swagger.properties["values"]!!
        @Suppress("UNCHECKED_CAST")
        val valueSchema = values.additionalProperties as io.swagger.v3.oas.models.media.Schema<Any>
        valueSchema.nullable.shouldBeNull()
    }
})
