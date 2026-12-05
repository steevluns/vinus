dependencyResolutionManagement{
    versionCatalogs {
        create("libs"){
            from(files("../gradle/libs.versions.toml"))
        }
    }
}

// Resolve ABDM's local build-logic modules instead of looking for them on Maven Central.
includeBuild("../compositeBuilds/plugins")
includeBuild("../compositeBuilds/shared") {
    name = "abdm-shared-build"
}
