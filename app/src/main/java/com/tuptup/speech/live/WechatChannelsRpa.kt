package com.tuptup.speech.live

import android.content.Context
import android.content.Intent
import android.provider.Settings
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * 视频号 RPA 入口（复刻「AI无人直播」App 的做法）：
 * 不碰 WebView / Cookie，直接用无障碍服务读取微信 App 直播页的评论节点并回复。
 *
 * 微信 App 本身已经是登录态，所以不需要视频号助手网页登录；
 * 用户只需在系统设置里给本 App 开一次无障碍权限。
 */
object WechatChannelsRpa {
    private val _comments = MutableSharedFlow<Pair<String, String>>(extraBufferCapacity = 128)
    val comments = _comments.asSharedFlow()

    private val _status = MutableStateFlow("未开启无障碍")
    val status = _status.asStateFlow()

    @Volatile
    var service: WechatChannelsRpaService? = null
        private set

    fun isEnabled(ctx: Context): Boolean = try {
        val enabled = Settings.Secure.getInt(
            ctx.contentResolver, Settings.Secure.ACCESSIBILITY_ENABLED, 0
        ) == 1
        val list = Settings.Secure.getString(
            ctx.contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        ) ?: ""
        enabled && list.contains(
            "${ctx.packageName}/${WechatChannelsRpaService::class.java.name}", ignoreCase = true
        )
    } catch (_: Exception) {
        false
    }

    fun openSettings(ctx: Context) {
        runCatching {
            ctx.startActivity(
                Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        }
    }

    fun openWechat(ctx: Context): Boolean {
        val intent = ctx.packageManager.getLaunchIntentForPackage("com.tencent.mm")
            ?: return false
        runCatching { ctx.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
        return true
    }

    fun onServiceConnected() {
        _status.value = "已授权 · 等待微信直播"
    }

    fun onServiceDisconnected() {
        service = null
        _status.value = "未开启无障碍"
    }

    fun bindService(s: WechatChannelsRpaService) {
        service = s
        onServiceConnected()
    }

    @Volatile private var lastStateText: String? = null
    @Volatile private var lastStateAt = 0L

    fun onState(text: String) {
        val now = System.currentTimeMillis()
        synchronized(this) {
            // 同文本 3 秒内不重复推送，避免刷屏
            if (text == lastStateText && now - lastStateAt < 3_000L) return
            lastStateText = text; lastStateAt = now
        }
        android.util.Log.i("VhRpa", "state: $text")
        _status.value = text
    }

    fun onComment(user: String, text: String) {
        android.util.Log.i("VhRpa", "comment: $user: $text")
        _comments.tryEmit(user to text)
    }

    fun selfTest() {
        onComment("自检", "这是一条自检评论，正在验证回流与播讲")
    }

    fun sendReply(text: String): Boolean = service?.reply(text) ?: false

    /** 尽力而为的自动开播；失败时用户仍可手动在微信里开播，服务会自动接管采集 */
    fun startLive(title: String? = null): Boolean = service?.startLive(title) ?: false

    fun stopLive(): Boolean = service?.stopLive() ?: false
}
