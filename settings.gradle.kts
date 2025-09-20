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
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()              // حتماً باید این باشد
        mavenCentral()        // برای بقیه پلاگین‌ها
        gradlePluginPortal()  // برای هر پلاگین که Gradle Central نداشته باشد
    }
}

rootProject.name = "GoldenHabit"
include(":app")
