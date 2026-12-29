package io.github.smiley4.schemakenerator.test

import io.github.smiley4.schemakenerator.core.CoreSteps.initial
import io.github.smiley4.schemakenerator.reflection.ReflectionSteps.analyzeTypeUsingReflection
import io.github.smiley4.schemakenerator.swagger.SwaggerSteps.compileInlining
import io.github.smiley4.schemakenerator.swagger.SwaggerSteps.generateSwaggerSchema
import io.github.smiley4.schemakenerator.swagger.SwaggerSteps.handleSchemaAnnotations
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.shouldBe
import io.swagger.v3.oas.annotations.media.ArraySchema

/**
 * Regression tests for [io.github.smiley4.schemakenerator.swagger.SwaggerArraySchemaAnnotationStep].
 *
 * The `maxItems` test is EXPECTED TO FAIL until Finding #6 in ANALYSIS_FINDINGS.md is fixed:
 * `getMaxItems()` checks the wrong sentinel value (`Int.MAX_VALUE` instead of `Int.MIN_VALUE`,
 * which is the actual default of `@ArraySchema.maxItems()`).
 */
class SwaggerArraySchemaSentinelTest : StringSpec({

    "ArraySchema with only uniqueItems set must not inject a bogus maxItems" {
        class OnlyUniqueClass(
            @field:ArraySchema(uniqueItems = true)
            val tags: List<String>,
        )

        val schema = initial<OnlyUniqueClass>()
            .analyzeTypeUsingReflection()
            .generateSwaggerSchema()
            .handleSchemaAnnotations()
            .compileInlining()

        val prop = schema.swagger.properties["tags"]!!
        prop.uniqueItems shouldBe true
        prop.minItems.shouldBeNull()
        prop.maxItems.shouldBeNull()
    }

    "ArraySchema with only minItems set must not inject a bogus maxItems" {
        class OnlyMinClass(
            @field:ArraySchema(minItems = 2)
            val tags: List<String>,
        )

        val schema = initial<OnlyMinClass>()
            .analyzeTypeUsingReflection()
            .generateSwaggerSchema()
            .handleSchemaAnnotations()
            .compileInlining()

        val prop = schema.swagger.properties["tags"]!!
        prop.minItems shouldBe 2
        prop.maxItems.shouldBeNull()
    }

    "ArraySchema with only maxItems set (regression, already works today)" {
        class OnlyMaxClass(
            @field:ArraySchema(maxItems = 5)
            val tags: List<String>,
        )

        val schema = initial<OnlyMaxClass>()
            .analyzeTypeUsingReflection()
            .generateSwaggerSchema()
            .handleSchemaAnnotations()
            .compileInlining()

        val prop = schema.swagger.properties["tags"]!!
        prop.maxItems shouldBe 5
        prop.minItems.shouldBeNull()
    }

    "ArraySchema with minItems, maxItems and uniqueItems all set (regression, already works today)" {
        class FullySpecifiedClass(
            @field:ArraySchema(minItems = 1, maxItems = 5, uniqueItems = true)
            val tags: List<String>,
        )

        val schema = initial<FullySpecifiedClass>()
            .analyzeTypeUsingReflection()
            .generateSwaggerSchema()
            .handleSchemaAnnotations()
            .compileInlining()

        val prop = schema.swagger.properties["tags"]!!
        prop.minItems shouldBe 1
        prop.maxItems shouldBe 5
        prop.uniqueItems shouldBe true
    }

    "no ArraySchema annotation at all must not add min/maxItems/uniqueItems (regression, already works today)" {
        class PlainClass(
            val tags: List<String>,
        )

        val schema = initial<PlainClass>()
            .analyzeTypeUsingReflection()
            .generateSwaggerSchema()
            .handleSchemaAnnotations()
            .compileInlining()

        val prop = schema.swagger.properties["tags"]!!
        prop.minItems.shouldBeNull()
        prop.maxItems.shouldBeNull()
        prop.uniqueItems.shouldBeNull()
    }
})
