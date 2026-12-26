package com.lvmuzhibo.app

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import com.lvmuzhibo.app.ui.MainScreen
import com.lvmuzhibo.app.ui.MainViewModel
import com.lvmuzhibo.app.ui.theme.LvmuTheme
import com.lvmuzhibo.app.tts.TtsFloatWindow
import com.lvmuzhibo.app.device.DeviceAuth
import com.lvmuzhibo.app.license.LicenseGate
import com.lvmuzhibo.app.live.LanSongInit
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    private val vm: MainViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Android 13+ 通知权限：不给的话后台播讲服务虽然能跑，但通知不显示，
        // 用户看不到「正在播讲」入口也无法感知服务被系统清理。
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) !=
            PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 9001)
        }
        // 悬浮球改为启动即常驻：App 一进来就显示，不再等点「开始直播」。
        // show() 内部检查悬浮窗权限，未授权静默跳过；授权后由 MainScreen 的 ON_RESUME 复检补显示。
        TtsFloatWindow.show(this)
        // 硬件唯一ID自动注册：启动即静默确保设备账号与会员 token（免输入，幂等；
        // 失败不打扰用户，TTS 调用时 DeviceAuth 会自动重试）
        lifecycleScope.launch {
            DeviceAuth.ensureToken(this@MainActivity)
            // 刷新防回拨基准（离线授权 L2）
            withContext(Dispatchers.IO) { LicenseGate.noteNow(this@MainActivity) }
        }
        // 蓝松 LanSong SDK 接入（开播抠像/图层渲染）：协议标志默认 true + 反射 initSDK，
        // 内部自带降级，失败不影响 App 启动。详见 live/LanSongInit.kt。
        LanSongInit.init(this)
        setContent { LvmuTheme { MainScreen(vm) } }
    }

    override fun onResume() {
        super.onResume()
        // 从悬浮窗设置页授权返回后立即显示（未授权仍静默跳过）
        TtsFloatWindow.show(this)
    }
}
