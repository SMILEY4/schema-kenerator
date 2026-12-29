package io.github.smiley4.schemakenerator.test.perf

import io.github.smiley4.schemakenerator.core.CoreSteps.initial
import io.github.smiley4.schemakenerator.reflection.ReflectionSteps.analyzeTypeUsingReflection
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.doubles.shouldBeLessThan
import kotlin.reflect.typeOf
import kotlin.system.measureNanoTime

/**
 * Regression/performance-characterization test for Finding #3 in ANALYSIS_FINDINGS.md:
 * [io.github.smiley4.schemakenerator.reflection.analyzer.ReflectionTypeAnalyzerImpl] de-duplicates
 * discovered types via linear scans (`List.find`/`List.removeIf`) over all previously-seen types,
 * giving super-linear (measured ~O(n^1.5)) scaling instead of the expected ~linear scaling.
 *
 * This test analyzes a fixed set of 200 distinct generated types, then a 4x larger set of 800
 * distinct generated types (see `PerfFixtures200.kt`/`PerfFixtures800.kt`), and asserts the time
 * for the larger set is less than 6x the time for the smaller set. A roughly-linear implementation
 * should comfortably stay close to 4x; the current implementation measures ~8x+ on this exact setup.
 *
 * NOTE: this is inherently a timing-based test and could be flaky on heavily loaded/throttled CI
 * machines. It uses warm-up iterations and takes the minimum of several runs to reduce noise. If it
 * becomes a maintenance burden, consider tagging it to be excluded from default CI runs rather than
 * deleting it outright - the underlying scalability issue is real and worth guarding against.
 */
class ReflectionAnalysisScalingTest : StringSpec({

    "analyzing 4x as many distinct types should take well under 4x-squared as long" {
        val typesSmall = perfAllTypes200()
        val typesLarge = perfAllTypes800()

        // warm up the JIT with both workloads before measuring
        repeat(3) {
            initial(typeOf<String>(), typesSmall).analyzeTypeUsingReflection()
            initial(typeOf<String>(), typesLarge).analyzeTypeUsingReflection()
        }

        val timesSmall = (1..5).map {
            measureNanoTime { initial(typeOf<String>(), typesSmall).analyzeTypeUsingReflection() }
        }
        val timesLarge = (1..5).map {
            measureNanoTime { initial(typeOf<String>(), typesLarge).analyzeTypeUsingReflection() }
        }

        val timeSmall = timesSmall.min().toDouble()
        val timeLarge = timesLarge.min().toDouble()
        val ratio = timeLarge / timeSmall

        println("200 types: ${timeSmall / 1_000_000.0} ms, 800 types: ${timeLarge / 1_000_000.0} ms, ratio: $ratio")

        ratio.shouldBeLessThan(6.0)
    }
})
