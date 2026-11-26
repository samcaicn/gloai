package com.tuptup.speech.ui

import android.content.Context
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuptup.speech.data.Settings
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.PI

// 截图同款配色（V播客 v1.3.0）
private val VGreen = Color(0xFF07C160)
private val VLime = Color(0xFFC7FF3D)
private val VCard = Color(0xFF12121C)
private val VCard2 = Color(0xFF1B1D29)
private val VLine = Color(0xFF252836)
private val VTx = Color(0xFFE9ECF2)
private val VSub = Color(0xFF8C8A9A)

private data class Platform(val name: String, val mark: String, val color: Color, val angle: Float)
private val platforms = listOf(
    Platform("抖音", "♪", Color(0xFF161823), -90f),
    Platform("快手", "K", Color(0xFFFF6600), -18f),
    Platform("小红书", "红", Color(0xFFFF2442), 54f),
    Platform("视频号", "视", Color(0xFF07C160), 126f),
    Platform("淘宝", "淘", Color(0xFFFF5000), 198f),
)

class ConnectState(ctx: Context) {
    private val sp = ctx.getSharedPreferences("connect", Context.MODE_PRIVATE)
    var connected: Set<String>
        get() = sp.getStringSet("connected", emptySet()) ?: emptySet()
        set(v) = sp.edit().putStringSet("connected", v).apply()
}

@Composable
fun HomePage(mod: Modifier, onTab: (Int) -> Unit) {
    val ctx = LocalContext.current
    val cs = remember { ConnectState(ctx) }
    var connected by remember { mutableStateOf(cs.connected) }
    var showPicker by remember { mutableStateOf(false) }
    var toast by remember { mutableStateOf<String?>(null) }
    val scroll = rememberScrollState()

    fun toggle(name: String) {
        connected = if (name in connected) connected - name else connected + name
        cs.connected = connected
        toast = if (name in connected) "$name 已接入中控台" else "$name 已断开"
    }

    if (toast != null) {
        LaunchedEffect(toast) { kotlinx.coroutines.delay(1600); toast = null }
    }

    Column(mod.fillMaxSize().verticalScroll(scroll).background(Color(0xFF08080F))) {
        Spacer(Modifier.height(14.dp))
        // 01 接入直播账号
        Row(Modifier.padding(horizontal = 18.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("01", color = VGreen, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(10.dp))
            Text("接入直播账号", color = VTx, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        }
        Text("选定平台并登录账号，登录态保存在本机，即刻注入中控台。",
            color = VSub, fontSize = 12.sp, modifier = Modifier.padding(horizontal = 18.dp, vertical = 6.dp))
        // 信号条纹
        Row(Modifier.padding(horizontal = 18.dp, vertical = 6.dp), verticalAlignment = Alignment.Bottom) {
            val bars = listOf(6, 11, 17, 23, 29, 19, 13, 8)
            bars.forEach { h ->
                Box(Modifier.width(3.dp).height(h.dp).clip(RoundedCornerShape(2.dp))
                    .background(if (h > 20) VGreen else Color(0xFF1E5C3D)))
                Spacer(Modifier.width(3.dp))
            }
        }
        Spacer(Modifier.height(6.dp))
        Divider(color = VLine, thickness = 1.dp, modifier = Modifier.padding(horizontal = 18.dp))

        // 雷达卡片
        Box(
            Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                .fillMaxWidth().height(300.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(VCard)
                .border(1.dp, VLine, RoundedCornerShape(18.dp))
        ) {
            val sweep by rememberInfiniteTransition().animateFloat(
                initialValue = 0f, targetValue = 360f,
                infiniteRepeatable(tween(6000, easing = LinearEasing))
            )
            Canvas(Modifier.matchParentSize()) {
                val cx = size.width / 2
                val cy = size.height / 2 - 6.dp.toPx()
                val r = minOf(cx, cy) - 20.dp.toPx()
                // 外圈刻度
                for (i in 0 until 72) {
                    val a = (i * 5f) * PI.toFloat() / 180f
                    val inner = if (i % 6 == 0) r - 10.dp.toPx() else r - 5.dp.toPx()
                    drawLine(
                        color = if (i % 6 == 0) Color(0xFF3A4A44) else Color(0xFF242B2A),
                        start = Offset(cx + cos(a) * inner, cy + sin(a) * inner),
                        end = Offset(cx + cos(a) * r, cy + sin(a) * r),
                        strokeWidth = if (i % 6 == 0) 1.5.dp.toPx() else 1.dp.toPx()
                    )
                }
                // 同心圆
                listOf(1f, 0.72f, 0.45f).forEach { f ->
                    drawCircle(Color(0xFF243229), radius = r * f, center = Offset(cx, cy),
                        style = Stroke(width = 1.dp.toPx()))
                }
                // 扫描扇形
                val a0 = (sweep - 28f) * PI.toFloat() / 180f
                drawArc(
                    color = Color(0x5507C160),
                    startAngle = sweep - 28f, sweepAngle = 28f, useCenter = true,
                    topLeft = Offset(cx - r * 0.72f, cy - r * 0.72f),
                    size = androidx.compose.ui.geometry.Size(r * 1.44f, r * 1.44f)
                )
                // 中心圆底
                drawCircle(Color(0xFF0D2419), radius = r * 0.42f, center = Offset(cx, cy))
                drawCircle(VGreen.copy(alpha = 0.35f), radius = r * 0.42f, center = Offset(cx, cy),
                    style = Stroke(width = 1.dp.toPx()))
            }
            // 平台图标
            platforms.forEachIndexed { i, p ->
                val rad = p.angle * PI.toFloat() / 180f
                val rr = 108.dp.value
                val x = (rr * cos(rad)).dp
                val y = (rr * sin(rad)).dp - 6.dp
                Box(
                    Modifier.align(Alignment.Center).offset(x = x, y = y)
                        .size(40.dp).clip(RoundedCornerShape(12.dp))
                        .background(if (p.name in connected) VGreen else p.color)
                        .border(1.dp, if (p.name in connected) VLime else Color(0xFF3A3D4A), RoundedCornerShape(12.dp))
                        .clickable { toggle(p.name) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(p.mark, color = if (p.color == Color(0xFF161823)) Color.White else Color.White,
                        fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
            // 中心按钮
            Box(
                Modifier.align(Alignment.Center).offset(y = (-6).dp)
                    .size(124.dp).clip(CircleShape).background(VGreen)
                    .clickable { showPicker = true },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("CONNECT", color = Color(0xFF04231A), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Text("选择平台", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Text("${platforms.size} CH", color = Color(0xFFDFFFEF), fontSize = 12.sp)
                }
            }
            Text("ORBIT-R120_06_NODES", color = Color(0xFF4A4E5C), fontSize = 9.sp,
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 8.dp))
        }

        // SIGNAL LOCK
        Row(Modifier.padding(horizontal = 20.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(5.dp).clip(CircleShape).background(VGreen))
                Spacer(Modifier.width(6.dp))
                Text("SIGNAL LOCK", color = VGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Text("${connected.size.toString().padStart(2, '0')} / ${platforms.size} ON",
                color = VSub, fontSize = 11.sp)
        }
        Spacer(Modifier.height(10.dp))

        // 三个统计
        Row(Modifier.padding(horizontal = 16.dp).fillMaxWidth()
            .clip(RoundedCornerShape(14.dp)).background(VCard)
            .border(1.dp, VLine, RoundedCornerShape(14.dp)).padding(vertical = 16.dp)) {
            val stats = listOf(
                Triple(connected.size.toString().padStart(2, '0'), "CH", "已接入平台"),
                Triple(connected.size.toString().padStart(2, '0'), "ID", "已存账号"),
                Triple(platforms.size.toString(), "LINE", "可选通道")
            )
            stats.forEachIndexed { i, st ->
                val (num, unit, label) = st
                Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(num, color = if (i < 2) VGreen else VLime, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(3.dp))
                        Text(unit, color = VSub, fontSize = 10.sp, modifier = Modifier.padding(bottom = 4.dp))
                    }
                    Text(label, color = VSub, fontSize = 11.sp)
                }
                if (i < 2) Box(Modifier.width(1.dp).height(38.dp).background(VLine))
            }
        }
        Spacer(Modifier.height(18.dp))

        // 开播工具
        Row(Modifier.padding(horizontal = 18.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.width(3.dp).height(16.dp).background(VGreen))
            Spacer(Modifier.width(8.dp))
            Text("开播工具", color = VTx, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.weight(1f))
            Text("08 MODULES", color = VSub, fontSize = 11.sp)
        }
        Spacer(Modifier.height(12.dp))

        val tools = listOf(
            "场景库" to Icons.Default.Folder, "算力明细" to Icons.Default.Memory,
            "音色复刻" to Icons.Default.Mic, "音乐库" to Icons.Default.MusicNote,
            "场控管理" to Icons.Default.SwapHoriz, "贴纸库" to Icons.Default.Image,
            "卡密充值" to Icons.Default.CreditCard, "数据备份" to Icons.Default.Shield
        )
        for (row in 0 until 2) {
            Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                for (col in 0 until 4) {
                    val (name, icon) = tools[row * 4 + col]
                    Column(
                        Modifier.weight(1f).height(88.dp).clip(RoundedCornerShape(14.dp))
                            .background(VCard2).border(1.dp, VLine, RoundedCornerShape(14.dp))
                            .clickable {
                                when (name) {
                                    "音色复刻" -> onTab(4)
                                    "算力明细", "数据备份" -> onTab(3)
                                    else -> toast = "$name · 按账户配置下发"
                                }
                            },
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(icon, contentDescription = name, tint = VGreen, modifier = Modifier.size(22.dp))
                        Spacer(Modifier.height(8.dp))
                        Text(name, color = VTx, fontSize = 11.sp)
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
        }
        Text("开播能力与素材均按账户配置下发，平台差异以控制台内提示为准",
            color = Color(0xFF4A4E5C), fontSize = 10.sp, textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp))
        Spacer(Modifier.height(70.dp))
    }

    if (showPicker) {
        AlertDialog(
            onDismissRequest = { showPicker = false },
            title = { Text("选择接入平台", color = VTx) },
            text = {
                Column {
                    platforms.forEach { p ->
                        Row(Modifier.fillMaxWidth().clickable { toggle(p.name); showPicker = false }
                            .padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(30.dp).clip(RoundedCornerShape(8.dp)).background(p.color),
                                contentAlignment = Alignment.Center) {
                                Text(p.mark, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(Modifier.width(12.dp))
                            Text(p.name, color = VTx, fontSize = 14.sp, modifier = Modifier.weight(1f))
                            if (p.name in connected) {
                                Icon(Icons.Default.CheckCircle, contentDescription = "已接入", tint = VGreen,
                                    modifier = Modifier.size(18.dp))
                            }
                        }
                        Divider(color = VLine)
                    }
                    Text("登录态仅保存在本机，本 App 不上传任何平台凭据。", color = VSub, fontSize = 11.sp,
                        modifier = Modifier.padding(top = 10.dp))
                }
            },
            confirmButton = { TextButton(onClick = { showPicker = false }) { Text("完成") } },
            containerColor = VCard2
        )
    }
    if (toast != null) {
        Box(Modifier.fillMaxSize().padding(bottom = 90.dp), contentAlignment = Alignment.BottomCenter) {
            Box(Modifier.clip(RoundedCornerShape(20.dp)).background(Color(0xFF2A2F3A)).padding(10.dp, 18.dp)) {
                Text(toast!!, color = VTx, fontSize = 13.sp)
            }
        }
    }
}
