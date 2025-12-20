import java.util.Properties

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

// 從專案根目錄讀取 secrets.properties 檔案
// 該檔案用於存放敏感資訊（例如 GitHub Packages 的帳號與 Token
val secretsProperties = Properties().apply {
    val file = File(rootDir, "secrets.properties")
    if (file.exists()) {
        load(file.inputStream())
    }
}

val gprUser: String? = secretsProperties.getProperty("gpr.user")
val gprKey: String? = secretsProperties.getProperty("gpr.key")

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()

        // GitHub Packages
        maven {
            url = uri("https://maven.pkg.github.com/fries49923/KtMavenPublishTest")
            credentials {
                // 使用環境變數或 secrets.properties 提供帳號與 Token
                username = gprUser ?: System.getenv("USERNAME")
                password = gprKey ?: System.getenv("TOKEN")
            }
        }
    }
}

rootProject.name = "KtGitPackageTest"
include(":app")
