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
        google()
        mavenCentral()
    }
}

rootProject.name = "AssignmentSubmissions"
include(":app")
include(":app:project1")
include(":app:project2")
include(":app:project3")
include(":app:project4")
include(":app:project5")
include(":app:project6")
include(":app:classexercises")
include(":app:project1toastmessage")
include(":app:project2snackbarmessages")
include(":app:project3dialogmessages")
include(":app:project4topbarapp")
include(":app:dicerollerapp")
