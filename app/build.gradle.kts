import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

// Hot-update channel: a fixed signing key lets `adb install -r` overwrite the
// installed build without losing data. CI injects SIGNING_* env vars from repo
// secrets; local builds can drop a gitignored keystore.properties instead.
val envStore = System.getenv("SIGNING_STORE_FILE")
val propsFile = rootProject.file("keystore.properties")

android {
    namespace = "SVS.pdfinspector"
    compileSdk = 35

    defaultConfig {
        applicationId = "SVS.pdfinspector"
        minSdk = 26
        targetSdk = 35
        // CI passes -PciRun=<100 + run_number> so versionCode rises every build;
        // artifact name uses the same value. Keep 1 for unsigned local builds.
        versionCode = (project.findProperty("ciRun") as? String)?.toIntOrNull() ?: 1
        versionName = "1.0"
        ndk {
            abiFilters += listOf("arm64-v8a")
        }
    }

    buildFeatures {
        buildConfig = true
    }

    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }

    signingConfigs {
        if (!envStore.isNullOrBlank() || propsFile.exists()) {
            create("releaseKey") {
                if (!envStore.isNullOrBlank()) {
                    storeFile = file(envStore)
                    storePassword = System.getenv("SIGNING_STORE_PASSWORD")
                    keyAlias = System.getenv("SIGNING_KEY_ALIAS")
                    keyPassword = System.getenv("SIGNING_KEY_PASSWORD")
                } else {
                    val p = Properties()
                    propsFile.inputStream().use { p.load(it) }
                    storeFile = rootProject.file(p.getProperty("storeFile"))
                    storePassword = p.getProperty("storePassword")
                    keyAlias = p.getProperty("keyAlias")
                    keyPassword = p.getProperty("keyPassword")
                }
            }
        }
    }

    buildTypes {
        release {
            signingConfigs.findByName("releaseKey")?.let { signingConfig = it }
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
        getByName("debug") {
            signingConfigs.findByName("releaseKey")?.let { signingConfig = it }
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
    testOptions {
        unitTests.isReturnDefaultValues = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.compose.icons.tabler)
    implementation(libs.pdfbox.android)
    debugImplementation(libs.androidx.ui.tooling)
    testImplementation("junit:junit:4.13.2")
}
