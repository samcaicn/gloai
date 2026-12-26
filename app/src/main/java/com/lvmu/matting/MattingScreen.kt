package com.lvmu.matting

import android.Manifest
import android.content.pm.PackageManager
import android.widget.ImageView
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat

/**
 * 绿幕AI · AI抠图 Demo 主界面（极简版）：全屏预览 + 顶部「实景/绿幕/蓝幕/AI」模式条。
 * 预览走 AndroidView(ImageView) 每帧直出，无其他界面元素。
 */
@Composable
fun MattingScreen() {
    val ctx = LocalContext.current
    val owner = LocalLifecycleOwner.current

    var granted by remember {
        mutableStateOf(ContextCompat.checkSelfPermission(ctx, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED)
    }
    var mode by remember { mutableStateOf(BgMode.GREEN) }

    val preview = remember {
        ImageView(ctx).apply { scaleType = ImageView.ScaleType.CENTER_CROP }
    }

    val controller = remember { MattingController(ctx) }
    DisposableEffect(Unit) {
        controller.onPreview = { bmp -> preview.setImageBitmap(bmp) }
        controller.onError = { android.util.Log.w("MattingDemo", it) }
        onDispose { controller.stop() }
    }
    LaunchedEffect(mode) { controller.mode = mode }
    DisposableEffect(granted, owner) {
        if (granted) controller.start(owner)
        onDispose { controller.stop() }
    }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { ok ->
        granted = ok
    }
    LaunchedEffect(Unit) {
        if (!granted) launcher.launch(Manifest.permission.CAMERA)
    }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF000000))) {

        // 全屏预览（裁剪铺满）
        AndroidView(
            factory = { preview },
            modifier = Modifier.fillMaxSize(),
        )

        // 顶部模式条：实景 / 绿幕 / 蓝幕 / AI
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp)
                .height(34.dp)
                .clip(RoundedCornerShape(17.dp))
                .background(Color(0x55000000)),
        ) {
            ModeTab("实景", BgMode.ORIGINAL, mode, Modifier.weight(1f)) { mode = it }
            ModeTab("绿幕", BgMode.GREEN, mode, Modifier.weight(1f)) { mode = it }
            ModeTab("蓝幕", BgMode.BLUE, mode, Modifier.weight(1f)) { mode = it }
            ModeTab("AI", BgMode.BLACK, mode, Modifier.weight(1f)) { mode = it }
        }
    }
}

@Composable
private fun ModeTab(label: String, value: BgMode, current: BgMode, modifier: Modifier = Modifier, onClick: (BgMode) -> Unit) {
    val selected = value == current
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(vertical = 3.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) Color(0xFF00B140) else Color.Transparent)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ) { onClick(value) },
        contentAlignment = Alignment.Center,
    ) {
        Text(
            label,
            color = if (selected) Color.White else Color(0xFFDDDDDD),
            fontSize = 14.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
        )
    }
}
