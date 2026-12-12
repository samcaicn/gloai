plugins {
    id 'com.android.application'
}

android {
    namespace 'com.zleap.app'
    compileSdk 35

    defaultConfig {
        applicationId 'com.zleap.app'
        minSdk 24
        targetSdk 35
        // CI 用 -PversionCode 注入（versionCode = 100 + run_number）
        versionCode providers.gradleProperty("versionCode").getOrElse("1").toInt()
        versionName providers.gradleProperty("versionName").getOrElse("1.0")
    }

    signingConfigs {
        release {
            // CI 注入：gradle.properties 里的 sign.* 属性；本机直接放 keystore.jks
            val ksProp = providers.gradleProperty("sign.storeFile").orNull
            if (ksProp != null) {
                storeFile = file(ksProp)
                storePassword = providers.gradleProperty("sign.storePassword").get()
                keyAlias = providers.gradleProperty("sign.keyAlias").get()
                keyPassword = providers.gradleProperty("sign.keyPassword").get()
            }
        }
    }

    buildTypes {
        release {
            minifyEnabled false
            shrinkResources false
            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
            if (providers.gradleProperty("sign.storeFile").orNull != null) {
                signingConfig signingConfigs.release
            }
        }
        debug {
            minifyEnabled false
        }
    }

    compileOptions {
        sourceCompatibility JavaVersion.VERSION_17
        targetCompatibility JavaVersion.VERSION_17
    }
}

dependencies {
    implementation 'androidx.appcompat:appcompat:1.7.0'
}