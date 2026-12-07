package com.tuptup.speech.ui

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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

/**
 * 首页 = 导播台「快速开播」主页。直播间卡片点进去就是可编辑/可开播的导播台工作区。
 * 原来的评论/话术/陪播入口收进「直播助手」页（AssistantPage），一个都没丢。
 */
@Composable
fun HomePage(vm: MainViewModel, mod: Modifier, onTab: (Int) -> Unit, onLive: () -> Unit,
             onComments: () -> Unit, onCompanion: () -> Unit, onStudio: () -> Unit) {
    val ctx = LocalContext.current
    val settings = remember { Settings(ctx) }
    val store = remember { com.tuptup.speech.data.StudioStore(ctx) }
    var room by remember { mutableStateOf(store.load()) }
    val loggedCount = Platforms.ALL.count { settings.isPlatformLoggedIn(it.name) }

    Column(mod.fillMaxSize().verticalScroll(rememberScrollState())
        .background(Brush.verticalGradient(listOf(Color(0xFFF3F8FF), Color(0xFFFFFFFF), Color(0xFFF7F9FD))))) {
        Spacer(Modifier.height(28.dp))
        Column(Modifier.fillMaxWidth().clickable { onStudio() }
            .padding(horizontal = 22.dp, vertical = 4.dp)) {
            Text("快速开播", color = Color(0xFF15233D), fontSize = 30.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(6.dp))
            Text("一键开播抢先一步 ›", color = Color(0xFF6B7A93), fontSize = 13.sp)
        }
        Spacer(Modifier.height(22.dp))

        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            // 添加直播间卡片
            Box(Modifier.weight(1f).aspectRatio(0.82f).clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .border(2.dp, Color(0xFFB8D4F7), RoundedCornerShape(16.dp))
                .clickable { store.clear(); room = store.load(); onStudio() },
                contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size(64.dp).clip(RoundedCornerShape(20.dp))
                        .background(Brush.linearGradient(listOf(Color(0xFFE9F3FF), Color(0xFFD9EAFF)))),
                        contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.PlayArrow, null, tint = Color(0xFF3D8BFF), modifier = Modifier.size(30.dp))
                    }
                    Spacer(Modifier.height(12.dp))
                    Text("添加直播间", color = Color(0xFF5A6C85), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
            // 直播间卡片：封面/画面预览 + 平台标签 + 房间名
            Box(Modifier.weight(1f).aspectRatio(0.82f).clip(RoundedCornerShape(16.dp))
                .background(Color.White).clickable { onStudio() }) {
                Box(Modifier.fillMaxWidth().aspectRatio(0.9f).clip(RoundedCornerShape(14.dp))
                    .background(Brush.linearGradient(listOf(Color(0xFFDCE8F7), Color(0xFFC7D9EF))))) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.SmartToy, null, tint = Color.White.copy(0.9f), modifier = Modifier.size(46.dp))
                    }
                    // 选中勾（导播台真机卡片右上角）
                    Box(Modifier.size(26.dp).clip(RoundedCornerShape(50)).background(Color.White)
                        .align(Alignment.TopEnd).padding(3.dp), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Check, null, tint = Color(0xFF3D8BFF), modifier = Modifier.size(16.dp))
                    }
                    // 平台标签（左下角）
                    Surface(color = Color(0xCC1E2A3C), shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.align(Alignment.BottomStart).padding(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
                            Icon(Icons.Default.LiveTv, null, tint = Color.White, modifier = Modifier.size(12.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (loggedCount > 0) room.platform else "未登录", color = Color.White, fontSize = 10.sp)
                        }
                    }
                }
                Text(room.name, color = Color(0xFF15233D), fontSize = 13.sp, fontWeight = FontWeight.Bold,
                    maxLines = 1, modifier = Modifier.align(Alignment.BottomStart).padding(horizontal = 6.dp, vertical = 6.dp))
            }
        }

        Spacer(Modifier.height(28.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("直播助手", color = Color(0xFF15233D), fontSize = 17.sp, fontWeight = FontWeight.Bold)
                Text("评论 · 话术 · 声音 · 陪播 · 平台登录", color = Color(0xFF6B7A93), fontSize = 11.sp)
            }
            TextButton(onClick = { onTab(1) }) { Text("进入", color = Color(0xFF3D8BFF), fontSize = 13.sp) }
        }
        Spacer(Modifier.height(60.dp))
    }
}

/** 直播助手：原首页的评论/话术/声音/陪播/平台登录 + 运行状态，从导播台首页分流过来。 */
@Composable
fun AssistantPage(vm: MainViewModel, mod: Modifier, onLive: () -> Unit,
                  onComments: () -> Unit, onCompanion: () -> Unit, onTab: (Int) -> Unit) {
    val ctx = LocalContext.current
    val settings = remember { Settings(ctx) }
    val loggedCount = Platforms.ALL.count { settings.isPlatformLoggedIn(it.name) }
    val history by vm.history.collectAsState()
    val ui by vm.ui.collectAsState()
    val client = remember { LiveCommentClient.get(ctx) }
    val liveStatus by client.status.collectAsState()
    val engine by vm.tts.engineState.collectAsState()

    Column(mod.fillMaxSize().verticalScroll(rememberScrollState()).background(Bg)) {
        Spacer(Modifier.height(20.dp))
        Text("直播助手", color = TextMain, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.padding(horizontal = 20.dp))
        Spacer(Modifier.height(14.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MetricCard("评论历史", history.size.toString(), Success, Modifier.weight(1f), onComments)
            MetricCard("话术池", ui.scriptCount.toString(), AiPurple, Modifier.weight(1f)) { onTab(2) }
            MetricCard("已接平台", loggedCount.toString(), Accent, Modifier.weight(1f)) { onLive() }
        }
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
        HomeSectionTitle("运行状态", "STATUS")
        HomeCardBox {
            StatusLine("评论采集", liveStatus, liveStatus.contains("已"))
            StatusLine("评论历史", "${history.size} 条", history.isNotEmpty())
            StatusLine("当前音色", engine.take(28), engine != "未初始化")
        }
        Spacer(Modifier.height(40.dp))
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
