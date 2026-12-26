package com.lvmu.matting

import android.Manifest
import android.content.pm.PackageManager
import android.widget.ImageView
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat

/**
 * 绿幕AI · AI抠图 Demo 主界面。
 * 视觉语言仿易创导播台（activity_lm_zb）：黑底全屏预览 + 顶部「实景/绿幕/蓝幕/AI」模式条 +
 * 竖排工具 + 底部中央大圆钮。
 *
 * 预览走 AndroidView(ImageView) 直出：每帧 setImageBitmap，绕过 Compose 逐帧重组；
 * 旋转/镜像由 ImageView 的 rotation + scaleX 承担，帧管线零位图变换。
 */
@Composable
fun MattingScreen() {
    val ctx = LocalContext.current
    val owner = LocalLifecycleOwner.current

    var granted by remember {
        mutableStateOf(ContextCompat.checkSelfPermission(ctx, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED)
    }
    var fps by remember { mutableStateOf(0f) }
    var mode by remember { mutableStateOf(BgMode.GREEN) }
    var invert by remember { mutableStateOf(false) }
    var running by remember { mutableStateOf(true) }
    var status by remember { mutableStateOf("若画面类别相反请打开「反转」") }
    var backend by remember { mutableStateOf("初始化…") }
    var rotation by remember { mutableStateOf(0) }

    // 预览 ImageView：唯一随帧刷新的视图对象，避免逐帧重组
    val preview = remember {
        ImageView(ctx).apply {
            scaleType = ImageView.ScaleType.CENTER_CROP
            scaleX = -1f                       // 前置摄像头水平镜像
        }
    }

    val controller = remember { MattingController(ctx) }
    DisposableEffect(Unit) {
        controller.onPreview = { bmp -> preview.setImageBitmap(bmp) }
        controller.onFps = { f, b -> fps = f; backend = b }
        controller.onError = { status = it }
        controller.onRotationChanged = { rotation = it }
        onDispose { controller.stop() }
    }
    LaunchedEffect(mode) { controller.mode = mode }
    LaunchedEffect(invert) { controller.invert = invert }
    LaunchedEffect(running) { controller.running = running }
    DisposableEffect(granted, owner) {
        if (granted) {
            controller.start(owner)
            backend = controller.backendLabel()
        }
        onDispose { controller.stop() }
    }
    LaunchedEffect(rotation) { preview.rotation = rotation.toFloat() }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { ok ->
        granted = ok
    }
    LaunchedEffect(Unit) {
        if (!granted) launcher.launch(Manifest.permission.CAMERA)
    }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF000000))) {

        // 全屏预览（裁剪铺满，与易创一致）
        AndroidView(
            factory = { preview },
            modifier = Modifier.fillMaxSize(),
        )

        // 顶部：fps chip + 模式条（实景/绿幕/蓝幕/AI）
        Column(modifier = Modifier.fillMaxWidth().padding(top = 14.dp)) {
            Text(
                text = if (fps > 0f) "%.1f fps · %s".format(fps, backend) else backend,
                color = Color(0xFF00E676),
                fontSize = 11.sp,
                modifier = Modifier
                    .padding(start = 14.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(Color(0x88000000))
                    .padding(horizontal = 8.dp, vertical = 3.dp),
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 82.dp, vertical = 8.dp)
                    .height(28.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0x33000000)),
            ) {
                ModeTab("实景", BgMode.ORIGINAL, mode, Modifier.weight(1f)) { mode = it }
                ModeTab("绿幕", BgMode.GREEN, mode, Modifier.weight(1f)) { mode = it }
                ModeTab("蓝幕", BgMode.BLUE, mode, Modifier.weight(1f)) { mode = it }
                ModeTab("AI", BgMode.BLACK, mode, Modifier.weight(1f)) { mode = it }
            }
        }

        // 右侧竖排工具（贴右缘）：类别反转
        Column(
            modifier = Modifier.align(Alignment.TopEnd).padding(end = 10.dp, top = 160.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            ToolItem(label = "反转", selected = invert, onClick = { invert = !invert }) {
                Canvas(modifier = Modifier.size(22.dp)) { SwapIcon(color = Color.White) }
            }
        }

        // 底部控制区（渐变黑底）：左「暂停」 中「导出PNG」大圆钮 右状态文本
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(140.dp)
                .background(Brush.verticalGradient(listOf(Color(0x00000000), Color(0xCC000000)))),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            ToolItem(
                label = if (running) "暂停" else "继续",
                selected = false,
                onClick = { running = !running },
            ) {
                Canvas(modifier = Modifier.size(22.dp)) {
                    if (running) PauseIcon(color = Color.White) else PlayIcon(color = Color(0xFF00E676))
                }
            }

            // 中央大圆钮：导出透明 PNG（点击任意处均可）
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .border(3.dp, Color(0xFF00B140), CircleShape)
                        .clip(CircleShape)
                        .background(Color(0x66000000))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                        ) {
                            val p = controller.savePng()
                            status = if (p != null) "已导出透明PNG: $p" else "导出失败"
                        }
                        .padding(4.dp)
                        .border(1.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Canvas(modifier = Modifier.size(34.dp)) { ExportIcon(color = Color.White) }
                }
                Text("导出 PNG", color = Color.White, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = status,
                    color = Color(0xFFBBBBBB),
                    fontSize = 10.sp,
                    maxLines = 2,
                    modifier = Modifier.padding(horizontal = 20.dp),
                )
            }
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
            .clip(RoundedCornerShape(11.dp))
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
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
        )
    }
}

@Composable
private fun ToolItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(4.dp),
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(if (selected) Color(0xFF00B140) else Color(0x66000000))
                .border(1.dp, if (selected) Color.White else Color(0x88FFFFFF), CircleShape)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onClick,
                ),
            contentAlignment = Alignment.Center,
        ) {
            icon()
        }
        Text(label, color = Color.White, fontSize = 11.sp, modifier = Modifier.padding(top = 4.dp))
    }
}

// ---------- 简易矢量图标（Canvas 绘制，避免额外图标库依赖） ----------

private fun androidx.compose.ui.graphics.drawscope.DrawScope.SwapIcon(color: Color) {
    val w = size.width
    val h = size.height
    drawLine(color, Offset(w * 0.2f, h * 0.35f), Offset(w * 0.8f, h * 0.35f), strokeWidth = 2.5f)
    drawLine(color, Offset(w * 0.2f, h * 0.65f), Offset(w * 0.8f, h * 0.65f), strokeWidth = 2.5f)
    drawLine(color, Offset(w * 0.32f, h * 0.22f), Offset(w * 0.2f, h * 0.35f), strokeWidth = 2.5f)
    drawLine(color, Offset(w * 0.32f, h * 0.48f), Offset(w * 0.2f, h * 0.35f), strokeWidth = 2.5f)
    drawLine(color, Offset(w * 0.68f, h * 0.52f), Offset(w * 0.8f, h * 0.65f), strokeWidth = 2.5f)
    drawLine(color, Offset(w * 0.68f, h * 0.78f), Offset(w * 0.8f, h * 0.65f), strokeWidth = 2.5f)
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.PauseIcon(color: Color) {
    val w = size.width
    val h = size.height
    val bw = w * 0.16f
    val gap = w * 0.12f
    val left = (w - 2 * bw - gap) / 2f
    drawRect(color, Offset(left, h * 0.22f), Size(bw, h * 0.56f))
    drawRect(color, Offset(left + bw + gap, h * 0.22f), Size(bw, h * 0.56f))
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.PlayIcon(color: Color) {
    val w = size.width
    val h = size.height
    val path = Path().apply {
        moveTo(w * 0.32f, h * 0.22f)
        lineTo(w * 0.78f, h * 0.5f)
        lineTo(w * 0.32f, h * 0.78f)
        close()
    }
    drawPath(path, color)
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.ExportIcon(color: Color) {
    val w = size.width
    val h = size.height
    drawLine(color, Offset(w * 0.5f, h * 0.08f), Offset(w * 0.5f, h * 0.58f), strokeWidth = 3f)
    drawLine(color, Offset(w * 0.30f, h * 0.40f), Offset(w * 0.5f, h * 0.58f), strokeWidth = 3f)
    drawLine(color, Offset(w * 0.70f, h * 0.40f), Offset(w * 0.5f, h * 0.58f), strokeWidth = 3f)
    drawLine(color, Offset(w * 0.15f, h * 0.78f), Offset(w * 0.85f, h * 0.78f), strokeWidth = 3f)
}
