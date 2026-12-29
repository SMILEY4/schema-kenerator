package io.github.smiley4.schemakenerator.jsonschema.generator

import io.github.smiley4.schemakenerator.core.data.MemberData
import io.github.smiley4.schemakenerator.core.data.MemberKind
import io.github.smiley4.schemakenerator.core.data.TypeData
import io.github.smiley4.schemakenerator.core.data.TypeId
import io.github.smiley4.schemakenerator.jsonschema.jsonDsl.JsonNode
import io.github.smiley4.schemakenerator.jsonschema.JsonSchemaUtils
import io.github.smiley4.schemakenerator.jsonschema.jsonDsl.JsonBooleanValue
import io.github.smiley4.schemakenerator.jsonschema.jsonDsl.JsonObject

class DefaultJsonSchemaGeneratorModule(
    private val optionalAsNonRequired: Boolean = false,
    private val nullableAsNonRequired: Boolean = false,
    private val mapsWithStructuredKeysAsArrays: Boolean = true,
) : JsonSchemaGeneratorModule {

    private val schemaUtils = JsonSchemaUtils()


    override fun applies(typeData: TypeData) = true

    override fun generate(context: JsonSchemaGeneratorModule.Context): JsonNode {
        if (context.typeData.subtypes.isNotEmpty()) {
            return buildWithSubtypes(context.typeData)
        }
        return when {
            context.typeData.enumData != null -> buildEnumSchema(context.typeData)
            context.typeData.collectionData != null -> buildCollectionSchema(context.typeData)
            context.typeData.mapData != null -> buildMapSchema(context.typeData, context.knownTypeData)
            context.typeData.id == TypeId.WILDCARD -> buildAnySchema()
            context.typeData.members.isNotEmpty() -> buildObjectSchema(context)
            else -> buildPrimitiveSchema(context.typeData) ?: buildObjectSchema(context)
        }
    }


    private fun buildAnySchema(): JsonNode {
        return schemaUtils.anyObjectSchema()
    }


    @Suppress("LongMethod")
    private fun buildPrimitiveSchema(typeData: TypeData): JsonNode? {
        return when (typeData.identifyingName.full) {
            Number::class.qualifiedName -> schemaUtils.numericSchema(
                integer = false,
                min = null,
                max = null,
            )
            Byte::class.qualifiedName -> schemaUtils.numericSchema(
                integer = true,
                min = Byte.MIN_VALUE,
                max = Byte.MAX_VALUE,
            )
            Short::class.qualifiedName -> schemaUtils.numericSchema(
                integer = true,
                min = Short.MIN_VALUE,
                max = Short.MAX_VALUE,
            )
            Int::class.qualifiedName -> schemaUtils.numericSchema(
                integer = true,
                min = Int.MIN_VALUE,
                max = Int.MAX_VALUE,
            )
            Long::class.qualifiedName -> schemaUtils.numericSchema(
                integer = true,
                min = Long.MIN_VALUE,
                max = Long.MAX_VALUE,
            )
            UByte::class.qualifiedName -> schemaUtils.numericSchema(
                integer = true,
                min = UByte.MIN_VALUE.toLong(),
                max = UByte.MAX_VALUE.toLong(),
            )
            UShort::class.qualifiedName -> schemaUtils.numericSchema(
                integer = true,
                min = UShort.MIN_VALUE.toLong(),
                max = UShort.MAX_VALUE.toLong(),
            )
            UInt::class.qualifiedName -> schemaUtils.numericSchema(
                integer = true,
                min = UInt.MIN_VALUE.toLong(),
                max = UInt.MAX_VALUE.toLong(),
            )
            ULong::class.qualifiedName -> schemaUtils.numericSchema(
                integer = true,
                min = null,
                max = null,
            )
            Float::class.qualifiedName -> schemaUtils.numericSchema(
                integer = false,
                min = -Float.MAX_VALUE,
                max = Float.MAX_VALUE,
            )
            Double::class.qualifiedName -> schemaUtils.numericSchema(
                integer = false,
                min = -Double.MAX_VALUE,
                max = Double.MAX_VALUE,
            )
            Boolean::class.qualifiedName -> schemaUtils.booleanSchema()
            Char::class.qualifiedName -> schemaUtils.stringSchema(
                min = 1,
                max = 1,
            )
            String::class.qualifiedName -> schemaUtils.stringSchema(
                min = null,
                max = null,
            )
            Any::class.qualifiedName -> schemaUtils.anyObjectSchema()
            Unit::class.qualifiedName -> schemaUtils.nullSchema()
            else -> null
        }
    }

    private fun buildEnumSchema(typeData: TypeData): JsonNode {
        return schemaUtils.enumSchema(
            values = typeData.enumData?.constants ?: emptyList()
        )
    }

    private fun buildCollectionSchema(typeData: TypeData): JsonNode {
        return schemaUtils.arraySchema(
            items = schemaUtils.referencePlaceholder(typeData.collectionData!!.itemType.type),
            uniqueItems = typeData.collectionData?.unique ?: false
        )
    }

    private fun buildMapSchema(typeData: TypeData, knownTypeData: List<TypeData>): JsonNode {
        val valueNullable = typeData.mapData!!.valueType.nullable
        if (mapsWithStructuredKeysAsArrays) {
            val keyType = knownTypeData.find { it.id == typeData.mapData!!.keyType.type }
            if (keyType != null && keyType.members.isNotEmpty()) {
                return schemaUtils.arraySchema(
                    items = schemaUtils.subtypesSchema(
                        listOf(
                            schemaUtils.referencePlaceholder(typeData.mapData!!.keyType.type),
                            referencePlaceholder(typeData.mapData!!.valueType.type, valueNullable),
                        )
                    ),
                    uniqueItems = false
                )
            }
        }
        return schemaUtils.mapObjectSchema(
            values = referencePlaceholder(typeData.mapData!!.valueType.type, valueNullable)
        )
    }

    /**
     * @return a reference placeholder for the given type, marked as nullable if [nullable] is true
     * (read by the compile step to wrap the resolved schema as nullable).
     */
    private fun referencePlaceholder(type: TypeId, nullable: Boolean): JsonNode {
        return schemaUtils.referencePlaceholder(type).also {
            if (it is JsonObject && nullable) {
                it.properties["_nullable"] = JsonBooleanValue(true)
            }
        }
    }

    private fun buildWithSubtypes(typeData: TypeData): JsonNode {
        return schemaUtils.subtypesSchema(
            subtypes = typeData.subtypes.map { schemaUtils.referencePlaceholder(it) }
        )
    }

    private fun buildObjectSchema(context: JsonSchemaGeneratorModule.Context): JsonNode {
        if (context.typeData.isInlineValue) {
            return buildInlineObjectSchema(context)
        }

        val requiredProperties = mutableSetOf<String>()
        val propertySchemas = mutableMapOf<String, JsonNode>()

        collectMembers(context.typeData, context.knownTypeData).forEach { member ->
            propertySchemas[member.name] = schemaUtils.referencePlaceholder(member.type)
            propertySchemas[member.name].also {
                if (it is JsonObject && member.nullable) {
                    it.properties["_nullable"] = JsonBooleanValue(true)
                }
            }
            val nullable = member.nullable && nullableAsNonRequired
            val optional = member.optional && optionalAsNonRequired
            if (!nullable && !optional) {
                requiredProperties.add(member.name)
            }
        }

        return schemaUtils.objectSchema(propertySchemas, requiredProperties)
    }

    private fun buildInlineObjectSchema(context: JsonSchemaGeneratorModule.Context): JsonNode {
        val inlineType = context.typeData.members.first { it.kind == MemberKind.PROPERTY }
        val inlineTypeData = context.knownTypeData.find { it.id == inlineType.type }
            ?: throw NoSuchElementException("Could not find type-data for inline type ${inlineType.type}")
        return context.generate(inlineTypeData)
    }

    private fun collectMembers(typeData: TypeData, typeDataList: Collection<TypeData>): List<MemberData> {
        return buildList {
            typeData.supertypes.forEach { supertypeId ->
                typeDataList
                    .find { it.id == supertypeId }
                    ?.also { supertype -> addAll(collectMembers(supertype, typeDataList)) }
            }
            addAll(typeData.members)
        }
    }
}
