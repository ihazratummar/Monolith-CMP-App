/**
 * Root build configuration for Monolith Audio Recorder.
 *
 * AGP 9 Migration Guide:
 * 1. Built-in Kotlin Support: AGP 9.0+ includes built-in Kotlin support. The 'kotlin-android' 
 *    plugin is no longer required in Android-only modules.
 * 2. KMP Compatibility: The 'kotlin-multiplatform' plugin is incompatible with 
 *    'com.android.application' or 'com.android.library' when applied to the same module.
 *    For KMP modules with Android targets, use 'com.android.kotlin.multiplatform.library'.
 * 3. Toolchain Requirements: AGP 9.x requires Gradle 9.3.1 or higher and JDK 21 to run the build.
 */
plugins {
    // this is necessary to avoid the plugins to be loaded multiple times
    // in each subproject's classloader
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidLibrary) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.androidKmpLibrary) apply false

    alias(libs.plugins.kotlinx.serialization) apply false

}
