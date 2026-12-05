buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:8.2.0")
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.22")
    }
}

// ATENÇÃO: não declare "allprojects { repositories { ... } }" aqui.
// O settings.gradle.kts usa RepositoriesMode.FAIL_ON_PROJECT_REPOS,
// então os repositórios vêm só de lá. Declarar nos dois quebra o build.
