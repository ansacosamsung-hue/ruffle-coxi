
// Top-level build file.
// ktlint desativado temporariamente devido a falha
// na resolução do plugin no GitHub Actions.

plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidLibrary) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.cargoNdkAndroid) apply false
}
