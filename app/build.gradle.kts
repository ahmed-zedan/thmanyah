plugins {
    alias(libs.plugins.thmanyah.android.application)
    alias(libs.plugins.thmanyah.hilt)
    alias(libs.plugins.thmanyah.android.network)
}

android {
    namespace = "com.thmanyah"

    defaultConfig {
        applicationId = "com.thmanyah"
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    buildFeatures {
        buildConfig = true
    }
}

dependencies {
    implementation(libs.paging.runtime)
    implementation(libs.paging.compose)
    implementation(libs.dynamicanimation)
}