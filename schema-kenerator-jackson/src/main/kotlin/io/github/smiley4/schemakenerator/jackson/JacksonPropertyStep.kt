package io.github.smiley4.schemakenerator.jackson

import com.fasterxml.jackson.annotation.JsonProperty
import io.github.smiley4.schemakenerator.core.data.MemberData
import io.github.smiley4.schemakenerator.core.data.TypeData
import io.github.smiley4.schemakenerator.core.data.TypeDataGroup

internal class JacksonPropertyStep {

    fun process(input: TypeDataGroup): TypeDataGroup {
        input.typeData.forEach { process(it) }
        return input
    }

    private fun process(input: TypeData) {
        input.members.forEach { member ->
            member.name = getName(member)
            member.nullable = isNullable(member)
        }
    }

    private fun getName(property: MemberData): String {
        return property.annotations
            .find { it.name == JsonProperty::class.qualifiedName }
            ?.let { it.values["value"] as String }
            ?.takeIf { it.isNotEmpty() }
            ?: property.name
    }

    private fun isNullable(property: MemberData): Boolean {
        return property.annotations
            .find { it.name == JsonProperty::class.qualifiedName }
            ?.let { it.values["required"] as Boolean }
            ?.takeIf { it }
            ?.let { !it }
            ?: property.nullable
    }

}
