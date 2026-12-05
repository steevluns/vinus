@file:Suppress("UnstableApiUsage")

pluginManagement {
    includeBuild("./compositeBuilds/plugins")
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}

include("app")
include(":abdm-android", ":downloader:core", ":downloader:monitor", ":shared:utils", ":shared:app", ":shared:compose-utils", ":shared:resources", ":shared:resources:contracts", ":shared:config", ":shared:updater", ":shared:auto-start")
project(":abdm-android").projectDir = file("abdm-android")
includeBuild("./compositeBuilds/shared") { name = "build-shared" }
