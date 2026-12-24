package com.tuptup.speech.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.util.Log
import android.webkit.CookieManager
import android.webkit.WebView
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.tuptup.speech.data.CookieVault
import com.tuptup.speech.data.LivePlatform
import com.tuptup.speech.data.Platforms
import com.tuptup.speech.data.Settings
import com.tuptup.speech.live.LiveCommentClient
import com.tuptup.speech.live.WechatChannelsClient
import com.tuptup.speech.live.WechatChannelsRpa
import com.tuptup.speech.ui.theme.*
import org.json.JSONArray
import org.json.JSONObject

/** 与登录页同口径：按 domain+pair 去重合并 cookie 快照 */
private fun mergeLiveCookies(vararg snapshots: String): String {
    val out = JSONArray()
    val seen = HashSet<String>()
    for (s in snapshots) {
        if (s.isBlank()) continue
        try {
            val arr = JSONArray(s)
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val key = o.optString("domain", "") + "|" + o.optString("pair", "")
                if (key in seen) continue
                seen.add(key)
                out.put(JSONObject().apply {
                    put("domain", o.optString("domain", ""))
                    put("pair", o.optString("pair", ""))
                })
            }
        } catch (_: Exception) {}
    }
    return out.toString().takeIf { out.length() > 0 } ?: ""
}

/**
 * 开播浮层：登录后打开，自动加载已登录平台的直播页并采集评论。
 * 不提供系统浏览器入口（Cookie 隔离，抓不到登录态）；页面内重新登录也会自动回存 Cookie。
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun LiveSheet(vm: MainViewModel, settings: Settings, onOpenLogin: () -> Unit = {}, onClose: () -> Unit) {
    val ctx = LocalContext.current
    LaunchedEffect(Unit) { vm.startBackgroundSpeech() }
    val client = remember { LiveCommentClient.get(ctx) }
    val vhClient = remember { WechatChannelsClient.get(ctx) }
    val comments by client.comments.collectAsState()
    val status by client.status.collectAsState()
    val vhStatus by vhClient.status.collectAsState()
    val rpaStatus by WechatChannelsRpa.status.collectAsState()
    val aiReply by vm.aiReply.collectAsState()

    // 视频号采集通道：优先「网页扫码登录 + 原生协议长轮询」；
    // 只有没有 cookie 快照、或用户在登录页主动点过「无障碍兜底」时才走 RPA。
    // 其余平台仍要求 isPlatformLoggedIn（有 cookie 快照），避免空标记进开播页。
    val vhUseWeb = remember {
        settings.platformCookies("视频号").isNotBlank() && !settings.vhUseRpaFallback
    }
    // 无障碍授权状态实时刷新（开启后卡片自动从「引导」切到「就绪」）
    var rpaOn by remember { mutableStateOf(WechatChannelsRpa.isEnabled(ctx)) }
    LaunchedEffect(Unit) {
        while (true) {
            rpaOn = WechatChannelsRpa.isEnabled(ctx)
            kotlinx.coroutines.delay(1200)
        }
    }
    // 直播菜单列出全部平台（对齐原版「直播平台页」X2/i.1：14 个平台全量展示）。
    // 未登录的平台同样列出：选中后给出「去登录」引导，登录成功回来即可直接加载直播页。
    val all = remember { Platforms.ALL }
    var selected by remember { mutableStateOf(all.firstOrNull()?.name ?: "") }
    // 选中的平台未登录时，主区域改为登录引导（不再空白 webview）
    val selectedPlatform = all.firstOrNull { it.name == selected }
    val selectedLogged = selectedPlatform != null &&
            (selectedPlatform.name == "视频号" || settings.isPlatformLoggedIn(selectedPlatform.name))
    var webViewRef by remember { mutableStateOf<WebView?>(null) }
    var toast by remember { mutableStateOf<String?>(null) }
    val visitedUrls = remember(selected) { mutableSetOf<String>() }
    if (toast != null) LaunchedEffect(toast) { kotlinx.coroutines.delay(1800); toast = null }

    val isVh = selected == "视频号"
    LaunchedEffect(selected) {
        // 评论历史落库时记录平台来源
        vm.setPlatformTag(if (selected.isBlank()) "" else selected)
        // 网页通道由 WebView 加载后 startVhNative() 启动；无障碍通道由 MainViewModel 应用级自动接通，
        // 不依赖本页的 collect 转发（开播页关着也能采集+播讲）。
        if (!isVh || !vhUseWeb) vhClient.stop()
        if (isVh && !vhUseWeb) {
            WechatChannelsRpa.onState(
                if (WechatChannelsRpa.isEnabled(ctx)) "微信直播已就绪 · 等待开播"
                else "未开启无障碍 · 点下方「去开启无障碍」"
            )
        }
    }
    DisposableEffect(Unit) { onDispose { vhClient.stop() } }

    LaunchedEffect(comments) {
        val latest = comments.lastOrNull() ?: return@LaunchedEffect
        // RPA（视频号）评论已由 MainViewModel 直接 onNewComment，这里只处理 WebView 平台，避免双播
        if (!latest.fromRpa) vm.onNewComment(latest.user, latest.text, latest.ts)
    }
    // 直播间只语音讲解：AI 回复不发送到任何平台的直播间输入框，仅由 MainViewModel 进 TTS 口播队列

    /** 视频号网页通道：复用 WebView 登录后的 cookie，走原生 HTTP 长轮询采评论 */
    fun startVhNative() {
        if (!vhUseWeb || vhClient.isRunning()) return
        vhClient.start { user, text ->
            android.os.Handler(android.os.Looper.getMainLooper()).post {
                vm.onNewComment(user, text, System.currentTimeMillis())
            }
        }
    }

    fun saveCookiesIfLoggedIn(platform: LivePlatform) {
        val wv = webViewRef ?: return
        wv.evaluateJavascript(CookieVault.loginProbeJs()) { r ->
            if (!CookieVault.isLoggedIn(r, platform.loginUrl)) return@evaluateJavascript
            CookieManager.getInstance().flush()
            val urls = CookieVault.urlsFor(platform.loginUrl, platform.liveUrl, visitedUrls)
            val merged = mergeLiveCookies(CookieVault.export(urls), settings.platformCookies(platform.name))
            if (merged.isBlank()) return@evaluateJavascript
            settings.savePlatformCookies(platform.name, merged)
            settings.markPlatformLoggedIn(platform.name)
        }
    }

    Dialog(
        onDismissRequest = { client.disconnect(); onClose() },
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = Bg) {
            Column(Modifier.fillMaxSize().statusBarsPadding()
                // Dialog 窗口导航栏 inset 不可靠（ColorOS 报 0），用 Activity 真实值兜底
                .padding(bottom = dialogNavBarBottom(ctx, LocalDensity.current))
                .padding(horizontal = 16.dp)) {
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("开播中", color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Text("自动采集评论 · AI 回复 · 声音播讲", color = Muted, fontSize = 11.sp)
                    }
                    Surface(
                        color = if (vhUseWeb) (if (vhStatus.contains("已")) AccentSoft else Card2)
                                else if (isVh || status.contains("已")) AccentSoft else Card2,
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text(
                            if (vhUseWeb) vhStatus
                            else if (isVh) rpaStatus
                            else if (status.contains("已")) "采集中" else "未连接",
                            color = if (vhUseWeb) (if (vhStatus.contains("已")) AccentDeep else Muted)
                                    else if (isVh || status.contains("已")) AccentDeep else Muted,
                            fontSize = 10.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                    IconButton(onClick = { client.disconnect(); onClose() }) {
                        Icon(Icons.Default.Close, "关闭", tint = Muted)
                    }
                }
                Spacer(Modifier.height(10.dp))

                if (all.isEmpty()) {
                    Box(
                        Modifier.fillMaxWidth().weight(1f).clip(RoundedCornerShape(16.dp)).background(Card2),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("还没有配置直播平台", color = TextMain, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                } else {
                    Row(
                        Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        all.forEach { p ->
                            val loggedIn = settings.isPlatformLoggedIn(p.name)
                            FilterChip(
                                selected = selected == p.name,
                                onClick = { selected = p.name },
                                label = { Text(p.label, fontSize = 12.sp) },
                                leadingIcon = if (!loggedIn && p.name != "视频号") {
                                    { Text("•", color = Muted, fontSize = 12.sp) }
                                } else null
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))

                    if (isVh && !vhUseWeb) {
                        Box(
                            Modifier.fillMaxWidth().weight(1f).clip(RoundedCornerShape(16.dp)).background(Card2),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(24.dp)) {
                                Text(if (rpaOn) "视频号 · 评论采集中" else "视频号 · 未开启无障碍",
                                    color = TextMain, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(8.dp))
                                if (!rpaOn) {
                                    // 明确告诉用户：不开启就采不到，并给出两条可用路径
                                    Text("评论自动采集需要「快直播」的无障碍权限。",
                                        color = Muted, fontSize = 12.sp)
                                    Spacer(Modifier.height(6.dp))
                                    Text("注意：无障碍只能读取本机主微信的直播页；" +
                                        "如果直播开在「微信分身」里，请改用网页扫码登录。",
                                        color = Muted, fontSize = 11.sp)
                                    Spacer(Modifier.height(14.dp))
                                    Button(onClick = { WechatChannelsRpa.openSettings(ctx) },
                                        colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                                        Text("去开启无障碍", color = Color.White, fontSize = 12.sp)
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    OutlinedButton(onClick = {
                                        toast = "也可在 个人中心 → 平台登录 → 视频号 里扫码登录（不依赖无障碍）"
                                    }) { Text("改用网页扫码登录", fontSize = 11.sp) }
                                } else {
                                    Text("当前没有网页登录态。到平台登录里扫码成功后会自动切回网页通道。",
                                        color = Muted, fontSize = 11.sp)
                                    Spacer(Modifier.height(8.dp))
                                    Text("在微信里开播（或点下面的自动开播），服务会自动读取评论、"
                                        + "让 AI 回复并用豆包播讲。锁屏也能继续。",
                                        color = Muted, fontSize = 12.sp)
                                    Spacer(Modifier.height(14.dp))
                                    Text(rpaStatus, color = AccentDeep, fontSize = 12.sp)
                                    Spacer(Modifier.height(16.dp))
                                    Button(onClick = { WechatChannelsRpa.openWechat(ctx) },
                                        colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                                        Text("打开微信", color = Color.White, fontSize = 12.sp)
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    OutlinedButton(onClick = {
                                        if (!WechatChannelsRpa.startLive(null)) {
                                            toast = "无障碍未就绪，请检查系统设置里的授权"
                                        }
                                    }) { Text("自动开播", fontSize = 12.sp) }
                                }
                            }
                        }
                    } else if (selectedPlatform != null && !selectedLogged) {
                        // 该平台还没登录：展示登录引导，登录完成回到这里就能直接加载直播页
                        Box(
                            Modifier.fillMaxWidth().weight(1f).clip(RoundedCornerShape(16.dp)).background(Card2),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(24.dp)) {
                                Text("${selectedPlatform.label} · 未登录",
                                    color = TextMain, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(8.dp))
                                Text("在页面里登录后，直播评论会自动采集并语音播讲。",
                                    color = Muted, fontSize = 12.sp)
                                Spacer(Modifier.height(6.dp))
                                Text("登录页已内置该平台入口，登录态自动保存，无需手动操作。",
                                    color = Muted, fontSize = 11.sp)
                                Spacer(Modifier.height(14.dp))
                                Button(onClick = { onOpenLogin() },
                                    colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                                    Text("去登录 ${selectedPlatform.label}", color = Color.White, fontSize = 12.sp)
                                }
                            }
                        }
                    } else {
                        val platform = Platforms.byName(selected) ?: all.first()
                        Box(Modifier.fillMaxWidth().weight(1f).clip(RoundedCornerShape(16.dp)).background(Card2)) {
                        key(selected) {
                            AndroidView(factory = { c ->
                                PanWebView(c).apply {
                                    this.settings.javaScriptEnabled = true
                                    this.settings.domStorageEnabled = true
                                    this.settings.useWideViewPort = true
                                    this.settings.loadWithOverviewMode = true
                                    // 保留原生 zoom（视频号 viewport 依赖），手势由 PanWebView 接管
                                    this.settings.setSupportZoom(true)
                                    this.settings.builtInZoomControls = true
                                    this.settings.displayZoomControls = false
                                    // 统一桌面 UA：移动 UA 下视频号跳 mobile.html，无登录/直播入口
                                    this.settings.userAgentString =
                                        "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 " +
                                        "(KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36 TuptupComment/1.0"
                                    CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)
                                    CookieVault.restore(settings.platformCookies(platform.name), platform.liveUrl)
                                    if (platform.name == "视频号") startVhNative()
                                    webViewRef = this
                                    client.setupBridge(this)
                                    var retryCount = 0

                                    webViewClient = object : android.webkit.WebViewClient() {
                                        override fun onPageFinished(view: WebView?, u: String?) {
                                            super.onPageFinished(view, u)
                                            if (u != null) visitedUrls += u
                                            retryCount = 0
                                            CookieManager.getInstance().flush()
                                            (view as? PanWebView)?.autoFitContent()
                                            view?.evaluateJavascript(
                                                """(function(){return JSON.stringify({
                                                  url:location.href, ua:navigator.userAgent.slice(0,60),
                                                  text:(document.body&&document.body.innerText||'').slice(0,80),
                                                  sw:document.body?document.body.scrollWidth:-1,
                                                  vw:window.innerWidth})})()"""
                                            ) { d -> Log.d("LiveSheetDiag", "$u page=$d") }
                                            if (platform.name != "视频号") {
                                                client.attachWebView(this@apply, platform.selector)
                                            }
                                            view?.evaluateJavascript(CookieVault.loginProbeJs()) { r ->
                                                val anon = CookieVault.isLoggedIn(r, platform.loginUrl) == false &&
                                                    r?.contains("hasLogin\":true") == true
                                                if (anon) toast = "${platform.name} 登录态可能已过期，请在页面里重新登录"
                                            }
                                            saveCookiesIfLoggedIn(platform)
                                        }

                                        override fun doUpdateVisitedHistory(
                                            view: WebView?, u: String?, isReload: Boolean
                                        ) {
                                            super.doUpdateVisitedHistory(view, u, isReload)
                                            if (u != null) visitedUrls += u
                                        }

                                        override fun onReceivedError(
                                            view: WebView?, request: android.webkit.WebResourceRequest?,
                                            error: android.webkit.WebResourceError?
                                        ) {
                                            super.onReceivedError(view, request, error)
                                            if (request?.isForMainFrame == true && retryCount < 2) {
                                                retryCount++
                                                view?.postDelayed({ view.reload() }, 1200L * retryCount)
                                            }
                                        }
                                    }
                                    loadUrl(
                                        if (platform.liveUrl.startsWith("http")) platform.liveUrl
                                        else "about:blank"
                                    )
                                }
                            }, modifier = Modifier.fillMaxSize())
                        }
                    }
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        if (vhUseWeb) "视频号：网页登录优先 · 原生协议采集评论"
                        else if (isVh) "视频号：微信 App 无障碍兜底（登录页扫码可切回）"
                        else "桌面 UA · 自动缩到屏宽 · 单指拖动 / 双指缩放",
                        color = Muted, fontSize = 11.sp
                    )
                    Text(
                        if (vhUseWeb) "按扫码账号自动定位直播，评论采集并播讲无需保持此页在前台"
                        else if (isVh) "开播后评论自动采集并播讲，无需保持此页在前台"
                        else "请在页面里进入自己的直播间，评论会自动采集并播讲",
                        color = Muted, fontSize = 11.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    if (!android.provider.Settings.canDrawOverlays(ctx)) {
                        OutlinedButton(onClick = {
                            runCatching {
                                ctx.startActivity(
                                    Intent(
                                        android.provider.Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                        Uri.parse("package:${ctx.packageName}")
                                    ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                )
                            }
                            toast = "请允许「显示在其他应用上层」后回来"
                        }, modifier = Modifier.fillMaxWidth()) {
                            Text("开启悬浮控制窗（直播时可暂停/继续 TTS）", fontSize = 12.sp)
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = {
                            if (vhUseWeb) {
                                vm.onNewComment("自检", "这是一条自检评论，正在验证回流与播讲",
                                    System.currentTimeMillis())
                            } else if (isVh) {
                                if (!WechatChannelsRpa.isEnabled(ctx)) {
                                    // 未授权时先说清楚：自检只验证「注入→播讲」链路，
                                    // 真实评论仍采不到，避免用户误以为采集正常
                                    toast = "未开启无障碍，真实评论暂采不到；本次仅验证回流与播讲"
                                }
                                WechatChannelsRpa.selfTest()
                            } else {
                                webViewRef?.evaluateJavascript(
                                    """(function(){
                                      window.TuptupCollector && window.TuptupCollector.onComment('自检', '这是一条自检评论，正在验证回流与播讲');
                                      return 'ok';
                                    })()""", null
                                )
                            }
                            toast = "已注入自检评论"
                        }, modifier = Modifier.weight(1f)) { Text("回流自检", fontSize = 12.sp) }
                        if (isVh) {
                            OutlinedButton(onClick = {
                                vhClient.stop()
                                WechatChannelsRpa.stopLive()
                            }, modifier = Modifier.weight(1f)) { Text("关播", fontSize = 12.sp) }
                        }
                        Button(onClick = { client.disconnect(); onClose() }, modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                            Text("结束开播", color = Color.White, fontSize = 12.sp)
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                }
            }
            if (toast != null) {
                Box(Modifier.fillMaxSize().padding(bottom = 20.dp), contentAlignment = Alignment.BottomCenter) {
                    Surface(color = TextMain, shape = RoundedCornerShape(20.dp)) {
                        Text(toast!!, color = Color.White, fontSize = 13.sp, modifier = Modifier.padding(10.dp, 16.dp))
                    }
                }
            }
        }
    }
}
