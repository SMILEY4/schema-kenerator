package io.github.smiley4.schemakenerator.test

import com.fasterxml.jackson.annotation.JsonIgnore
import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty
import io.github.smiley4.schemakenerator.core.CoreSteps.initial
import io.github.smiley4.schemakenerator.jackson.JacksonSteps.handleJacksonAnnotations
import io.github.smiley4.schemakenerator.reflection.ReflectionSteps.analyzeTypeUsingReflection
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldContain
import io.kotest.matchers.collections.shouldNotContain
import io.kotest.matchers.shouldBe

/**
 * Regression tests for [io.github.smiley4.schemakenerator.jackson.JacksonPropertyStep] and
 * [io.github.smiley4.schemakenerator.jackson.JacksonIgnoreStep].
 *
 * Several of these are EXPECTED TO FAIL until the corresponding bugs documented in
 * ANALYSIS_FINDINGS.md (Finding #2) are fixed. Once fixed, all tests in this file should pass.
 */
class JacksonPropertySentinelTest : StringSpec({

    "JsonProperty(required = true) without an explicit name must keep the original member name" {
        // BUG: value() defaults to "" ("don't rename"), but the step doesn't check for that and
        // renames the member to "" instead of leaving it untouched.
        class RequiredOnlyClass(
            @field:JsonProperty(required = true)
            val myValue: String?,
        )

        val result = initial<RequiredOnlyClass>()
            .analyzeTypeUsingReflection()
            .handleJacksonAnnotations()
            .root

        result.members.map { it.name } shouldContain "myValue"
        result.members.map { it.name } shouldNotContain ""
    }

    "JsonProperty(required = true) without an explicit name must still mark the member as required/non-nullable" {
        class RequiredOnlyClass(
            @field:JsonProperty(required = true)
            val myValue: String?,
        )

        val result = initial<RequiredOnlyClass>()
            .analyzeTypeUsingReflection()
            .handleJacksonAnnotations()
            .root

        result.members.first().nullable shouldBe false
    }

    "JsonProperty with only a rename must not change the nullability of a non-null member" {
        // BUG: `nullable = !required` is applied unconditionally whenever @JsonProperty is present,
        // even though `required` defaults to false and was never actually set by the user here.
        class RenameOnlyClass(
            @field:JsonProperty("renamed")
            val myValue: String,
        )

        val result = initial<RenameOnlyClass>()
            .analyzeTypeUsingReflection()
            .handleJacksonAnnotations()
            .root

        val member = result.members.first { it.name == "renamed" }
        member.nullable shouldBe false
    }

    "JsonProperty with only a rename must not change the nullability of an already-nullable member" {
        class RenameOnlyNullableClass(
            @field:JsonProperty("renamed")
            val myValue: String?,
        )

        val result = initial<RenameOnlyNullableClass>()
            .analyzeTypeUsingReflection()
            .handleJacksonAnnotations()
            .root

        val member = result.members.first { it.name == "renamed" }
        member.nullable shouldBe true
    }

    "JsonProperty with both a name and required=true (regression, already works today)" {
        class FullySpecifiedClass(
            @field:JsonProperty("someValue", required = true)
            val myValue: String?,
        )

        val result = initial<FullySpecifiedClass>()
            .analyzeTypeUsingReflection()
            .handleJacksonAnnotations()
            .root

        val member = result.members.first()
        member.name shouldBe "someValue"
        member.nullable shouldBe false
    }

    "JsonIgnore(false) must NOT ignore the annotated member" {
        // BUG: JacksonIgnoreStep only checks for the presence of @JsonIgnore, never its `value`.
        // @JsonIgnore(false) is a documented pattern to explicitly un-ignore a property (e.g. one
        // that would otherwise be ignored via a mixin, @JsonIgnoreProperties on a supertype, etc.).
        class ExplicitlyNotIgnoredClass(
            @field:JsonIgnore(false)
            val keepMe: String,
            val other: Boolean,
        )

        val result = initial<ExplicitlyNotIgnoredClass>()
            .analyzeTypeUsingReflection()
            .handleJacksonAnnotations()
            .root

        result.members.map { it.name } shouldContain "keepMe"
    }

    "JsonIgnore without arguments (regression, already works today) still ignores the member" {
        class ActuallyIgnoredClass(
            @field:JsonIgnore
            val ignoreMe: String,
            val other: Boolean,
        )

        val result = initial<ActuallyIgnoredClass>()
            .analyzeTypeUsingReflection()
            .handleJacksonAnnotations()
            .root

        result.members.map { it.name } shouldNotContain "ignoreMe"
    }

    "JsonIgnoreProperties naming an unset-default-like empty value does not affect unrelated properties (regression)" {
        @JsonIgnoreProperties("ignoredValue")
        class IgnorePropsClass(
            val ignoredValue: String,
            val keptValue: Int,
        )

        val result = initial<IgnorePropsClass>()
            .analyzeTypeUsingReflection()
            .handleJacksonAnnotations()
            .root

        result.members.map { it.name } shouldContain "keptValue"
        result.members.map { it.name } shouldNotContain "ignoredValue"
    }
})
