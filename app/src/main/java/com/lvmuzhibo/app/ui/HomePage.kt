package com.lvmuzhibo.app.ui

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
import com.lvmuzhibo.app.data.Platforms
import com.lvmuzhibo.app.data.Settings
import com.lvmuzhibo.app.live.LiveCommentClient
import com.lvmuzhibo.app.ui.theme.*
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
    val voiceName = com.lvmuzhibo.app.tts.DoubaoTtsEngine.voice(settings.anchorVoiceSid)?.name
        ?: (if (settings.doubaoCloneSpeaker.isNotBlank()) "克隆音色" else "默认音色")
    val ssoLogged = com.lvmuzhibo.app.sso.SsoManager.isLoggedIn(ctx)

    Column(mod.fillMaxSize().verticalScroll(rememberScrollState()).background(Bg)) {
        Spacer(Modifier.height(26.dp))
        // 页头（对齐设计稿 page-title：问候语 + 入口图标）
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("午安，主播 👋", color = TextMain, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(4.dp))
                Text("LvMuZhibo · 3 秒确认即可开播", color = Muted, fontSize = 12.sp)
            }
            Box(Modifier.size(42.dp).clip(RoundedCornerShape(14.dp)).background(AccentSoft)
                .clickable { onTab(2) }, contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Person, null, tint = Accent, modifier = Modifier.size(22.dp))
            }
        }
        Spacer(Modifier.height(16.dp))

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
            // 两个开播入口：无人开播（隐藏到悬浮窗，后台播讲）/ 有人开播（易创风格相机抠像）
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(color = Color.White, shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(14.dp)).clickable { onUnmanned() }) {
                    Row(Modifier.fillMaxWidth().padding(vertical = 13.dp),
                        horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.VisibilityOff, null, tint = AccentDeep, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("无人开播", color = AccentDeep, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
                Surface(color = AccentDeep, shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(14.dp)).clickable { onYcLive() }) {
                    Row(Modifier.fillMaxWidth().padding(vertical = 13.dp),
                        horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Videocam, null, tint = Color.White, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("有人开播", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
                    }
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
        // 制作视频：跳系统默认浏览器打开 kcp.lvmuzhibo.top（视频制作工作台）
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            QuickItem(Icons.Default.Movie, "制作视频", AiPurple.copy(alpha = 0.12f), AiPurple, Modifier.weight(1f)) {
                runCatching {
                    ctx.startActivity(
                        android.content.Intent(android.content.Intent.ACTION_VIEW,
                            android.net.Uri.parse("https://kcp.lvmuzhibo.top"))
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
    // 局域网中继开启时，评论来自 PC 服务，登录计数不再有意义，界面展示中继状态
    val relayOn = settings.relayEnabled
    val relay = remember { com.lvmuzhibo.app.live.RelayCommentClient.get(ctx) }
    val relayStatus by relay.status.collectAsState()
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
            if (relayOn) {
                // 中继模式：第三张卡改为中继状态，一眼看出采集来源是否在线
                MetricCard("评论来源", if (relayStatus.startsWith("已连接")) "中继" else "未连接",
                    Accent, Modifier.weight(1f)) { onTab(2) }
            } else {
                MetricCard("已接平台", loggedCount.toString(), Accent, Modifier.weight(1f)) { onLive() }
            }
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
                // 局域网模式：折叠平台登录入口，改为「中继设置」直达设置页
                if (relayOn) {
                    QuickItem(Icons.Default.Lan, "中继设置", Gold.copy(alpha = 0.14f), Color(0xFFB45309), Modifier.weight(1f)) { onTab(2) }
                } else {
                    QuickItem(Icons.Default.LiveTv, "平台登录", Gold.copy(alpha = 0.14f), Color(0xFFB45309), Modifier.weight(1f)) { onLive() }
                }
                Spacer(Modifier.weight(1f))
            }
        }
        HomeSectionTitle("运行状态", "STATUS")
        HomeCardBox {
            if (relayOn) {
                // 中继模式：展示服务地址与连接态，代替 WebView 采集状态
                StatusLine("局域网中继", "$relayStatus ${if (settings.relayHost.isNotBlank()) settings.relayHost else ""}".trim(),
                    relayStatus.startsWith("已连接"))
            } else {
                StatusLine("评论采集", liveStatus, liveStatus.contains("已"))
            }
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
