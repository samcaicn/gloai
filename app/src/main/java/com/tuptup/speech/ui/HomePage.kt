package com.tuptup.speech.ui

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuptup.speech.data.Platforms
import com.tuptup.speech.data.Settings
import com.tuptup.speech.live.LiveCommentClient
import com.tuptup.speech.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Locale

/** 首页平台接入标记（仅本机记录，不代表真实登录态） */
class ConnectState(ctx: Context) {
    private val sp = ctx.getSharedPreferences("connect", Context.MODE_PRIVATE)
    var connected: Set<String>
        get() = sp.getStringSet("connected", emptySet()) ?: emptySet()
        set(v) = sp.edit().putStringSet("connected", v).apply()
}

@Composable
fun HomePage(vm: MainViewModel, mod: Modifier, onTab: (Int) -> Unit, onLive: () -> Unit,
             onComments: () -> Unit, onCompanion: () -> Unit, onStudio: () -> Unit) {
    val ctx = LocalContext.current
    val settings = remember { Settings(ctx) }
    val loggedCount = Platforms.ALL.count { settings.isPlatformLoggedIn(it.name) }
    val history by vm.history.collectAsState()
    val ui by vm.ui.collectAsState()
    val client = remember { LiveCommentClient.get(ctx) }
    val liveStatus by client.status.collectAsState()
    val engine by vm.tts.engineState.collectAsState()

    val hour = SimpleDateFormat("HH", Locale.getDefault()).format(java.util.Date()).toIntOrNull() ?: 12
    val greet = when (hour) { in 0..5 -> "夜深了，主播"; in 6..10 -> "早上好，主播"; in 11..13 -> "中午好，主播"; in 14..18 -> "下午好，主播"; else -> "晚上好，主播" }
    val timeStr = SimpleDateFormat("HH:mm", Locale.getDefault()).format(java.util.Date())

    Column(mod.fillMaxSize().verticalScroll(rememberScrollState()).background(Bg)) {
        Spacer(Modifier.height(16.dp))
        // 品牌行：闪电 Logo + 快直播
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(38.dp).clip(RoundedCornerShape(12.dp))
                .background(brush = Brush.linearGradient(listOf(Gold, Accent))),
                contentAlignment = Alignment.Center) {
                Text("⚡", color = Color.White, fontSize = 20.sp)
            }
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text("快直播", color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                Text(greet, color = Muted, fontSize = 11.sp)
            }
            Text(timeStr, color = Ink3, fontSize = 12.sp)
        }
        Spacer(Modifier.height(16.dp))

        // ===== 英雄区：橙红渐变 + 一键开播 =====
        Box(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp).clip(RoundedCornerShape(24.dp))
                .background(brush = Brush.linearGradient(listOf(Color(0xFFFF6A3D), Color(0xFFFF4A1E))))
                .clickable { onLive() }
        ) {
            Column(Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("⚡ 快直播 · AI 主播", color = Color.White.copy(alpha = 0.92f),
                        fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.weight(1f))
                    Surface(color = Color.White.copy(alpha = 0.2f), shape = RoundedCornerShape(999.dp)) {
                        Text("就绪", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
                    }
                }
                Spacer(Modifier.height(12.dp))
                Text("一键开播", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(4.dp))
                Text(
                    if (loggedCount == 0) "去登录平台，开播后自动采集评论、AI 回复并播讲"
                    else "已接入 $loggedCount 个平台 · 评论自动采集、AI 回复、语音播讲",
                    color = Color.White.copy(alpha = 0.92f), fontSize = 12.sp
                )
                Spacer(Modifier.height(18.dp))
                Row(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(Color.White),
                    horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.PlayArrow, null, tint = AccentDeep, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("开始直播", color = AccentDeep, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(vertical = 13.dp))
                }
            }
        }

        // ===== 导播台入口：完整直播间编辑（组件/背景/语音/音乐/弹窗/定时） =====
        Spacer(Modifier.height(10.dp))
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp).clip(RoundedCornerShape(16.dp))
                .background(Card).clickable { onStudio() }.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(AccentSoft),
                contentAlignment = Alignment.Center) {
                Icon(Icons.Default.DashboardCustomize, null, tint = Accent, modifier = Modifier.size(22.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text("导播台 · 直播间编辑", color = TextMain, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text("组件 / 背景 / 语音 / 音乐 / 弹窗 / 定时发布", color = Muted, fontSize = 10.sp)
            }
            Icon(Icons.Default.ChevronRight, null, tint = Muted, modifier = Modifier.size(18.dp))
        }

        // ===== 数据卡前置（按查看频次：评论历史 > 话术池 > 已接平台） =====
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MetricCard("评论历史", history.size.toString(), Success, Modifier.weight(1f), onComments)
            MetricCard("话术池", ui.scriptCount.toString(), AiPurple, Modifier.weight(1f)) { onTab(2) }
            MetricCard("已接平台", loggedCount.toString(), Accent, Modifier.weight(1f)) { onLive() }
        }

        // ===== 快捷入口：按操作频次排布（评论明细最高频，设置类低频移除） =====
        HomeSectionTitle("快捷入口", "QUICK")
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                QuickItem(Icons.Default.Comment, "评论明细", Success.copy(alpha = 0.12f), Success, Modifier.weight(1f)) { onComments() }
                QuickItem(Icons.Default.RecordVoiceOver, "声音", AccentSoft, Accent, Modifier.weight(1f)) { onTab(2) }
                QuickItem(Icons.Default.ShoppingBag, "话术", AiPurple.copy(alpha = 0.12f), AiPurple, Modifier.weight(1f)) { onTab(2) }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                QuickItem(Icons.Default.Mic, "AI 陪播", AccentSoft, AccentDeep, Modifier.weight(1f)) { onCompanion() }
                QuickItem(Icons.Default.LiveTv, "平台登录", Gold.copy(alpha = 0.14f), Color(0xFFB45309), Modifier.weight(1f)) { onLive() }
                Spacer(Modifier.weight(1f))
            }
        }

        // ===== 运行状态 =====
        HomeSectionTitle("运行状态", "STATUS")
        HomeCardBox {
            StatusLine("评论采集", liveStatus, liveStatus.contains("已"))
            StatusLine("评论历史", "${history.size} 条", history.isNotEmpty())
            StatusLine("当前音色", engine.take(28), engine != "未初始化")
        }

        Spacer(Modifier.height(16.dp))
        Text("所有数据仅保存在本机 · 克隆他人声音须本人授权",
            color = Ink3, fontSize = 10.sp, modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        Spacer(Modifier.height(60.dp))
    }
}

@Composable
private fun MetricCard(label: String, value: String, tint: Color, mod: Modifier, onClick: () -> Unit = {}) {
    Surface(color = Card, shape = RoundedCornerShape(12.dp),
        modifier = mod.clip(RoundedCornerShape(12.dp)).clickable { onClick() }, tonalElevation = 1.dp) {
        Column(Modifier.padding(vertical = 14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, color = tint, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(2.dp))
            Text(label, color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun QuickItem(icon: ImageVector, label: String, bg: Color, tint: Color, mod: Modifier, onClick: () -> Unit) {
    Surface(color = Card, shape = RoundedCornerShape(16.dp),
        modifier = mod.clip(RoundedCornerShape(16.dp)).clickable { onClick() }, tonalElevation = 1.dp) {
        Column(Modifier.padding(vertical = 14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(42.dp).clip(RoundedCornerShape(14.dp)).background(bg), contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(21.dp))
            }
            Spacer(Modifier.height(8.dp))
            Text(label, color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun HomeSectionTitle(title: String, en: String) {
    Row(Modifier.padding(horizontal = 18.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(title, color = TextMain, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
        Spacer(Modifier.width(8.dp))
        Text(en, color = Ink3, fontSize = 9.sp)
    }
}

@Composable
private fun HomeCardBox(content: @Composable ColumnScope.() -> Unit) {
    Surface(color = Card, shape = RoundedCornerShape(16.dp), modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
        tonalElevation = 1.dp) {
        Column(Modifier.padding(16.dp), content = content)
    }
}

@Composable
private fun StatusLine(label: String, value: String, ok: Boolean) {
    Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(8.dp).clip(RoundedCornerShape(4.dp)).background(if (ok) Success else Ink3))
        Spacer(Modifier.width(10.dp))
        Text(label, color = Muted, fontSize = 12.sp, modifier = Modifier.weight(1f))
        Text(value, color = if (ok) TextMain else Muted, fontSize = 12.sp, maxLines = 1,
            modifier = Modifier.weight(1.5f))
    }
}
