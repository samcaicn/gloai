package com.tuptup.speech.live

import android.content.Context
import android.preference.PreferenceManager
import android.util.Log

/**
 * 蓝松 LanSong SDK 接入点。
 *
 * 背景：易创开播链路以 pre-dex jar（yichuang/libs/yichuang-dex.jar）形式提供，
 * app 编译期拿不到 .class，只能运行时反射调用，因此这里统一收口：
 *   1. 隐私协议标志 key_is_agree_protocol 默认置 true（本 App 无独立合规弹窗流程）；
 *   2. 反射 LanSoEditor.initSDK()，从 assets 读取 luxin_LanSongSDK_androidv2.key 完成 native 校验；
 *   3. 顺手读取三个功能模块授权位并打日志，便于验收。
 *
 * 容错：类不存在 / 方法签名变化 / so 缺失时静默降级，不影响 App 主流程。
 */
object LanSongInit {

    private const val TAG = "LanSongInit"
    private const val KEY_ASSET = "luxin_LanSongSDK_androidv2.key"
    private const val SP_KEY_AGREE_PROTOCOL = "key_is_agree_protocol"

    /** 在 Activity onCreate 最早期调用；内部全部捕获异常，永不抛到调用方。 */
    fun init(context: Context) {
        // 协议开关默认 true：本 App 没有单独的隐私协议弹窗链路，
        // 与原版 MyApp.u() 中 f.w_.a.b.b.l() 的判断口径保持一致。
        try {
            PreferenceManager.getDefaultSharedPreferences(context)
                .edit()
                .putBoolean(SP_KEY_AGREE_PROTOCOL, true)
                .apply()
        } catch (t: Throwable) {
            Log.w(TAG, "write agree-protocol flag failed", t)
        }

        // 易创链路的静态上下文兜底需在最早期完成：这些字段由原版 MyApp.onCreate
        // 赋值，本 App 未注册 MyApp，dex 内 SharedPfUtils/AppTools 等会在其上空指针。
        initYcStaticContexts(context)

        try {
            val cls = Class.forName("com.lansosdk.box.LanSoEditor")
            cls.getMethod("initSDK", Context::class.java, String::class.java)
                .invoke(null, context.applicationContext, KEY_ASSET)
            Log.i(TAG, "LanSoEditor.initSDK invoked with $KEY_ASSET")
        } catch (t: Throwable) {
            Log.w(TAG, "LanSoEditor.initSDK invoke failed", t)
            return
        }

        // 授权自检：GM=绿幕抠图, AM=AI 抠图, Layer=图层渲染
        authLog(cls = null)

    }

    private fun initYcStaticContexts(context: Context) {
        val app = context.applicationContext

        // 1) com.six.common.app.CommonApp.c（静态字段）
        try {
            val cls = Class.forName("com.six.common.app.CommonApp")
            val f = cls.getDeclaredField("c")
            f.isAccessible = true
            if (f.get(null) == null) {
                f.set(null, app)
                Log.i(TAG, "CommonApp.c initialized")
            }
        } catch (t: Throwable) {
            Log.w(TAG, "CommonApp.c init failed", t)
        }

        // 2) f.w_.a.m.c.D(Context)（AppTools，静态字段 a）
        try {
            Class.forName("f.w_.a.m.c").getMethod("D", Context::class.java).invoke(null, app)
            Log.i(TAG, "AppTools.D initialized")
        } catch (t: Throwable) {
            Log.w(TAG, "AppTools.D init failed", t)
        }

        // 3) f.w_.a.m.b.c(Context)（Toast 工具，静态字段 c）
        try {
            Class.forName("f.w_.a.m.b").getMethod("c", Context::class.java).invoke(null, app)
            Log.i(TAG, "toast util init ok")
        } catch (t: Throwable) {
            Log.w(TAG, "toast util init failed", t)
        }
    }

    private fun authLog(cls: Class<*>?) {
        try {
            val c = cls ?: Class.forName("com.lansosdk.box.LanSoEditor")
            val gm = c.getMethod("isGreenMattingAuth").invoke(null) as? Boolean
            val am = c.getMethod("isAiMattingAuth").invoke(null) as? Boolean
            val layer = c.getMethod("isLayerRenderAuth").invoke(null) as? Boolean
            Log.i(TAG, "auth check => GreenMatting=$gm AiMatting=$am LayerRender=$layer")
        } catch (t: Throwable) {
            Log.w(TAG, "auth check failed", t)
        }
    }
}
