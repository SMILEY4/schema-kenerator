package io.github.smiley4.schemakenerator.test

import io.github.smiley4.schemakenerator.core.CoreSteps.initial
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.compileInlining
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.generateJsonSchema
import io.github.smiley4.schemakenerator.jsonschema.jsonDsl.JsonArray
import io.github.smiley4.schemakenerator.jsonschema.jsonDsl.JsonObject
import io.github.smiley4.schemakenerator.jsonschema.jsonDsl.JsonTextValue
import io.github.smiley4.schemakenerator.reflection.ReflectionSteps.analyzeTypeUsingReflection
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldContainExactlyInAnyOrder

private enum class EnumWithBodies(val label: String) {
    FIRST("one") {
        override fun describe() = "first: $label"
    },
    SECOND("two") {
        override fun describe() = "second: $label"
    };

    abstract fun describe(): String
}

private data class EnumWithBodiesHolder(val value: EnumWithBodies)

/**
 * Regression test (currently passing, previously untested): enum constants that override an
 * abstract member (and are therefore each compiled as their own anonymous subclass on the JVM) must
 * still be detected correctly as plain enum constants, not as distinct subtypes.
 */
class EnumWithConstantBodiesTest : StringSpec({

    "enum constants with per-constant bodies must still list all constant names correctly" {
        val schema = initial<EnumWithBodiesHolder>()
            .analyzeTypeUsingReflection()
            .generateJsonSchema()
            .compileInlining()

        val valueSchema = ((schema.json as JsonObject).properties["properties"] as JsonObject)
            .properties["value"] as JsonObject
        val enumValues = (valueSchema.properties["enum"] as JsonArray).items
            .map { (it as JsonTextValue).value }

        enumValues shouldContainExactlyInAnyOrder listOf("FIRST", "SECOND")
    }
})
