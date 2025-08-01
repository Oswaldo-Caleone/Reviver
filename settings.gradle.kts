pluginManagement {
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
    plugins {
        id("com.android.application") version "7.4.2" // ou sua versão
        id("org.jetbrains.kotlin.android") version "1.9.0" // mesma versão em todos lugares
        id("androidx.navigation.safeargs.kotlin") version "2.7.7" // Use a versão mais recente
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_PROJECT) // Permite repositórios no build.gradle
}

rootProject.name = "Reviver"
include(":app")


