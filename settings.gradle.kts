pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // 易创移植链路用到的第三方库（BasePopup / BRVAH 等）发布在 JitPack
        maven("https://jitpack.io")
    }
}
rootProject.name = "TuptupSpeech"
include(":app")
// 易创相机(com.luxin.yichuang)开播链路移植模块：本分支(yingling)不依赖，已移除
// include(":yichuang")
