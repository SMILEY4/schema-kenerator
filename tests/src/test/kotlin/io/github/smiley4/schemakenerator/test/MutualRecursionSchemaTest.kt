package io.github.smiley4.schemakenerator.test

import io.github.smiley4.schemakenerator.core.CoreSteps.initial
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.compileInlining
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.generateJsonSchema
import io.github.smiley4.schemakenerator.reflection.ReflectionSteps.analyzeTypeUsingReflection
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldNotBe

private data class RecursiveNodeA(val name: String, val child: RecursiveNodeB?)
private data class RecursiveNodeB(val value: Int, val child: RecursiveNodeA?)

/**
 * Regression test (currently passing, previously untested): two types that reference each other
 * (not just a single type referencing itself) must not cause infinite recursion/stack overflow
 * during analysis or inline-compilation.
 */
class MutualRecursionSchemaTest : StringSpec({

    "mutually-recursive types (A -> B -> A -> ...) must analyze and compile without infinite recursion" {
        val schema = initial<RecursiveNodeA>()
            .analyzeTypeUsingReflection()
            .generateJsonSchema()
            .compileInlining()

        schema.json shouldNotBe null
    }
})
