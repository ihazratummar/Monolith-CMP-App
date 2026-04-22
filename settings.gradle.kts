rootProject.name = "MonolithAudioRecorder"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.10.0"
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        mavenCentral()
    }
}

include(":composeApp")
include(":androidApp")

// Core modules
include(":core:database")
include(":core:audioEngine")

// Common Modules
include(":common:ui")

// Feature modules (placeholder)
include(":feature:recordscreen:ui")

// include(":feature:recorder")
