package com.tuptup.speech.ui

import android.annotation.SuppressLint
import android.webkit.WebView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.tuptup.speech.live.LiveCommentClient

private val CGreen = Color(0xFF07C160)
private val CLime = Color(0xFFC7FF3D)
private val CCard = Color(0xFF14151F)
private val CCard2 = Color(0xFF1B1D29)
private val CLine = Color(0xFF252836)
private val CTx = Color(0xFFE9ECF2)
private val CSub = Color(0xFF8C8A9A)

/**
 * 直播间评论采集页。
 * 核心能力复刻自反编译分析：WebView DOM 注入采集 + 关键词规则自动回复。
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun CommentPage(mod: Modifier) {
    val ctx = LocalContext.current
    val client = remember { LiveCommentClient.get(ctx) }
    val comments by client.comments.collectAsState()
    val status by client.status.collectAsState()
    val rules by client.rules.collectAsState()
    val replyEvent by client.replyEvents.collectAsState()

    var url by remember { mutableStateOf("") }
    var selector by remember { mutableStateOf("[class*=comment], [class*=danmu], .chat-item") }
    var keyword by remember { mutableStateOf("") }
    var reply by remember { mutableStateOf("") }
    var showWebView by remember { mutableStateOf(false) }
    var autoReply by remember { mutableStateOf(true) }
    var toast by remember { mutableStateOf<String?>(null) }
    var webViewRef by remember { mutableStateOf<WebView?>(null) }

    if (toast != null) LaunchedEffect(toast) { kotlinx.coroutines.delay(1800); toast = null }

    // 自动回复事件 → 注入页面
    LaunchedEffect(replyEvent) {
        replyEvent?.let {
            if (autoReply) {
                client.sendReplyToPage(it.text)
                toast = "自动回复：${it.text.take(16)}"
            }
        }
    }

    Column(mod.fillMaxSize().verticalScroll(rememberScrollState()).background(Color(0xFF08080F))) {
        Spacer(Modifier.height(14.dp))
        Row(Modifier.padding(horizontal = 18.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("03", color = CGreen, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(10.dp))
            Text("评论采集", color = CTx, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        }
        Text("WebView 注入采集直播间评论，关键词规则自动回复（能力复刻自反编译分析）",
            color = CSub, fontSize = 11.sp, modifier = Modifier.padding(horizontal = 18.dp, vertical = 6.dp))

        // 状态
        Row(Modifier.padding(horizontal = 18.dp, vertical = 10.dp).fillMaxWidth()
            .clip(RoundedCornerShape(12.dp)).background(CCard).padding(13.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(7.dp).clip(RoundedCornerShape(4.dp))
                .background(if (status.contains("已")) CGreen else CSub))
            Spacer(Modifier.width(10.dp))
            Text("采集状态", color = CSub, fontSize = 12.sp, modifier = Modifier.weight(1f))
            Text(status, color = if (status.contains("已")) CGreen else CTx, fontSize = 12.sp)
        }

        // 配置
        CSection("接入配置", "CONFIG")
        Column(Modifier.padding(horizontal = 16.dp).fillMaxWidth()
            .clip(RoundedCornerShape(14.dp)).background(CCard2).border(1.dp, CLine, RoundedCornerShape(14.dp))
            .padding(14.dp)) {
            OutlinedTextField(url, { url = it }, label = { Text("直播间 URL（自己已登录的页面）") },
                modifier = Modifier.fillMaxWidth(), singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CGreen, unfocusedBorderColor = CLine))
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(selector, { selector = it }, label = { Text("评论节点 CSS 选择器") },
                modifier = Modifier.fillMaxWidth(), singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CGreen, unfocusedBorderColor = CLine))
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = {
                    if (url.isBlank()) { toast = "请先填直播间 URL"; return@Button }
                    showWebView = true
                    toast = "已加载，正在注入采集脚本"
                }, modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = CGreen)) {
                    Text("加载并采集", color = Color(0xFF04231A), fontSize = 12.sp)
                }
                OutlinedButton(onClick = {
                    client.disconnect(); showWebView = false; webViewRef = null
                    toast = "已停止采集"
                }, modifier = Modifier.weight(1f)) {
                    Text("停止", fontSize = 12.sp)
                }
            }
        }

        // WebView
        if (showWebView) {
            Spacer(Modifier.height(10.dp))
            Text("直播间页面（采集脚本已注入）", color = CSub, fontSize = 11.sp,
                modifier = Modifier.padding(horizontal = 18.dp))
            AndroidView(factory = { c ->
                WebView(c).apply {
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.userAgentString = settings.userAgentString + " TuptupComment/1.0"
                    webViewRef = this
                    // 关键：loadUrl 之前先注入 JS 桥接对象
                    client.setupBridge(this)
                    webViewClient = object : android.webkit.WebViewClient() {
                        override fun onPageFinished(view: WebView?, u: String?) {
                            super.onPageFinished(view, u)
                            client.attachWebView(this@apply, selector)
                            client.injectReplyScript("input, textarea, [contenteditable=true]")
                        }
                    }
                    loadUrl(url)
                }
            }, modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth().height(260.dp)
                .clip(RoundedCornerShape(14.dp)).background(Color.Black))
        }

        // 关键词规则
        Spacer(Modifier.height(14.dp))
        CSection("自动回复规则", "${rules.size} RULES")
        Column(Modifier.padding(horizontal = 16.dp).fillMaxWidth()
            .clip(RoundedCornerShape(14.dp)).background(CCard2).border(1.dp, CLine, RoundedCornerShape(14.dp))
            .padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("启用自动回复", color = CTx, fontSize = 13.sp, modifier = Modifier.weight(1f))
                Switch(autoReply, { autoReply = it })
            }
            Spacer(Modifier.height(8.dp))
            if (rules.isEmpty()) {
                Text("暂无规则，添加后命中关键词会自动回复", color = CSub, fontSize = 11.sp)
            } else {
                rules.forEach { r ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("「${r.keyword}」→ ${r.reply}", color = CTx, fontSize = 12.sp, modifier = Modifier.weight(1f))
                        Icon(Icons.Default.Delete, contentDescription = "删除", tint = Color(0xFFFF6B6B),
                            modifier = Modifier.size(18.dp).clickable {
                                client.setRules(rules - r); toast = "规则已删除"
                            })
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(keyword, { keyword = it }, label = { Text("关键词") },
                modifier = Modifier.fillMaxWidth(), singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CGreen, unfocusedBorderColor = CLine))
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(reply, { reply = it }, label = { Text("回复内容") },
                modifier = Modifier.fillMaxWidth(), singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CGreen, unfocusedBorderColor = CLine))
            Spacer(Modifier.height(10.dp))
            Button(onClick = {
                if (keyword.isBlank() || reply.isBlank()) { toast = "关键词和回复都要填"; return@Button }
                client.setRules(rules + LiveCommentClient.ReplyRule(keyword, reply))
                keyword = ""; reply = ""; toast = "规则已添加"
            }, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = CGreen)) {
                Text("添加规则", color = Color(0xFF04231A), fontSize = 12.sp)
            }
        }

        // 评论流
        Spacer(Modifier.height(14.dp))
        CSection("实时评论", "${comments.size} 条")
        if (comments.isEmpty()) {
            Text("暂无评论，加载直播间后会自动采集", color = CSub, fontSize = 11.sp,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp))
        } else {
            Column(Modifier.padding(horizontal = 16.dp).fillMaxWidth()
                .clip(RoundedCornerShape(14.dp)).background(CCard2).border(1.dp, CLine, RoundedCornerShape(14.dp))
                .padding(12.dp)) {
                comments.takeLast(30).reversed().forEach { c ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                        Text(c.user, color = CLime, fontSize = 11.sp, modifier = Modifier.width(70.dp))
                        Text(c.text, color = CTx, fontSize = 12.sp, modifier = Modifier.weight(1f))
                    }
                }
            }
        }
        Spacer(Modifier.height(80.dp))
    }

    if (toast != null) {
        Box(Modifier.fillMaxSize().padding(bottom = 90.dp), contentAlignment = Alignment.BottomCenter) {
            Box(Modifier.clip(RoundedCornerShape(20.dp)).background(Color(0xFF2A2F3A)).padding(10.dp, 18.dp)) {
                Text(toast!!, color = CTx, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun CSection(title: String, en: String) {
    Row(Modifier.padding(horizontal = 18.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.width(3.dp).height(16.dp).background(CGreen))
        Spacer(Modifier.width(8.dp))
        Text(title, color = CTx, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.weight(1f))
        Text(en, color = CSub, fontSize = 10.sp)
    }
}
