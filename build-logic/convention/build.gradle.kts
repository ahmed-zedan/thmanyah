import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
}

group = "com.thmanyah.buildlogic"

// Configure the build-logic plugins to target JDK 17
// This matches the JDK used to build the project, and is not related to what is running on device.
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.android.tools.common)
    compileOnly(libs.compose.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
    implementation(libs.truth)
}

tasks {
    validatePlugins {
        enableStricterValidation = true
        failOnWarning = true
    }
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = libs.plugins.thmanyah.android.application.get().pluginId
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("hilt") {
            id = libs.plugins.thmanyah.hilt.get().pluginId
            implementationClass = "HiltConventionPlugin"
        }
        register("androidNetwork") {
            id = libs.plugins.thmanyah.android.network.get().pluginId
            implementationClass = "NetworkConventionPlugin"
        }
    }
}