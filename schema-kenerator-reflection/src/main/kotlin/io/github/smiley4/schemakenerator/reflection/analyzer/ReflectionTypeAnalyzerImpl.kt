package io.github.smiley4.schemakenerator.reflection.analyzer

import io.github.smiley4.schemakenerator.core.data.InitialKTypeData
import io.github.smiley4.schemakenerator.core.data.TypeData
import io.github.smiley4.schemakenerator.core.data.TypeDataGroup
import io.github.smiley4.schemakenerator.core.data.TypeId
import io.github.smiley4.schemakenerator.core.data.TypeName
import io.github.smiley4.schemakenerator.core.data.TypeParameterData
import io.github.smiley4.schemakenerator.core.data.WrappedTypeData
import io.github.smiley4.schemakenerator.core.data.TypeDataUtils.matches
import io.github.smiley4.schemakenerator.reflection.data.TypeRedirect
import kotlin.reflect.KClass
import kotlin.reflect.KType
import kotlin.reflect.typeOf

internal class ReflectionTypeAnalyzerImpl(
    /**
     * redirect types to other types, i.e. when a type is found as a key, the corresponding type will be processed instead
     */
    private val typeRedirects: List<TypeRedirect>,
    /**
     * List of modules for type analysis. First matching module is used to analyze a given type.
     */
    private val modules: List<ReflectionTypeAnalyzerModule>
) : ReflectionTypeAnalyzer {

    companion object {

        @OptIn(ExperimentalUnsignedTypes::class)
        val DEFAULT_REDIRECTS = mapOf(
            typeOf<BooleanArray>() to typeOf<Array<Boolean>>(),
            typeOf<ByteArray>() to typeOf<Array<Byte>>(),
            typeOf<UByteArray>() to typeOf<Array<UByte>>(),
            typeOf<ShortArray>() to typeOf<Array<Short>>(),
            typeOf<UShortArray>() to typeOf<Array<UShort>>(),
            typeOf<CharArray>() to typeOf<Array<Char>>(),
            typeOf<IntArray>() to typeOf<Array<Int>>(),
            typeOf<UIntArray>() to typeOf<Array<UInt>>(),
            typeOf<LongArray>() to typeOf<Array<Long>>(),
            typeOf<ULongArray>() to typeOf<Array<ULong>>(),
            typeOf<FloatArray>() to typeOf<Array<Float>>(),
            typeOf<DoubleArray>() to typeOf<Array<Double>>(),
        )
    }

    /**
     * Fast lookup index mirroring the types already added to the `knownTypeData` list passed through
     * [analyzeClass], keyed by the same criteria used to detect an already-parsed type (identifying
     * name, descriptive name and type parameters - see [matchKeyOf]). Also tracks the index of each
     * type's placeholder within the `knownTypeData` list, so it can be replaced with the final result
     * in O(1) instead of via a linear `removeIf`+`add`.
     * Avoids repeated linear scans (`List.find`/`List.removeIf`) over all previously discovered types,
     * which otherwise makes analysis of a type graph with many distinct types super-linear.
     */
    private val knownTypeDataByMatchKey = mutableMapOf<String, TypeData>()
    private val placeholderIndexByMatchKey = mutableMapOf<String, Int>()

    /**
     * @return a key uniquely identifying a type for de-duplication purposes, matching the criteria
     * used by [io.github.smiley4.schemakenerator.core.data.TypeDataUtils.matches] when called with
     * `compareIdentifyingName = true, compareDescriptiveName = true, compareTypeParameters = true`.
     */
    private fun matchKeyOf(identifyingName: TypeName, descriptiveName: TypeName, typeParameters: List<TypeParameterData>): String {
        return buildString {
            append(identifyingName.full).append('\u0000').append(identifyingName.short).append('\u0001')
            append(descriptiveName.full).append('\u0000').append(descriptiveName.short).append('\u0001')
            typeParameters.forEach { append(it.type.id).append('\u0000') }
        }
    }

    /**
     * Analyze the given input type bundle
     */
    fun analyze(input: InitialKTypeData): TypeDataGroup {
        val knownTypeData = mutableListOf<TypeData>()

        input.associatedTypes.forEach { analyze(it, knownTypeData) }

        val root = analyze(input.type, knownTypeData)

        return TypeDataGroup(
            rootId = root.typeData.id,
            data = knownTypeData.associateBy { it.id }
        )
    }


    /**
     * Analyze the given type and adds new results to the given collection.
     * @param type the type to process
     * @param knownTypeData the already known type data. Adds new results to this collection.
     */
    private fun analyze(type: KType, knownTypeData: MutableList<TypeData>): WrappedTypeData {
        return if (type.classifier is KClass<*>) {
            analyzeClass(type, type.classifier as KClass<*>, emptyList(), knownTypeData)
        } else {
            throw IllegalArgumentException("Type is not a class: '${type.classifier}'.")
        }
    }


    override fun analyze(
        type: KType,
        clazz: KClass<*>,
        knownTypeParameters: List<TypeParameterData>,
        knownTypeData: MutableList<TypeData>
    ): WrappedTypeData {
        return analyzeClass(type, clazz, knownTypeParameters, knownTypeData)
    }


    /**
     * Parses the given type as class and adds the results to the given collection
     * @param type the input type to parse
     * @param clazz the input class to parse
     * @param knownTypeParameters already parsed type parameter data
     * @param knownTypeData the already known type data. Adds new results to this collection.
     */
    @Suppress("LongMethod")
    private fun analyzeClass(
        type: KType,
        clazz: KClass<*>,
        knownTypeParameters: List<TypeParameterData>,
        knownTypeData: MutableList<TypeData>
    ): WrappedTypeData {

        // check type redirects
        val matchingRedirect = typeRedirects.findLast { it.matches(type) }
        if(matchingRedirect != null) {
            return analyze(matchingRedirect.buildTargetType(type), knownTypeData)
        }

        // find matching analyzer module for type
        val module = modules.firstOrNull { it.applies(type, clazz) }
            ?: throw IllegalArgumentException("No analysis module matches the given type '$type'.")

        // create minimal type data
        val id = TypeId.create()
        val minimalTypeData = module.preAnalyze(
            ReflectionTypeAnalyzerModule.Context(
                analyzer = this,
                id = id,
                type = type,
                clazz = clazz,
                knownTypeParameters = knownTypeParameters,
                knownTypeData = knownTypeData
            )
        )

        // check type has already been parsed
        val matchKey = matchKeyOf(minimalTypeData.identifyingName, minimalTypeData.descriptiveName, minimalTypeData.typeParameters)
        val existing = knownTypeDataByMatchKey[matchKey]
        if (existing != null) {
            return WrappedTypeData(
                typeData = existing,
                nullable = type.isMarkedNullable,
            )
        }

        // add placeholder to break out of some infinite recursions
        val placeholder = TypeData.createPlaceholder(
            id,
            minimalTypeData.identifyingName,
            minimalTypeData.descriptiveName,
            minimalTypeData.typeParameters
        )
        knownTypeData.add(placeholder)
        knownTypeDataByMatchKey[matchKey] = placeholder
        placeholderIndexByMatchKey[matchKey] = knownTypeData.size - 1

        // analyze type
        val wrappedTypeData = module.analyze(
            ReflectionTypeAnalyzerModule.Context(
                analyzer = this,
                id = id,
                type = type,
                clazz = clazz,
                knownTypeParameters = knownTypeParameters + minimalTypeData.typeParameters,
                knownTypeData = knownTypeData
            ),
            minimalTypeData
        )

        // handle analysis result
        return wrappedTypeData.also { result ->
            val placeholderIndex = placeholderIndexByMatchKey.remove(matchKey)
            if (placeholderIndex != null && knownTypeData[placeholderIndex] === placeholder) {
                knownTypeData[placeholderIndex] = result.typeData
            } else {
                // fallback: placeholder position could not be determined reliably, fall back to a linear search
                knownTypeData.removeIf {
                    it.matches(
                        other = result.typeData,
                        compareId = false,
                        compareIdentifyingName = true,
                        compareDescriptiveName = true,
                        compareTypeParameters = true,
                        compareMembers = false
                    )
                }
                knownTypeData.add(result.typeData)
            }
            knownTypeDataByMatchKey[matchKey] = result.typeData
        }
    }

}
