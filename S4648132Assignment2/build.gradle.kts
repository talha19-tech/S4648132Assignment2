plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    // Use the correct alias for the compose compiler plugin
    alias(libs.plugins.compose.compiler) apply false
    alias(libs.plugins.hilt.android) apply false
    // build.gradle.kts with version catalog alias
    alias(libs.plugins.ksp) apply false
}



