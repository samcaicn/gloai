package com.tuptup.speech.ui

import android.annotation.SuppressLint
import android.util.Log
import android.webkit.CookieManager
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.platform.LocalContext
import com.tuptup.speech.live.WechatChannelsRpa
import androidx.compose.ui.window.DialogProperties
import com.tuptup.speech.data.CookieVault
import com.tuptup.speech.data.LivePlatform
import com.tuptup.speech.data.Platforms
import com.tuptup.speech.data.Settings
import com.tuptup.speech.ui.theme.*
import kotlinx.coroutines.delay
import org.json.JSONArray
import org.json.JSONObject

/** 合并登录页/直播页两份 cookie 快照，按 domain+pair 去重 */
private fun mergeCookies(vararg snapshots: String): String {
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
 * 设置 → 平台登录。登录只在内嵌 WebView 里完成；系统浏览器 Cookie 与 App 隔离，不再提供假入口。
 * 登录成功（页面跳离登录页 / 出现账号态）自动导出 Cookie 快照，不要求用户点任何按钮。
 * WebView 配置与 v177 保持一致（该版本实测页面能正常显示），不做 CSS zoom/transform hack。
 */
@SuppressLint("SetJavaScriptEnabled")
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun LoginSheet(settings: Settings, onClose: () -> Unit) {
    val ctx = LocalContext.current
    var selected by remember { mutableStateOf<String?>(null) }
    var rpaEnabled by remember { mutableStateOf(WechatChannelsRpa.isEnabled(ctx)) }
    var webView by remember { mutableStateOf<WebView?>(null) }
    var toast by remember { mutableStateOf<String?>(null) }
    var probeResult by remember { mutableStateOf("检测中…") }
    val visitedUrls = remember(selected) { mutableSetOf<String>() }
    val savedOnce = remember(selected) { mutableStateOf(false) }
    if (toast != null) LaunchedEffect(toast) { delay(1800); toast = null }

    LaunchedEffect(Unit) {
        CookieManager.getInstance().apply { setAcceptCookie(true); flush() }
    }

    // 视频号不需要网页登录：微信 App 本身已是登录态，授权无障碍即可采集。
    LaunchedEffect(Unit) {
        while (true) {
            rpaEnabled = WechatChannelsRpa.isEnabled(ctx)
            kotlinx.coroutines.delay(1500)
        }
    }
    LaunchedEffect(rpaEnabled) {
        if (selected == "视频号" && rpaEnabled) {
            settings.markPlatformLoggedIn("视频号")
            probeResult = "微信 App 已授权 · 直播评论可采集"
        }
    }

    // 桌面 UA：移动 UA 下视频号跳 mobile.html 只剩「请在电脑上登录」，无二维码。
    val desktopUa = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 " +
        "(KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"

    fun saveSnapshot(platform: LivePlatform): Boolean {
        CookieManager.getInstance().flush()
        val urls = CookieVault.urlsFor(platform.loginUrl, platform.liveUrl, visitedUrls)
        val snapshot = CookieVault.export(urls)
        val merged = mergeCookies(snapshot, settings.platformCookies(platform.name))
        if (merged.isBlank()) return false
        settings.savePlatformCookies(platform.name, merged)
        settings.markPlatformLoggedIn(platform.name)
        return true
    }

    fun checkLogin(showToast: Boolean) {
        val name = selected ?: return
        val platform = Platforms.byName(name) ?: return
        val wv = webView ?: return
        wv.evaluateJavascript(CookieVault.loginProbeJs()) { r ->
            val ok = CookieVault.isLoggedIn(r, platform.loginUrl)
            probeResult = if (ok) "已登录 · cookie 自动保存" else "未登录 / 检测不到登录态"
            if (ok && saveSnapshot(platform) && showToast && !savedOnce.value) {
                savedOnce.value = true
                toast = "${platform.name} 登录成功，登录态已自动保存"
            }
        }
    }

    fun closeSheet() {
        selected?.let { Platforms.byName(it)?.let { p -> saveSnapshot(p) } }
        onClose()
    }

    Dialog(
        onDismissRequest = { closeSheet() },
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = Bg) {
            Column(Modifier.fillMaxSize().systemBarsPadding().navigationBarsPadding().padding(horizontal = 16.dp)) {
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("平台登录", color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f))
                    IconButton(onClick = { closeSheet() }) { Icon(Icons.Default.Close, "关闭", tint = Muted) }
                }
                if (selected == "视频号") {
                    Hint("视频号走微信 App 无障碍采集，不用网页扫码登录")
                } else {
                    Hint("选平台 → 在页面里登录 → 自动识别并保存，不用点按钮")
                    Hint("桌面 UA · 自动缩到屏宽 · 单指拖动 / 双指缩放")
                }
                if (selected != null) {
                    val ago = settings.cookieSavedAt(selected!!)
                    val savedHint = if (ago > 0) {
                        val mins = (System.currentTimeMillis() - ago) / 60000
                        "登录态快照：${mins} 分钟前 · 当前检测：$probeResult"
                    } else "登录态快照：尚未保存 · 当前检测：$probeResult"
                    Hint(savedHint)
                }
                Spacer(Modifier.height(10.dp))

                FlowRow(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Platforms.ALL.forEach { p ->
                        val done = settings.isPlatformLoggedIn(p.name)
                        FilterChip(
                            selected = selected == p.name,
                            onClick = { selected = p.name },
                            leadingIcon = if (done) {
                                { Icon(Icons.Default.Check, null, tint = Success, modifier = Modifier.size(14.dp)) }
                            } else null,
                            label = { Text(p.name + if (done) " ✓" else "", fontSize = 12.sp) }
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))

                // ---- WebView：与 v177 完全一致的渲染配置 ----
                if (selected == null) {
                    Box(Modifier.fillMaxWidth().weight(1f).clip(RoundedCornerShape(16.dp)).background(Card2),
                        contentAlignment = Alignment.Center) {
                        Text("请先选一个平台", color = Muted, fontSize = 13.sp)
                    }
                } else if (selected == "视频号") {
                    Box(
                        Modifier.fillMaxWidth().weight(1f).clip(RoundedCornerShape(16.dp)).background(Card2),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(24.dp)) {
                            Text("视频号：用微信 App 登录", color = TextMain,
                                fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text("微信里已登录的账号就是直播账号。开启一次无障碍授权后，"
                                + "开播时自动抓评论、AI 回复并播讲，不需要网页扫码。",
                                color = Muted, fontSize = 12.sp)
                            Spacer(Modifier.height(18.dp))
                            Text(if (rpaEnabled) "无障碍：已开启 ✓" else "无障碍：未开启",
                                color = if (rpaEnabled) Success else AccentDeep, fontSize = 13.sp)
                            Spacer(Modifier.height(10.dp))
                            if (!rpaEnabled) {
                                Button(onClick = { WechatChannelsRpa.openSettings(ctx) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                                    Text("去开启无障碍", color = Color.White, fontSize = 12.sp)
                                }
                            } else {
                                Text("在系统设置里搜索「话术助手」即可开关", color = Muted, fontSize = 11.sp)
                            }
                            Spacer(Modifier.height(14.dp))
                            OutlinedButton(onClick = { WechatChannelsRpa.openWechat(ctx) }) {
                                Text("打开微信", fontSize = 12.sp)
                            }
                        }
                    }
                } else {
                    val platform = Platforms.byName(selected!!)!!
                    Box(Modifier.fillMaxWidth().weight(1f).clip(RoundedCornerShape(16.dp)).background(Card2)) {
                        key(selected) {
                            Box(Modifier.fillMaxSize()) {
                                AndroidView(factory = { c ->
                                    PanWebView(c).apply {
                                        this.settings.javaScriptEnabled = true
                                        this.settings.domStorageEnabled = true
                                        this.settings.useWideViewPort = true
                                        this.settings.loadWithOverviewMode = true
                                        this.settings.setSupportZoom(true)
                                        this.settings.builtInZoomControls = true
                                        this.settings.displayZoomControls = false
                                        this.isScrollbarFadingEnabled = false
                                        this.settings.userAgentString = desktopUa
                                        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)
                                        webView = this
                                        CookieVault.restore(settings.platformCookies(platform.name), platform.loginUrl)
                                        var retryCount = 0
                                        webViewClient = object : android.webkit.WebViewClient() {
                                            override fun onPageFinished(view: WebView?, u: String?) {
                                                super.onPageFinished(view, u)
                                                if (u != null) visitedUrls += u
                                                retryCount = 0
                                                CookieManager.getInstance().flush()
                                                (view as? PanWebView)?.apply {
                                                    dumpScrollMetrics(selected ?: "webview")
                                                    autoFitContent()
                                                }
                                                // 探测登录态并自动保存
                                                view?.evaluateJavascript(CookieVault.loginProbeJs()) { r ->
                                                    probeResult = if (CookieVault.isLoggedIn(r, platform.loginUrl))
                                                        "已登录 · cookie 自动保存" else "未登录 / 检测不到登录态"
                                                }
                                                checkLogin(showToast = true)
                                                // 把登录按钮滚到可见处并高亮
                                                view?.evaluateJavascript(
                                                    """(function(){
                                                      var kws=['登录','登陆','立即登录','扫码登录','登录视频号助手'];
                                                      var els=document.querySelectorAll('button,a,div,span,[role=button]');
                                                      for(var i=0;i<els.length;i++){
                                                        var e=els[i]; var t=(e.innerText||'').trim();
                                                        if(t.length>10) continue;
                                                        for(var j=0;j<kws.length;j++){
                                                          if(t.indexOf(kws[j])>=0){
                                                            try{e.scrollIntoView({block:'center'});}catch(_){}
                                                            e.style.outline='3px solid #ff6b35';
                                                            return;
                                                          }
                                                        }
                                                      }
                                                    })()""", null)
                                            }

                                            override fun onReceivedError(
                                                view: WebView?, request: WebResourceRequest?,
                                                error: android.webkit.WebResourceError?
                                            ) {
                                                super.onReceivedError(view, request, error)
                                                if (request?.isForMainFrame == true && retryCount < 2) {
                                                    retryCount++
                                                    view?.postDelayed({ view.reload() }, 1200L * retryCount)
                                                }
                                            }
                                        }
                                        loadUrl(platform.loginUrl)
                                    }
                                }, modifier = Modifier.fillMaxSize())
                            }
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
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
