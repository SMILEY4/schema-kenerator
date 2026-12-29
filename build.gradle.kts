import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

plugins {
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.dokka) apply false
    alias(libs.plugins.dependencycheck) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.maven.publish) apply false
    alias(libs.plugins.versions) apply false
    alias(libs.plugins.mkdocs)
}

subprojects {

    repositories {
        mavenCentral()
    }

    plugins.withId("org.jetbrains.kotlin.jvm") {

        val versionJvmCompile = libs.versions.jvm.compile.get().toInt()
        val versionJvmTarget = libs.versions.jvm.target.get()

        // Kotlin Toolchain
        extensions.configure<KotlinJvmProjectExtension> {
            jvmToolchain(versionJvmCompile)
            compilerOptions {
                jvmTarget.set(JvmTarget.fromTarget(versionJvmTarget))
            }
        }

        // Java Toolchain
        extensions.configure<JavaPluginExtension> {
            toolchain {
                languageVersion.set(JavaLanguageVersion.of(versionJvmCompile))
            }
        }

        // JVM Compatibility
        tasks.withType<JavaCompile>().configureEach {
            sourceCompatibility = versionJvmTarget
            targetCompatibility = versionJvmTarget
        }
    }

}

// ---------------------------------------------------------------------------------------------
// Verifies that modules whose public API exposes types from another schema-kenerator module
// declare that dependency as `api(...)` and not `implementation(...)`, so the dependency actually
// shows up on a consumer's compile classpath (Gradle Module Metadata's "apiElements" variant).
// See ANALYSIS_FINDINGS.md, Finding #1: as of now, this intentionally FAILS for every module below,
// since all of them currently (incorrectly) declare these as `implementation(...)`.
// ---------------------------------------------------------------------------------------------
val expectedApiModuleDependencies = mapOf(
    "schema-kenerator-reflection" to setOf("schema-kenerator-core"),
    "schema-kenerator-serialization" to setOf("schema-kenerator-core", "schema-kenerator-jsonschema"),
    "schema-kenerator-swagger" to setOf("schema-kenerator-core"),
    "schema-kenerator-jsonschema" to setOf("schema-kenerator-core"),
    "schema-kenerator-jackson" to setOf("schema-kenerator-core"),
    "schema-kenerator-jackson-jsonschema" to setOf(
        "schema-kenerator-core",
        "schema-kenerator-jackson",
        "schema-kenerator-jsonschema"
    ),
    "schema-kenerator-jackson-swagger" to setOf(
        "schema-kenerator-core",
        "schema-kenerator-jackson",
        "schema-kenerator-swagger"
    ),
    "schema-kenerator-validation-swagger" to setOf("schema-kenerator-core", "schema-kenerator-swagger"),
)

val verifyApiDependencies by tasks.registering {
    group = "verification"
    description = "Verifies sibling-module dependencies whose types appear in a module's public API are declared as api(...)."
}

expectedApiModuleDependencies.forEach { (projectName, expectedApiDeps) ->
    val proj = project(":$projectName")
    proj.afterEvaluate {
        val metadataTask = proj.tasks.named("generateMetadataFileForMavenPublication")
        val checkTask = proj.tasks.register("verifyApiDependencies") {
            group = "verification"
            description = "Verifies that $projectName declares api(...) dependencies on: $expectedApiDeps"
            dependsOn(metadataTask)
            val moduleFile = proj.layout.buildDirectory.file("publications/maven/module.json")
            inputs.file(moduleFile)
            doLast {
                val json = groovy.json.JsonSlurper().parse(moduleFile.get().asFile) as Map<*, *>
                @Suppress("UNCHECKED_CAST")
                val variants = json["variants"] as List<Map<*, *>>
                val apiElements = variants.first { it["name"] == "apiElements" }
                @Suppress("UNCHECKED_CAST")
                val apiDependencyModules = (apiElements["dependencies"] as? List<Map<*, *>> ?: emptyList())
                    .map { it["module"] as String }
                    .toSet()
                val missing = expectedApiDeps - apiDependencyModules
                if (missing.isNotEmpty()) {
                    throw GradleException(
                        "Project '$projectName' is missing api(...) dependency on $missing. " +
                            "These modules' types appear in '$projectName's public API, so the dependency " +
                            "must be declared with api(...) instead of implementation(...) so it is included " +
                            "in the 'apiElements' variant (currently only: $apiDependencyModules). " +
                            "See ANALYSIS_FINDINGS.md, Finding #1."
                    )
                }
            }
        }
        verifyApiDependencies.configure { dependsOn(checkTask) }
    }
}

subprojects {
    tasks.matching { it.name == "check" }.configureEach {
        dependsOn(verifyApiDependencies)
    }
}

mkdocs {
    sourcesDir = "."
    buildDir = "./build/mkdocs"
    updateSiteUrl = true
    publish {
        branch = "gh-pages"
        version = "2.x"
        rootRedirect = true
        rootRedirectTo = "latest"
        setVersionAliases("latest")
        generateVersionsFile = true
    }
    python {
        minPythonVersion = "3.12"
    }
}
