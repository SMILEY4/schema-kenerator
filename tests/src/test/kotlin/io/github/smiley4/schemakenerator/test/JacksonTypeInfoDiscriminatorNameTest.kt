package io.github.smiley4.schemakenerator.test

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonTypeInfo
import io.github.smiley4.schemakenerator.core.CoreSteps.initial
import io.github.smiley4.schemakenerator.jackson.JacksonSteps.addJacksonTypeInfoDiscriminatorProperty
import io.github.smiley4.schemakenerator.jackson.JacksonSteps.handleJacksonAnnotations
import io.github.smiley4.schemakenerator.reflection.ReflectionSteps.analyzeTypeUsingReflection
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

/**
 * Regression tests for [io.github.smiley4.schemakenerator.jackson.JacksonJsonTypeInfoDiscriminatorNameProvider].
 *
 * The first test is EXPECTED TO FAIL until Finding #7 in ANALYSIS_FINDINGS.md is fixed:
 * `annotation.values["property"]?.toString() ?: "type"` never falls back to `"type"` because the
 * value is an empty string, not null, when `property` is left unset on `@JsonTypeInfo`.
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY)
@JsonSubTypes(JsonSubTypes.Type(TypeInfoSubA::class, name = "a"))
private sealed class TypeInfoBaseNoPropertyName

private class TypeInfoSubA(val x: Int) : TypeInfoBaseNoPropertyName()

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "kind")
@JsonSubTypes(JsonSubTypes.Type(TypeInfoSubB::class, name = "b"))
private sealed class TypeInfoBaseWithPropertyName

private class TypeInfoSubB(val y: Int) : TypeInfoBaseWithPropertyName()

class JacksonTypeInfoDiscriminatorNameTest : StringSpec({

    "JsonTypeInfo without an explicit property name must fall back to a non-empty discriminator name" {
        val result = initial<TypeInfoBaseNoPropertyName>()
            .analyzeTypeUsingReflection()
            .handleJacksonAnnotations()
            .addJacksonTypeInfoDiscriminatorProperty()

        val base = result.typeData.first { it.identifyingName.short == "TypeInfoBaseNoPropertyName" }
        base.members.map { it.name } shouldBe listOf("type")
    }

    "JsonTypeInfo with an explicit property name uses that name (regression, already works today)" {
        val result = initial<TypeInfoBaseWithPropertyName>()
            .analyzeTypeUsingReflection()
            .handleJacksonAnnotations()
            .addJacksonTypeInfoDiscriminatorProperty()

        val base = result.typeData.first { it.identifyingName.short == "TypeInfoBaseWithPropertyName" }
        base.members.map { it.name } shouldBe listOf("kind")
    }
})
