plugins {
    id("com.android.library")
}

android {
    namespace = "com.trimettransit.tracker.util"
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
}

dependencies {
    implementation("net.danlew:android.joda:2.15.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")

    // Testing
    testImplementation("junit:junit:4.13.2")
    testImplementation("net.danlew:android.joda:2.15.1")
}