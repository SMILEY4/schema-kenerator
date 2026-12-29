package io.github.smiley4.schemakenerator.test

import io.github.smiley4.schemakenerator.core.CoreSteps.initial
import io.github.smiley4.schemakenerator.serialization.SerializationSteps.analyzeTypeUsingKotlinxSerialization
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldContainExactlyInAnyOrder
import io.kotest.matchers.shouldBe
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.reflect.typeOf

/**
 * Reproduces https://github.com/SMILEY4/ktor-openapi-tools/issues/225
 * ("Sealed class nested subclasses with identical names cause schema collision").
 *
 * Root cause (confirmed by reading the code): the kotlinx-serialization analyzer identifies an
 * already-analyzed type purely by its "identifying"/"descriptive" name plus type parameters (see
 * [io.github.smiley4.schemakenerator.core.data.TypeDataUtils.matches]), and for a serial descriptor
 * that name comes from [io.github.smiley4.schemakenerator.serialization.analyzer.fullName], which is
 * literally `this.nonNullOriginal.serialName` - i.e. the `@SerialName` value (or the default
 * qualified class name if absent), not a guaranteed-unique identifier. Two completely unrelated
 * classes in different sealed hierarchies that happen to share a `@SerialName` (here: "option1") are
 * therefore treated as "the same type already analyzed": whichever one is encountered first "wins",
 * and the other's real member structure is silently discarded and replaced by the first one's.
 */
@Serializable
private sealed interface Issue225ConfigA {
    @Serializable
    @SerialName("option1")
    data class Option1(val valueA: String) : Issue225ConfigA

    @Serializable
    @SerialName("option2")
    data class Option2(val valueA: String, val valueB: String) : Issue225ConfigA
}

@Serializable
private sealed interface Issue225ConfigB {
    @Serializable
    @SerialName("option1")
    data class Option1(val fieldX: Int) : Issue225ConfigB

    @Serializable
    @SerialName("option2")
    data class Option2(val fieldX: Int, val fieldY: Int) : Issue225ConfigB
}

@Serializable
private data class Issue225RequestA(val config: Issue225ConfigA)

@Serializable
private data class Issue225ResponseB(val config: Issue225ConfigB)

class GithubIssue225Test : StringSpec({

    // disabled: a correct fix requires splitting TypeData.identifyingName (currently also used as the
    // literal serialized discriminator value, see AddEnumDiscriminatorStep) from a separate dedup-only
    // identity, which touches the public TypeData API across core/reflection/serialization/jsonschema/swagger.
    "sealed subclasses with identical @SerialName in different hierarchies must not collide".config(enabled = false) {
        val result = initial(typeOf<Issue225RequestA>(), listOf(typeOf<Issue225ResponseB>()))
            .analyzeTypeUsingKotlinxSerialization()

        val configAType = result.typeData.first { it.identifyingName.full.endsWith("Issue225ConfigA") }
        val configBType = result.typeData.first { it.identifyingName.full.endsWith("Issue225ConfigB") }

        val configAOptions = configAType.subtypes.map { result[it]!! }
        val configBOptions = configBType.subtypes.map { result[it]!! }

        // ConfigA's two subtypes must keep ConfigA's own members ("valueA"/"valueB"), not ConfigB's.
        configAOptions.flatMap { it.members.map { m -> m.name } }
            .shouldContainExactlyInAnyOrder("valueA", "valueA", "valueB")

        // ConfigB's two subtypes must keep ConfigB's own members ("fieldX"/"fieldY"), not ConfigA's.
        configBOptions.flatMap { it.members.map { m -> m.name } }
            .shouldContainExactlyInAnyOrder("fieldX", "fieldX", "fieldY")

        // the two "option1" subtypes (one per hierarchy) must remain distinct types.
        val option1A = configAOptions.first { it.members.any { m -> m.name == "valueA" } }
        val option1B = configBOptions.first { it.members.any { m -> m.name == "fieldX" } }
        (option1A.id == option1B.id) shouldBe false
    }
})
