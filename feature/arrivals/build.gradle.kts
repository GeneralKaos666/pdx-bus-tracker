import com.android.build.api.variant.HostTestBuilder

plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.trimettransit.tracker.feature.arrivals"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        minSdk = 31
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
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
}

androidComponents {
    // AGP 9.5 disables unit tests on release, yet it still creates
    // generate<Variant>ComposePreviewRunfiles for every Compose variant and fails configuration
    // when that variant has no unit test. Re-enable release host unit tests.
    beforeVariants(selector().withBuildType("release")) { variant ->
        variant.hostTests[HostTestBuilder.UNIT_TEST_TYPE]?.enable = true
    }
}

dependencies {
    implementation(project(":common:model"))
    implementation(project(":common:ui"))
    implementation(project(":common:utils"))
    implementation(project(":common:map"))
    implementation(platform("androidx.compose:compose-bom:2026.12.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3:1.6.0-alpha03")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.activity:activity-compose:1.14.0-alpha03")
    implementation("androidx.core:core:1.20.0")
    implementation("androidx.core:core-ktx:1.20.0")
    implementation("androidx.preference:preference:1.2.1")
    implementation("net.danlew:android.joda:2.15.1")
    implementation("com.jakewharton.timber:timber:5.0.1")
}