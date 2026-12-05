import MyPlugins
import Plugins

plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.compose")
    id(Plugins.Kotlin.serialization)
    id(Plugins.ksp)
    id("com.mikepenz.aboutlibraries.plugin") version "15.2.0"
    id(MyPlugins.androidBase)
    id(MyPlugins.composeAndroid)
}

android {
    namespace = "com.abdownloadmanager.android"
    compileSdk = 37
    defaultConfig { minSdk = 26 }
    buildFeatures { compose = true; buildConfig = true }
}

dependencies {
    implementation(project(":shared:app"))
    implementation(libs.compose.runtime)
    implementation(libs.compose.foundation)
    implementation(libs.androidx.activity.compose)
    implementation(libs.decompose.jbCompose)
    implementation(libs.aboutLibraries.core)
    implementation(libs.androidx.camera.camera2)
    implementation(libs.androidx.camera.compose)
    implementation(libs.androidx.camera.lifecycle)
    implementation(libs.zxing.core)
    ksp(libs.arrow.opticKsp)
}
