import com.android.build.api.artifact.SingleArtifact
import com.android.build.api.variant.BuiltArtifact
import com.android.build.api.variant.BuiltArtifacts
import com.android.build.api.variant.BuiltArtifactsLoader
import com.android.build.api.variant.HostTestBuilder
import java.io.File
import java.nio.file.Files
import java.nio.file.StandardCopyOption

// Pin gradle-play-publisher's build-classpath transitive deps (guava, httpclient) to
// patched versions that close open Dependabot advisories. Build tooling only, never in
// the APK. Direct classpath deps so the submitted graph records patched versions.
buildscript {
    dependencies {
        classpath("com.google.guava:guava:33.8.0-jre")
        classpath("org.apache.httpcomponents:httpclient:4.5.14")
    }
}

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.github.triplet.play") version "4.1.2"
    id("org.jetbrains.kotlin.plugin.serialization") version "2.5.0"
}

// AGP's produceMergeComposeMapping tokenizer cannot parse the compiler-generated
// suspend descriptor for Glance's provideGlance (NextArrivalsWidget), which emits a
// benign "Failed to collect Compose stack trace mapping" warning, dropping that single
// method's group-key mapping. The app never enables ComposeStackTraceMode.GroupKeys, so
// the mapping file has no runtime consumer; disable it to silence the warning.
// Re-enable (remove this block) if group-key stack traces are ever turned on.
composeCompiler {
    includeComposeMappingFile.set(false)
}

// Single source of truth for the release versionCode fallback. With Play credentials
// configured, GPP's AUTO strategy overrides this with `default + max(0, liveMax - default + 1)`;
// without credentials this exact value is what's baked into release builds.
val releaseVersionCode = 7728

abstract class RenameApkTask : DefaultTask() {
    @get:Internal
    abstract val builtArtifactsLoader: Property<BuiltArtifactsLoader>

    @get:InputDirectory
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val input: DirectoryProperty

    @get:OutputDirectory
    abstract val output: DirectoryProperty

    @get:Input
    abstract val variantName: Property<String>

    @TaskAction
    fun renameApk() {
        val builtArtifacts = builtArtifactsLoader.get().load(input.get())
        val outDir = output.get().asFile
        outDir.deleteRecursively()
        outDir.mkdirs()
        builtArtifacts!!.elements.forEach { artifact ->
            val newName = "PdxBusTracker-${variantName.get()}-${artifact.versionName}.apk"
            Files.copy(
                File(artifact.outputFile).toPath(),
                File(output.get().asFile, newName).toPath(),
                StandardCopyOption.REPLACE_EXISTING
            )
        }
    }
}

abstract class PrintVersionCodeTask : DefaultTask() {
    @get:Input
    abstract val hardcodedVersionCode: Property<Int>

    @get:Input
    @get:Optional
    abstract val credentialsConfigured: Property<Boolean>

    /** GPP's processReleaseVersionCodes output; present only when Play credentials are configured. */
    @get:InputFiles
    @get:PathSensitive(PathSensitivity.NONE)
    @get:Optional
    abstract val resolvedCodesFile: RegularFileProperty

    @TaskAction
    fun print() {
        val codesFile = resolvedCodesFile.orNull?.asFile
        if (credentialsConfigured.getOrElse(false) && codesFile != null && codesFile.exists()) {
            val code = codesFile.readLines().firstOrNull { it.isNotBlank() }?.trim()
            if (code != null) {
                logger.lifecycle("PDX Bus Tracker release versionCode: $code (AUTO-resolved from Play)")
                return
            }
        }
        logger.lifecycle(
            "PDX Bus Tracker release versionCode: ${hardcodedVersionCode.get()} " +
                "(GPP disabled - hardcoded defaultConfig fallback, cannot be uploaded to Play)"
        )
    }
}

android {
    namespace = "com.trimettransit.tracker"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        applicationId = "com.trimettransit.tracker"
        minSdk = 31
        targetSdk = 37
        versionCode = releaseVersionCode
        versionName = "4.22.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        create("release") {
            storeFile = file(project.findProperty("STORE_FILE") ?: "release.keystore")
            val storePw = project.findProperty("STORE_PASSWORD") as? String ?: System.getenv("STORE_PASSWORD")
            val alias = project.findProperty("KEY_ALIAS") as? String ?: System.getenv("KEY_ALIAS")
            val keyPw = project.findProperty("KEY_PASSWORD") as? String ?: System.getenv("KEY_PASSWORD")
            val isReleaseBuild = gradle.startParameter.taskNames.any { it.lowercase().contains("release") }
            if (storePw != null && alias != null && keyPw != null) {
                storePassword = storePw
                keyAlias = alias
                keyPassword = keyPw
            } else if (project.hasProperty("releaseSigningFallback")) {
                storePassword = "android"
                keyAlias = "release"
                keyPassword = "android"
            } else if (isReleaseBuild) {
                throw GradleException(
                    "Release signing env vars STORE_PASSWORD/KEY_ALIAS/KEY_PASSWORD not set. " +
                        "Set them or build with -PreleaseSigningFallback=true."
                )
            }
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        debug {
            // Deliberate: debug shares the release key so a debug build can be installed as an
            // upgrade over the Play-signed app on the single test device. Debug APKs stay local;
            // never distribute them (debuggable + Play signature).
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        buildConfig = true
    }

    lint {
        abortOnError = true
        baseline = file("lint-baseline.xml")
    }

    // AGP registers generate<Variant>ComposePreviewRunfiles for every Compose variant and
    // fails configuration when unit tests exclude Android resources. Tests stay plain JUnit;
    // this only puts the merged resources on the test classpath.
    testOptions {
        unitTests {
            isIncludeAndroidResources = true
        }
    }

    packaging {
        resources {
            excludes += setOf(
                "META-INF/DEPENDENCIES", "META-INF/LICENSE", "META-INF/LICENSE.txt",
                "META-INF/NOTICE", "META-INF/NOTICE.txt"
            )
        }
    }

    playConfigs {
        maybeCreate("release").resolutionStrategy.set(com.github.triplet.gradle.androidpublisher.ResolutionStrategy.AUTO)
    }
}

val playCredentialsConfigured = System.getenv("ANDROID_PUBLISHER_CREDENTIALS") != null ||
    project.hasProperty("playServiceAccountJsonPath")

play {
    enabled.set(playCredentialsConfigured)
    if (project.hasProperty("playServiceAccountJsonPath")) {
        serviceAccountCredentials.set(file(project.property("playServiceAccountJsonPath").toString()))
    }
}

// Explicit opt-in guard: attempt to build for Play with no credentials would silently bake the
// hardcoded fallback code (possibly stale vs. the live Play max). Fail fast instead.
if (providers.gradleProperty("publishToPlay").isPresent && !playCredentialsConfigured) {
    throw GradleException(
        "-PpublishToPlay requested but no Play credentials are configured. " +
            "Set ANDROID_PUBLISHER_CREDENTIALS or the playServiceAccountJsonPath property " +
            "(in ~/.gradle/gradle.properties) so the AUTO versionCode bump can run."
    )
}

androidComponents {
    // AGP 9.5 disables unit tests on release by default, yet it still registers
    // generate<Variant>ComposePreviewRunfiles for every Compose variant and fails
    // configuration when that variant has no unit test. Re-enable them so configuration works.
    beforeVariants(selector().withBuildType("release")) { variant ->
        variant.hostTests[HostTestBuilder.UNIT_TEST_TYPE]?.enable = true
    }

    onVariants(selector().all()) { variant ->
        val renameTask = tasks.register(
            "renameApkFor${variant.name.replaceFirstChar { it.uppercase() }}",
            RenameApkTask::class.java
        ) {
            output.set(layout.buildDirectory.dir("outputs/renamed_apks/${variant.name}"))
            variantName.set(variant.name)
            builtArtifactsLoader.set(variant.artifacts.getBuiltArtifactsLoader())
        }
        variant.artifacts.use(renameTask)
            .wiredWith { it.input }
            .toListenTo(SingleArtifact.APK)
    }

    onVariants(selector().withBuildType("release")) { variant ->
        val fallbackCode = releaseVersionCode
        val codesTask = if (playCredentialsConfigured) {
            tasks.named("processReleaseVersionCodes")
        } else {
            null
        }
        tasks.register("printReleaseVersionCode", PrintVersionCodeTask::class.java) {
            group = "Publishing"
            description = "Prints the effective release versionCode (AUTO-resolved from Play, or the hardcoded fallback)."
            hardcodedVersionCode.set(fallbackCode)
            credentialsConfigured.set(playCredentialsConfigured)
            if (codesTask != null) {
                dependsOn(codesTask)
                resolvedCodesFile.set(layout.buildDirectory.file("intermediates/gpp/release/available-version-codes.txt"))
            }
        }
    }
}

dependencies {
    // Modularized projects
    implementation(project(":feature:home"))
    implementation(project(":feature:stops"))
    implementation(project(":feature:trips"))
    implementation(project(":feature:arrivals"))
    implementation(project(":feature:settings"))
    implementation(project(":common:ui"))
    implementation(project(":common:model"))
    implementation(project(":common:utils"))
    implementation(project(":common:map"))
    implementation(project(":component:transit"))
    implementation(project(":component:localdata"))

    // AndroidX Core
    implementation("androidx.core:core:1.20.0")
    // Compose
    implementation(platform("androidx.compose:compose-bom:2026.12.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3:1.6.0-alpha03")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.activity:activity-compose:1.14.0-alpha03")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.navigation:navigation-compose:2.10.2")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0")
    debugImplementation("androidx.compose.ui:ui-tooling")

    // UI
    implementation("com.google.android.material:material:1.14.0")

    // Preference/Settings
    implementation("androidx.preference:preference:1.2.1")

    // Home-screen widget (Glance) + its background refresh (WorkManager)
    implementation("androidx.glance:glance-appwidget:1.3.0-alpha02")
    implementation("androidx.glance:glance-material3:1.3.0-alpha02")
    implementation("androidx.work:work-runtime-ktx:2.12.0")

    // Logging (Timber tree planted in TrimetTransitTracker)
    implementation("com.jakewharton.timber:timber:5.0.1")

    // Testing
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.json:json:20261213")
    testImplementation("net.danlew:android.joda:2.15.1")
}
