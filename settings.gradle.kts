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

rootProject.name = "NexPlay"
include(
    ":app",
    ":core:designsystem",
    ":core:common",
    ":core:model",
    ":core:database",
    ":core:datastore",
    ":core:navigation",
    ":core:ui",
    ":domain",
    ":data",
    ":player",
    ":feature-home",
    ":feature-video",
    ":feature-audio",
    ":feature-settings",
    ":feature-search"
)
