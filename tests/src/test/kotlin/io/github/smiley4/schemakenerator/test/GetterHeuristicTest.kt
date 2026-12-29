package io.github.smiley4.schemakenerator.test

import io.github.smiley4.schemakenerator.core.CoreSteps.gettersToProperties
import io.github.smiley4.schemakenerator.core.CoreSteps.initial
import io.github.smiley4.schemakenerator.core.data.MemberKind
import io.github.smiley4.schemakenerator.reflection.ReflectionSteps.analyzeTypeUsingReflection
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldContain
import io.kotest.matchers.collections.shouldNotContain
import io.kotest.matchers.shouldBe

/**
 * Regression tests for Finding #9 in ANALYSIS_FINDINGS.md:
 * [io.github.smiley4.schemakenerator.reflection.analyzer.MemberAnalyzer.determineFunctionMemberKind]
 * classifies ANY zero-(named-)argument, non-Unit-returning method whose name starts with the literal
 * prefix "get"/"is" as a bean getter - without checking that the following character is upper-case
 * (the actual JavaBean convention) or that "is"-methods return Boolean. Combined with
 * `gettersToProperties()`, this fabricates nonexistent properties from unrelated methods.
 */
class GetterHeuristicTest : StringSpec({

    "a method that merely starts with 'get' but isn't a bean getter must not become a property" {
        // "getaway" is a single, unrelated word - there is no "away" property on this class.
        class GetawayClass {
            fun getaway(): String = "vacation"
        }

        val result = initial<GetawayClass>()
            .analyzeTypeUsingReflection {
                includeGetters = true
                includeFunctions = true
            }
            .gettersToProperties()
            .root

        result.members.map { it.name } shouldNotContain "away"
    }

    "a method that merely starts with 'is' but isn't a bean getter must not become a property" {
        // "isolate" is a single, unrelated word returning a non-Boolean type.
        class IsolateClass {
            fun isolate(): String = "separated"
        }

        val result = initial<IsolateClass>()
            .analyzeTypeUsingReflection {
                includeGetters = true
                includeFunctions = true
            }
            .gettersToProperties()
            .root

        result.members.map { it.name } shouldNotContain "olate"
    }

    "a genuine 'getX' bean getter still becomes a property named 'x' (regression, already works today)" {
        class RealGetterClass(private val value: String) {
            fun getValue(): String = value
        }

        val result = initial<RealGetterClass>()
            .analyzeTypeUsingReflection {
                includeGetters = true
                includeHidden = true
            }
            .gettersToProperties()
            .root

        val property = result.members.first { it.name == "value" }
        property.kind shouldBe MemberKind.PROPERTY
    }

    "a genuine 'isX' bean getter still becomes a property named 'x' (regression, already works today)" {
        class RealBooleanGetterClass {
            fun isActive(): Boolean = true
        }

        val result = initial<RealBooleanGetterClass>()
            .analyzeTypeUsingReflection {
                includeGetters = true
            }
            .gettersToProperties()
            .root

        result.members.map { it.name } shouldContain "active"
    }
})
