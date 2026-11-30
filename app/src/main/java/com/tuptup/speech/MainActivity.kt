package com.tuptup.speech

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import com.tuptup.speech.ui.MainScreen
import com.tuptup.speech.ui.MainViewModel
import com.tuptup.speech.ui.theme.TuptupTheme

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
        setContent { TuptupTheme { MainScreen(vm) } }
    }
}
