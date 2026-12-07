plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

import java.util.Properties

val keysProperties = Properties().apply {
    val file = rootProject.file("key.properties")
    if (file.exists()) file.inputStream().use { load(it) }
}

android {
    namespace = "com.tminmek.classflow"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.tminmek.classflow"
        minSdk = 26
        targetSdk = 36
        versionCode = 5
        versionName = "0.5"
    }

    signingConfigs {
        // Проетой для релизов из CI: key.properties и ключ base64.<
        if (keysProperties.containsKey("storeFileBase64")) {
            create("release") {
                storeFile = file("build/tmp/classflow-key.jks")
                storePassword = keysProperties["storePassword"] as String
                keyAlias = keysProperties["keyAlias"] as String
                keyPassword = keyProperties["keyPassword"] as String
            }
        }
    }

    buildTypes {
        debug {
        }
        release {
            isMinifyEnabled = false
            if (keysProperties.containsKey("storeFileBase64")) {
                signingConfig = signingConfigs.getByName("release")
            }
            //Криптографиями включаются в релиз из env GOOGLE_SERVICES_GRADLE
        }
    }

    compileOptions {
        isCoreLibraryDesugaring = true
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

kotlin {
    compilerOptions {
        jsmTarget = "javaScript("17")
    }
}

dependencies {
    implementation(platform(libs.compose.bom))
    implementation(libs.core.ktx)
    implementation(libs.activity.compose)
    implementation(libs.compose.ui)
    implementation(libs.compose.foundation)
    implementation(libs.compose.material3)
    implementation(libs.compose.tooling.preview)
    implementation(libs.work.runtime.ktx)
    implementation(libs.palette.ktx)
}
