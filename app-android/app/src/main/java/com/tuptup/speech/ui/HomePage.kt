package com.tuptup.speech.ui

import android.content.Context
import androidx.compose.foundation.BorderStroke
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
 * 首页 = 导播台「快速开播」主页 + 设计稿 v3.1「开播就绪检查卡」。
 * - 设计参考：design/apk-hifi.html + 界面重设计说明.md（红色系 #FF5A2C，3 秒确认一键开播）
 * - 保留导播台双卡片交互：卡片点进去就是可编辑/可开播的工作区，开播后留在编辑页可继续调整。
 * - 所有指标取真实数据，不硬编码演示数字。
 */
@Composable
fun HomePage(vm: MainViewModel, mod: Modifier, onTab: (Int) -> Unit, onLive: () -> Unit,
onComments: () -> Unit, onCompanion: () -> Unit, onUnmanned: () -> Unit = {},
onYcLive: () -> Unit = {}) {
    val ctx = LocalContext.current
    val settings = remember { Settings(ctx) }
    val loggedCount = Platforms.ALL.count { settings.isPlatformLoggedIn(it.name) }
    val history by vm.history.collectAsState()
    val ui by vm.ui.collectAsState()
    val replied = history.count { !it.reply.isNullOrBlank() }
    val voiceName = com.tuptup.speech.tts.DoubaoTtsEngine.voice(settings.anchorVoiceSid)?.name
        ?: (if (settings.doubaoCloneSpeaker.isNotBlank()) "克隆音色" else "默认音色")
    val ssoLogged = com.tuptup.speech.sso.SsoManager.isLoggedIn(ctx)
    // 开播场景：无人开播（现有导播台）/ 有人开播（相机抠像+场景组），本地记忆上次选择
    var liveMode by remember { mutableStateOf(settings.liveMode) }

    Column(mod.fillMaxSize().verticalScroll(rememberScrollState()).background(Bg)) {
        Spacer(Modifier.height(26.dp))
        // 页头（对齐设计稿 page-title：问候语 + 入口图标）
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("午安，主播 👋", color = TextMain, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(4.dp))
                Text("快直播 · 3 秒确认即可开播", color = Muted, fontSize = 12.sp)
            }
            Box(Modifier.size(42.dp).clip(RoundedCornerShape(14.dp)).background(AccentSoft)
                .clickable { onTab(2) }, contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Person, null, tint = Accent, modifier = Modifier.size(22.dp))
            }
        }
        Spacer(Modifier.height(16.dp))

        // 开播场景：无人开播（AI 播讲，不出镜）/ 有人开播（真人出镜 + 相机抠像 + 场景背景）
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SceneModeCard("无人开播", "AI 播讲 · 评论采集 · 无需出镜", Icons.Default.SmartToy,
                liveMode == "unmanned", Modifier.weight(1f)) {
                liveMode = "unmanned"; settings.liveMode = "unmanned"
            }
            SceneModeCard("有人开播", "真人出镜 · 相机抠像 · 场景背景", Icons.Default.Videocam,
                liveMode == "hosted", Modifier.weight(1f)) {
                liveMode = "hosted"; settings.liveMode = "hosted"
            }
        }

        // 开播就绪检查卡（设计稿 hero：橙红渐变 + 就绪 chip + 一键开播）
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(Color(0xFFFF6A3D), Color(0xFFFF4A1E))))
            .padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("开播就绪检查", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(8.dp))
                Surface(color = Color.White.copy(alpha = 0.18f), shape = RoundedCornerShape(999.dp)) {
                    Text("● 就绪", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp))
                }
            }
            Spacer(Modifier.height(10.dp))
            Text("3 秒确认，一键开播", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(5.dp))
            Text("自动采集评论 · AI 回复 · 语音播讲，开播后可退回桌面",
                color = Color.White.copy(0.92f), fontSize = 11.sp)
            Spacer(Modifier.height(14.dp))
            // 两行 chip（窄屏自动均分，避免溢出；符号+颜色双通道表达状态）
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(Modifier.weight(1f)) { ReadyChip(if (loggedCount > 0) "✓ 平台 $loggedCount" else "! 平台未登录", loggedCount > 0) }
                Box(Modifier.weight(1f)) { ReadyChip("✓ $voiceName", true) }
            }
            Spacer(Modifier.height(8.dp))
            ReadyChip(if (ssoLogged) "✓ 云端已授权" else "! 云端未登录", ssoLogged)
            Spacer(Modifier.height(16.dp))
            Surface(color = Color.White, shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).clickable {
                    if (liveMode == "hosted") onYcLive() else onUnmanned()
                }) {
                Row(Modifier.fillMaxWidth().padding(vertical = 13.dp),
                    horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.PlayArrow, null, tint = AccentDeep, modifier = Modifier.size(19.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(if (liveMode == "hosted") "进入有人开播" else "开始无人开播",
                        color = AccentDeep, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold)
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        // 指标行（真实数据：今日评论 / AI 已回复 / 话术池）
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MetricCard("今日评论", history.size.toString(), AiPurple, Modifier.weight(1f), onComments)
            MetricCard("AI 已回复", replied.toString(), Accent, Modifier.weight(1f), onComments)
            MetricCard("话术池", ui.scriptCount.toString(), Success, Modifier.weight(1f)) { onTab(2) }
        }

        Spacer(Modifier.height(22.dp))
        // 两个开播入口：无人开播（隐藏到悬浮窗）/ 有人开播（易创风格）
        HomeSectionTitle("开播", "LIVE")
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            // 无人开播：一键隐藏界面，仅留悬浮窗继续采集/回复/播讲
            Box(Modifier.weight(1f).aspectRatio(0.82f).clip(RoundedCornerShape(16.dp))
                .background(Card).border(2.dp, AccentSoft, RoundedCornerShape(16.dp))
                .clickable { onUnmanned() },
                contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size(64.dp).clip(RoundedCornerShape(20.dp))
                        .background(Brush.linearGradient(listOf(AccentSoft, Color(0xFFFFDCCB)))),
                        contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.VisibilityOff, null, tint = Accent, modifier = Modifier.size(30.dp))
                    }
                    Spacer(Modifier.height(12.dp))
                    Text("无人开播", color = TextMain, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp))
                    Text("隐藏界面 · 仅悬浮窗播讲", color = Muted, fontSize = 10.sp)
                }
            }
            Box(Modifier.weight(1f).aspectRatio(0.82f).clip(RoundedCornerShape(16.dp))
                .background(Card).clickable { onYcLive() }) {
                Box(Modifier.fillMaxWidth().aspectRatio(0.9f).clip(RoundedCornerShape(14.dp))
                    .background(Brush.linearGradient(listOf(Color(0xFFFFE4D6), Color(0xFFFFD0B8))))) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.SmartToy, null, tint = Color.White, modifier = Modifier.size(46.dp))
                    }
                    Box(Modifier.size(26.dp).clip(RoundedCornerShape(50)).background(Color.White)
                        .align(Alignment.TopEnd).padding(3.dp), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Check, null, tint = Accent, modifier = Modifier.size(16.dp))
                    }
                    Surface(color = Color(0xCC1E2A3C), shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.align(Alignment.BottomStart).padding(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
                            Icon(Icons.Default.LiveTv, null, tint = Color.White, modifier = Modifier.size(12.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (loggedCount > 0) "已接平台 $loggedCount" else "未接平台", color = Color.White, fontSize = 10.sp)
                        }
                    }
                }
                Text("有人开播", color = TextMain, fontSize = 13.sp, fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.BottomStart).padding(horizontal = 6.dp, vertical = 6.dp))
            }
        }

        Spacer(Modifier.height(10.dp))
        // 快捷入口：按操作频次排（评论明细 › 声音 › 话术 › 平台登录），低频入口不进首页
        HomeSectionTitle("快捷入口", "QUICK")
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            QuickItem(Icons.Default.Comment, "评论明细", AiPurple.copy(alpha = 0.12f), AiPurple, Modifier.weight(1f)) { onComments() }
            QuickItem(Icons.Default.RecordVoiceOver, "声音", AccentSoft, Accent, Modifier.weight(1f)) { onTab(2) }
            QuickItem(Icons.Default.ShoppingBag, "话术", Success.copy(alpha = 0.12f), Success, Modifier.weight(1f)) { onTab(2) }
            QuickItem(Icons.Default.LiveTv, "平台登录", Gold.copy(alpha = 0.14f), Color(0xFFB45309), Modifier.weight(1f)) { onLive() }
        }
        Spacer(Modifier.height(10.dp))
        // 制作视频：跳系统默认浏览器打开 kcp.tuptup.top（视频制作工作台）
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            QuickItem(Icons.Default.Movie, "制作视频", AiPurple.copy(alpha = 0.12f), AiPurple, Modifier.weight(1f)) {
                runCatching {
                    ctx.startActivity(
                        android.content.Intent(android.content.Intent.ACTION_VIEW,
                            android.net.Uri.parse("https://kcp.tuptup.top"))
                            .addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
                    )
                }.onFailure {
                    android.widget.Toast.makeText(ctx, "未找到可用的浏览器", android.widget.Toast.LENGTH_SHORT).show()
                }
            }
            Spacer(Modifier.weight(3f))
        }
        Spacer(Modifier.height(40.dp))
    }
}

/** 就绪状态 chip：同时用 ✓/! 符号 + 颜色，不靠颜色单独传达状态（WCAG 1.4.1） */
@Composable
private fun ReadyChip(text: String, ok: Boolean) {
    Surface(color = Color.White.copy(alpha = 0.18f), shape = RoundedCornerShape(999.dp)) {
        Text(text, color = if (ok) Color.White else Color(0xFFFFD48A),
            fontSize = 10.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp))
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

/** 开播场景选择卡：无人开播（AI 播讲）/ 有人开播（真人出镜） */
@Composable
private fun SceneModeCard(
    title: String, desc: String, icon: ImageVector, selected: Boolean,
    modifier: Modifier = Modifier, onClick: () -> Unit
) {
    Surface(
        color = if (selected) AccentSoft else Card,
        shape = RoundedCornerShape(14.dp),
        border = if (selected) BorderStroke(2.dp, Accent) else null,
        modifier = modifier.clickable { onClick() }
    ) {
        Column(Modifier.padding(12.dp)) {
            Box(Modifier.size(34.dp).clip(RoundedCornerShape(10.dp))
                .background(if (selected) Accent else Ink3.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, tint = if (selected) Color.White else Muted,
                    modifier = Modifier.size(18.dp))
            }
            Spacer(Modifier.height(8.dp))
            Text(title, color = if (selected) AccentDeep else TextMain, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(3.dp))
            Text(desc, color = Muted, fontSize = 10.sp, maxLines = 2)
        }
    }
}
