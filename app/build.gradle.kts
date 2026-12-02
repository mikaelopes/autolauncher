plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.mls.painel"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.mls.painel"
        minSdk = 26
        targetSdk = 35
        versionCode = 30
        versionName = "1.29"
    }

    // Fixed signing key so every new APK installs over the previous one.
    // The keystore is never committed: CI decodes it from the PAINEL_KEYSTORE_B64 secret.
    // Locally, point PAINEL_KEYSTORE at your copy (or leave it unset to use the debug key).
    val keystorePath = System.getenv("PAINEL_KEYSTORE")
    val keystorePassword = System.getenv("PAINEL_KEYSTORE_PASSWORD")
    val hasKeystore = !keystorePath.isNullOrBlank() && !keystorePassword.isNullOrBlank()

    signingConfigs {
        if (hasKeystore) {
            create("painel") {
                storeFile = file(keystorePath!!)
                storePassword = keystorePassword
                keyAlias = "painel"
                keyPassword = keystorePassword
            }
        }
    }

    buildTypes {
        debug {
            if (hasKeystore) signingConfig = signingConfigs.getByName("painel")
        }
        release {
            isMinifyEnabled = false
            if (hasKeystore) signingConfig = signingConfigs.getByName("painel")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.12.01")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("org.maplibre.gl:android-sdk-opengl:13.5.2")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
}
