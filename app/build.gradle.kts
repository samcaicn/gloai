import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

// 无幕直播抠像 demo：CameraX 实时画面 + 人像分割（MediaPipe selfie_multiclass）
// + 时域背景重建（videocut WMRemover「紧邻帧补齐」原理的反向操作）。
// 签名：CI 从 SIGNING_* secrets 注入（gloai 系列固定证书）；本地可用 keystore.properties（不入库）。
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
    namespace = "com.lvmu.livematting"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.lvmu.livematting"
        minSdk = 28
        targetSdk = 35
        versionCode = (project.findProperty("ciRun") as? String)?.toIntOrNull() ?: 1
        versionName = "1.0"

        // 背景重建降采样尺寸（时域中值的计算网格；分割输入仍是 256x256）
        buildConfigField("int", "BG_W", "240")
        buildConfigField("int", "BG_H", "180")
        resValue("string", "app_label", "\"无幕直播\"")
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
        release {
            if (sig != null) signingConfig = signingConfigs.getByName("releaseKey")
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        // debug 用同一把 key，install -r 可直接覆盖调试版
        debug {
            if (sig != null) signingConfig = signingConfigs.getByName("releaseKey")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true; buildConfig = true }

    testOptions {
        // BackgroundRestorer 使用 android.util.Log / SystemClock；
        // JVM 单测下让这些 android.* 桩返回默认值而不是抛 "not mocked"。
        unitTests.isReturnDefaultValues = true
        unitTests.all {
            it.testLogging.showStandardStreams = true
        }
    }

    lint {
        // 直播场景固定竖屏、只打 arm64（与 version2 同口径），这两条属于刻意取舍，关掉建议型告警
        disable += listOf("LockedOrientationActivity", "ChromeOsAbiSupport")
    }
    packaging {
        resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" }
        jniLibs { useLegacyPackaging = true }
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")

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

    // MediaPipe Tasks Vision：官方多类分割模型（selfie_multiclass_256x256，
    // 0=background，其余=皮肤/头发/五官/服饰/躯干），非背景类别的并集即「人像」——
    // 无人交互的直播场景下这就是"自动识别需要保留的人"。
    implementation("com.google.mediapipe:tasks-vision:1.5.0")
}
