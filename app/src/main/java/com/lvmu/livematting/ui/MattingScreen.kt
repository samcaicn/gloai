package com.lvmu.livematting.ui

import android.graphics.Bitmap
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.lvmu.livematting.CompositeMode
import com.lvmu.livematting.MattingParams
import com.lvmu.livematting.camera.CameraController
import com.lvmu.livematting.gl.MattingGLSurfaceView
import java.io.File
import java.io.FileOutputStream
import java.util.Locale

private val BG_PRESETS = listOf(
    0xFF101010.toInt(),
    0xFF1B5E20.toInt(),
    0xFF0D47A1.toInt(),
    0xFF4A148C.toInt(),
    0xFFF5F5F5.toInt(),
)

@Composable
fun MattingScreen(
    glView: MattingGLSurfaceView,
    controller: CameraController,
    fps: Int,
    backend: String,
    holeRatio: Float,
    buffered: Int,
    refreshMs: Long,
) {
    var params by remember { mutableStateOf(MattingParams()) }
    var front by remember { mutableStateOf(false) }
    val context = LocalContext.current

    // 参数推送到 GL 渲染器
    LaunchedEffect(params) { glView.renderer.params = params }

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        AndroidView(modifier = Modifier.fillMaxSize(), factory = { glView })

        // 顶部：合成模式（背景被去除后露出什么）
        Row(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            CompositeMode.entries.forEach { mode ->
                val selected = params.mode == mode
                Button(
                    onClick = { params = params.copy(mode = mode) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selected) Color(0xFF00897B) else Color(0xCC222222),
                    ),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                    modifier = Modifier.weight(1f),
                ) {
                    Text(mode.label, fontSize = 13.sp, color = Color.White)
                }
            }
        }

        // 状态行：fps / 后端 / 重建窗口 / 空洞占比 / 刷新耗时
        Text(
            text = buildString {
                append("${params.mode.label}  ${fps}fps  $backend")
                append("  窗 $buffered/${params.window}")
                append(String.format(Locale.US, "  空洞 %.0f%%", holeRatio * 100))
                append("  刷新 ${refreshMs}ms")
            },
            modifier = Modifier.align(Alignment.TopStart).padding(start = 12.dp, top = 64.dp),
            color = Color(0xFF4DB6AC),
            fontSize = 12.sp,
            fontFamily = FontFamily.Monospace,
        )

        // 底部控制区
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color(0xB3000000))
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Button(
                    onClick = { front = controller.switchLens() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF37474F)),
                ) { Text(if (front) "前置" else "后置", fontSize = 12.sp) }

                Button(
                    onClick = {
                        glView.renderer.capture { bmp -> saveShot(context, bmp) }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF37474F)),
                ) { Text("截图", fontSize = 12.sp) }

                Text("窗口", color = Color.White, fontSize = 12.sp, modifier = Modifier.padding(start = 4.dp))
                MattingParams.WINDOW_CHOICES.forEach { w ->
                    val sel = params.window == w
                    Button(
                        onClick = {
                            params = params.copy(window = w)
                            controller.setWindow(w)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (sel) Color(0xFF00897B) else Color(0xCC333333),
                        ),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                    ) { Text("$w", fontSize = 11.sp) }
                }
            }

            if (params.mode == CompositeMode.SOLID) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text("背景", color = Color.White, fontSize = 12.sp)
                    BG_PRESETS.forEach { c ->
                        Swatch(color = c, selected = params.bgColor == c, width = 46) {
                            params = params.copy(bgColor = c)
                        }
                    }
                }
            }

            RowSlider("羽化", params.feather, 0.02f..0.40f) { params = params.copy(feather = it) }

            Text(
                "原理：分割保留人像 · 邻近帧真实内容重建背景（videocut 反向操作）",
                color = Color(0xFF90A4AE),
                fontSize = 10.sp,
            )
        }
    }
}

/** 截图落盘：应用私有 Pictures 目录（无需存储权限），Toast 给出路径。 */
private fun saveShot(context: android.content.Context, bmp: Bitmap) {
    try {
        val dir = File(context.getExternalFilesDir("Pictures"), "shots").apply { mkdirs() }
        val name = String.format(
            Locale.US, "shot_%tY%<tm%<td_%<tH%<tM%<tS.png", System.currentTimeMillis(),
        )
        val file = File(dir, name)
        FileOutputStream(file).use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
        Toast.makeText(context, "已保存: ${file.absolutePath}", Toast.LENGTH_LONG).show()
    } catch (t: Throwable) {
        Toast.makeText(context, "截图保存失败: ${t.message}", Toast.LENGTH_LONG).show()
    }
}

@Composable
private fun RowSlider(
    label: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    onChange: (Float) -> Unit,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, color = Color.White, fontSize = 12.sp)
        Slider(
            value = value,
            onValueChange = onChange,
            valueRange = range,
            modifier = Modifier.weight(1f).padding(start = 6.dp),
        )
        Text(String.format(Locale.US, "%.2f", value), color = Color(0xFFB0BEC5), fontSize = 11.sp)
    }
}

@Composable
private fun Swatch(color: Int, selected: Boolean, width: Int, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(height = 22.dp, width = width.dp)
            .background(Color(color), RoundedCornerShape(4.dp))
            .border(
                width = if (selected) 2.dp else 0.dp,
                color = Color.White,
                shape = RoundedCornerShape(4.dp),
            )
            .clickable(onClick = onClick),
    )
}
