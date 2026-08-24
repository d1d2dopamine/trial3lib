pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "trial3lib"

// One module on purpose. The Material shim is a package inside it, not a second
// module: the shells it forwards to are internal, and internal does not cross a
// module boundary in Kotlin.
include(":trial3lib")
