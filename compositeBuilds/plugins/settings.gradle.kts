dependencyResolutionManagement{
    versionCatalogs {
        create("libs"){
            from(files("../../gradle/libs.versions.toml"))
        }
    }
}
include("git-version-plugin")
include("installer-plugin")
include("common-android")

// The plugin builds depend on the shared platform module from this composite build.
includeBuild("../shared") {
    name = "abdm-shared-build"
}
