package io.github.smiley4.schemakenerator.test

import io.github.smiley4.schemakenerator.core.CoreSteps.initial
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.compileReferencing
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.generateJsonSchema
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaSteps.merge
import io.github.smiley4.schemakenerator.jsonschema.data.RefType
import io.github.smiley4.schemakenerator.jsonschema.jsonDsl.JsonObject
import io.github.smiley4.schemakenerator.reflection.ReflectionSteps.analyzeTypeUsingReflection
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

private class CollisionOuterA {
    data class Data(val fromA: String)
}

private class CollisionOuterB {
    data class Data(val fromB: Int)
}

private class CollisionOuterC {
    data class Data(val fromC: Boolean)
}

private data class CollisionRoot(val a: CollisionOuterA.Data, val b: CollisionOuterB.Data, val c: CollisionOuterC.Data)

/**
 * Regression test (currently passing, previously untested): distinct classes that happen to share
 * the same simple name (here: "Data", nested in different outer classes) must not collide/overwrite
 * each other in the `$defs` section when compiling with a short/minimal ref path type.
 */
class DuplicateSimpleClassNameTest : StringSpec({

    "classes with the same simple name but different content must get distinct, non-overwriting \$defs entries" {
        val schema = initial<CollisionRoot>()
            .analyzeTypeUsingReflection()
            .generateJsonSchema()
            .compileReferencing(pathType = RefType.MINIMAL)
            .merge()

        val defs = ((schema.json as JsonObject).properties["\$defs"] as JsonObject).properties
        defs.size shouldBe 3
        defs.values.map { it.prettyPrint() }.toSet().size shouldBe 3
    }
})
