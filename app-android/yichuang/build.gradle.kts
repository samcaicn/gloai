plugins {
    id("com.android.library")
}

// 易创相机(com.luxin.yichuang)开播链路的移植模块：
// 源码来自其 APK 脱壳后的反编译结果（jadx），包名保持不变以便内部引用一致。
// 其「AI 抠像」后端由蓝松 TLYunSegment 换成 MediaPipe（见 :app 的 CutoutCameraView）。
android {
    namespace = "com.luxin.yichuang"
    compileSdk = 35

    defaultConfig {
        minSdk = 26
        ndk { abiFilters += listOf("arm64-v8a") }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        viewBinding = true
        buildConfig = false
    }

    lint {
        abortOnError = false
    }
}

// 反编译源码量大：取消 javac 默认 100 条错误上限，便于一次性收集全部编译错误
tasks.withType<JavaCompile> {
        options.compilerArgs.addAll(listOf("-Xmaxerrs", "50000"))
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.viewpager2:viewpager2:1.1.0")
    implementation("androidx.cardview:cardview:1.0.0")
    implementation("com.github.bumptech.glide:glide:4.16.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.google.code.gson:gson:2.11.0")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.9.24")

    // 易创开播链路原样复用：butterknife 绑定 / RxJava / ijk 播放器 / 扫码
    implementation("com.jakewharton:butterknife:10.2.3")
    implementation("io.reactivex.rxjava2:rxjava:2.2.21")
    implementation("io.reactivex.rxjava2:rxandroid:2.1.1")
    // ijkplayer / bugly 已从 APK 反编译进本模块，无需外部依赖（原坐标在公共仓库不存在/版本不全）
    implementation("androidx.coordinatorlayout:coordinatorlayout:1.2.0")
    implementation("androidx.drawerlayout:drawerlayout:1.2.0")
    implementation("androidx.documentfile:documentfile:1.0.1")
    implementation("androidx.multidex:multidex:2.0.1")
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")
    implementation("androidx.viewpager:viewpager:1.0.0")
    implementation("com.google.zxing:core:3.5.3")
    implementation("com.journeyapps:zxing-android-embedded:4.3.0")
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("org.jsoup:jsoup:1.17.2")

    // dex 中缺失、由调用方按原始包名引用的第三方库（公共仓库坐标）
    implementation("com.jcraft:jzlib:1.1.3")
    implementation("log4j:log4j:1.2.17")
    implementation("org.apache.logging.log4j:log4j-api:2.23.1")
    implementation("io.netty:netty-tcnative-classes:2.0.65.Final")
    implementation("javax.inject:javax.inject:1")
}
