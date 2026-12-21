plugins {
    id("com.android.library")
}

// 易创相机(com.luxin.yichuang)开播链路的移植模块。
//
// 2026-12-19 决策：反编译源码路线作废。实测 LmZbActivity/MyApp 的依赖闭包覆盖
// 13447/16848 个类（79.8%），并引用 5425 个未反编译出来的包（com.bytedance.* 等），
// 整包重编不可行。本模块改为「资源 + 原生库 + dex 插入点」：
//   1. 不再编译任何反编译 .java（与 CI 的 compileReleaseJavaWithJavac 彻底脱钩）；
//   2. res/assets/jniLibs 原样保留，供 dex 里的类在运行时使用；
//   3. 把原易创 APK 的 dex 放在 libs/yichuang-dex.jar 即自动作为 pre-dex 依赖接入；
//   4. 未放入 dex 时 app 侧反射启动会命中降级分支，不会崩。
// 生成 jar：python scripts/make_yichuang_dex.py <原易创APK路径>
android {
    namespace = "com.luxin.yichuang"
    compileSdk = 35

    // 关键：彻底关闭反编译源码编译。dex 到位后类由 pre-dex jar 提供。
    sourceSets {
        getByName("main") {
            java.setSrcDirs(emptyList<String>())
        }
    }

    defaultConfig {
        minSdk = 26
        ndk { abiFilters += listOf("arm64-v8a") }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        // 自定义 View 的类已不在源码里；开着 viewBinding 会生成引用这些类的绑定类，
        // 导致 compileReleaseJavaWithJavac 又红。app 侧未使用 yichuang binding。
        viewBinding = false
        buildConfig = false
    }

    lint {
        abortOnError = false
    }
}

// 反编译源码已不参与编译，无需放宽 javac 错误上限。

// 原易创 dex 打成的 jar（pre-dex），由 scripts/make_yichuang_dex.py 生成。
// 超过 GitHub 单文件上限时会自动分片（yichuang-dex-1.jar / -2.jar ...），故按通配全量接入。
// 注意：FileCollection 没有 isNotEmpty()，这里用显式文件列表判断是否为空。
val ycDexJars = file("libs").listFiles { f -> f.isFile && f.name.endsWith(".jar") }
    ?.sortedBy { it.name }
    ?.toList()
    ?: emptyList()

dependencies {
    if (ycDexJars.isNotEmpty()) {
        implementation(files(*ycDexJars.toTypedArray()))
    }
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
    // RxJava 不再由 app 侧提供：脱壳 dex 里已有易创自己混淆过的 RxJava 世界(k.a.g 等)，
    // 再引入真实名 io.reactivex.* 会形成两个世界，ART 校验报
    // "Verifier rejected class k.a.g ... expected Reference: k.a.g"。
    // 本 App 自身代码不使用 RxJava（网络用 OkHttp），故直接省略。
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
}
