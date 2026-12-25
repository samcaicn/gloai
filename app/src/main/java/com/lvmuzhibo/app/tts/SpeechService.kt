package com.lvmuzhibo.app.tts

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.net.wifi.WifiManager
import android.os.Build
import android.os.IBinder
import android.os.PowerManager
import android.util.Log
import com.lvmuzhibo.app.MainActivity

/**
 * 后台播讲前台服务。
 *
 * 为什么必须要有：
 *  - MediaPlayer 用 USAGE_MEDIA，锁屏后系统会在几秒内回收；前台服务让进程保活，音频继续；
 *  - PARTIAL_WAKE_LOCK 防止 CPU 休眠打断豆包 3.0 的网络合成（实测锁屏后合成会卡在 read）；
 *  - WIFI_MODE_FULL_HIGH_PERF 锁防止 WiFi 休眠断流；
 *  - 音频焦点 AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK，来电话/别的 App 出声时能自动让路再恢复。
 *
 * 服务本身不合成语音，只负责「保活 + 唤醒锁 + 音频焦点」；真正的播讲由 TtsEngine 单例执行，
 * 队列在 MainViewModel 的应用级作用域里跑，Activity 退出后仍继续。
 */
class SpeechService : Service() {

    companion object {
        private const val TAG = "SpeechService"
        private const val CHANNEL_ID = "lvmuzhibo_speech_bg"
        private const val NOTIFY_ID = 20261130
        const val ACTION_START = "lvmuzhibo.app.START"
        const val ACTION_STOP = "lvmuzhibo.app.STOP"

        fun start(ctx: Context) {
            val i = Intent(ctx, SpeechService::class.java).setAction(ACTION_START)
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) ctx.startForegroundService(i)
                else ctx.startService(i)
            } catch (e: Exception) {
                // Android 12+ 后台启动限制：退到后台后由 Activity 前台时再拉起，这里只记日志
                Log.w(TAG, "start failed: ${e.message}")
            }
        }

        fun stop(ctx: Context) {
            try { ctx.stopService(Intent(ctx, SpeechService::class.java).setAction(ACTION_STOP)) }
            catch (_: Exception) {}
        }
    }

    private var wakeLock: PowerManager.WakeLock? = null
    private var wifiLock: WifiManager.WifiLock? = null
    private var focusRequest: AudioFocusRequest? = null
    private val am by lazy { getSystemService(Context.AUDIO_SERVICE) as? AudioManager }

    override fun onCreate() {
        super.onCreate()
        createChannel()
        startForeground(NOTIFY_ID, buildNotification())
        acquireWakeLocks()
        requestAudioFocus()
        // 提前建好应用级 TTS 单例，避免切后台后才初始化
        TtsEngine.get(this)
        // 直播播讲期间显示悬浮控制窗（未授权悬浮窗权限时静默跳过）
        TtsFloatWindow.show(this)
        Log.d(TAG, "onCreate: foreground + wakelock + audio focus acquired")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == ACTION_STOP) {
            releaseAll()
            stopForeground(STOP_FOREGROUND_REMOVE)
            stopSelf()
            return START_NOT_STICKY
        }
        startForeground(NOTIFY_ID, buildNotification())
        // 被系统杀死后自动重建；保活播讲不能因为一次内存回收就断
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        releaseAll()
        super.onDestroy()
        Log.d(TAG, "onDestroy: locks released")
    }

    private fun createChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val nm = getSystemService(NotificationManager::class.java)
            val ch = NotificationChannel(CHANNEL_ID, "直播播讲（后台）", NotificationManager.IMPORTANCE_LOW)
                .apply {
                    description = "锁屏/切后台后继续播讲评论"
                    setSound(null, null)
                    enableVibration(false)
                }
            nm.createNotificationChannel(ch)
        }
    }

    private fun buildNotification(): Notification {
        val pi = PendingIntent.getActivity(
            this, 0, Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(this, CHANNEL_ID)
        } else {
            @Suppress("DEPRECATION") Notification.Builder(this)
        }
        return builder
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setContentTitle("直播播讲运行中")
            .setContentText("锁屏/切后台仍会继续播讲评论")
            .setContentIntent(pi)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .build()
    }

    private fun acquireWakeLocks() {
        try {
            val pm = getSystemService(Context.POWER_SERVICE) as? PowerManager
            wakeLock = pm?.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "lvmuzhibo:speech")?.apply {
                setReferenceCounted(false)
                acquire() // 服务 Lifetime 持有，onDestroy 释放
            }
            val wm = applicationContext.getSystemService(Context.WIFI_SERVICE) as? WifiManager
            wifiLock = wm?.createWifiLock(WifiManager.WIFI_MODE_FULL_HIGH_PERF, "lvmuzhibo:speech")?.apply {
                setReferenceCounted(false)
                acquire()
            }
            Log.d(TAG, "wakeLock=${wakeLock?.isHeld} wifiLock=${wifiLock?.isHeld}")
        } catch (e: Exception) {
            Log.w(TAG, "acquireWakeLocks failed: ${e.message}")
        }
    }

    private fun requestAudioFocus() {
        try {
            val attrs = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .build()
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val req = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
                    .setAudioAttributes(attrs)
                    .setAcceptsDelayedFocusGain(true)
                    .setOnAudioFocusChangeListener { }
                    .build()
                focusRequest = req
                am?.requestAudioFocus(req)
            } else {
                @Suppress("DEPRECATION")
                am?.requestAudioFocus(null, AudioManager.STREAM_MUSIC,
                    AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
            }
        } catch (e: Exception) {
            Log.w(TAG, "requestAudioFocus failed: ${e.message}")
        }
    }

    private fun releaseAll() {
        // 悬浮球改为 App 级常驻（启动即显示），停止播讲不再隐藏它。
        // 隐藏只发生在 App 进程结束时由系统回收窗口；TtsFloatWindow.show() 幂等。
        try { wakeLock?.let { if (it.isHeld) it.release() } } catch (_: Exception) {}
        wakeLock = null
        try { wifiLock?.let { if (it.isHeld) it.release() } } catch (_: Exception) {}
        wifiLock = null
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) focusRequest?.let { am?.abandonAudioFocusRequest(it) }
            else @Suppress("DEPRECATION") am?.abandonAudioFocus(null)
        } catch (_: Exception) {}
        focusRequest = null
    }
}
