import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

// 签名：CI 从 SIGNING_* secrets 注入；本地可用 keystore.properties（不入库）。
fun resolveSigning(): Map<String, String>? {
    val envStore = System.getenv("SIGNING_STORE_FILE")
    if (!envStore.isNullOrBlank()) {
        return mapOf(
            "storeFile" to envStore,
            "storePassword" to (System.getenv("SIGNING_STORE_PASSWORD") ?: ""),
            "keyAlias" to (System.getenv("SIGNING_KEY_ALIAS") ?: ""),
            "keyPassword" to (System.getenv("SIGNING_KEY_PASSWORD") ?: ""),
        )
    }
    val f = rootProject.file("keystore.properties")
    if (f.exists()) {
        val p = Properties()
        f.inputStream().use { p.load(it) }
        return mapOf(
            "storeFile" to rootProject.file(p.getProperty("storeFile", "lvmu-release.jks")).absolutePath,
            "storePassword" to p.getProperty("storePassword", ""),
            "keyAlias" to p.getProperty("keyAlias", ""),
            "keyPassword" to p.getProperty("keyPassword", ""),
        )
    }
    return null
}

android {
    namespace = "com.lvmu.matting"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.lvmu.matting"
        minSdk = 26
        targetSdk = 35
        versionCode = (project.findProperty("ciRun") as? String)?.toIntOrNull() ?: 1
        versionName = "1.1"
        ndk { abiFilters += listOf("arm64-v8a") }
    }

    val sig = resolveSigning()
    if (sig != null) {
        signingConfigs {
            create("releaseKey") {
                storeFile = file(sig["storeFile"]!!)
                storePassword = sig["storePassword"]
                keyAlias = sig["keyAlias"]
                keyPassword = sig["keyPassword"]
            }
        }
    }
    buildTypes {
        getByName("release") {
            if (sig != null) signingConfig = signingConfigs.getByName("releaseKey")
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        // debug 用同一把 key，install -r 可直接覆盖调试版
        getByName("debug") {
            if (sig != null) signingConfig = signingConfigs.getByName("releaseKey")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true }
    packaging {
        resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" }
        jniLibs { useLegacyPackaging = true }
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.10.00"))
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.6")

    implementation("androidx.camera:camera-core:1.3.4")
    implementation("androidx.camera:camera-camera2:1.3.4")
    implementation("androidx.camera:camera-lifecycle:1.3.4")
    implementation("androidx.camera:camera-view:1.3.4")

    implementation("org.tensorflow:tensorflow-lite:2.14.0")
    implementation("org.tensorflow:tensorflow-lite-gpu:2.14.0")   // GPU delegate（不支持时自动回退 NNAPI/CPU）
}
