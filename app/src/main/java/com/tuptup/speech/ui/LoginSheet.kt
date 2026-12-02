package com.tuptup.speech.ui

import android.annotation.SuppressLint
import android.util.Log
import android.webkit.CookieManager
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import java.io.ByteArrayInputStream
import java.net.HttpURLConnection
import java.net.URL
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
 * 设置 → 平台登录。
 *
 * 只做一件事：让用户在**内嵌 WebView**里登录。系统浏览器 Cookie 与 App 完全隔离，
 * 不再提供「系统浏览器打开」这种抓不到 Cookie 的假入口。
 * 登录成功（页面跳走 / 出现账号态）后自动导出 Cookie 快照，不需要用户点任何按钮。
 */
@SuppressLint("SetJavaScriptEnabled")
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun LoginSheet(settings: Settings, onClose: () -> Unit) {
    var selected by remember { mutableStateOf<String?>(null) }
    var webView by remember { mutableStateOf<WebView?>(null) }
    var toast by remember { mutableStateOf<String?>(null) }
    var probeResult by remember { mutableStateOf("等待页面加载…") }
    val visitedUrls = remember(selected) { mutableSetOf<String>() }
    val savedOnce = remember(selected) { mutableStateOf(false) }

    if (toast != null) LaunchedEffect(toast) { delay(1800); toast = null }

    LaunchedEffect(Unit) { CookieManager.getInstance().apply { setAcceptCookie(true); flush() } }

    // 全平台统一桌面 UA。实测：移动 UA 下视频号直接跳 mobile.html，只显示
    // 「请在电脑上前往…登录」，连二维码都没有；系统浏览器能看到二维码正是桌面版页面。
    val desktopUa = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 " +
        "(KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"

    fun saveSnapshot(platform: LivePlatform): Boolean {
        val wv = webView ?: return false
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

    // 不再每 2 秒轮询探测：视频号这类重页面被反复 evaluateJavascript
    // （尤其原先要序列化整个 outerHTML）会拖死渲染线程导致白屏。
    // 登录成功必然伴随页面跳转（扫码后进 /platform/），onPageFinished 足够捕获。

    Dialog(
        onDismissRequest = { closeSheet() },
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = Bg) {
            Column(
                Modifier.fillMaxSize().systemBarsPadding().navigationBarsPadding().padding(horizontal = 16.dp)
            ) {
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("平台登录", color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f))
                    IconButton(onClick = { closeSheet() }) { Icon(Icons.Default.Close, "关闭", tint = Muted) }
                }
                Hint("选平台 → 在页面里登录 → 自动识别并保存，不用点按钮")
                Hint("桌面 UA · 自动缩到屏宽 · 单指拖动 / 双指缩放")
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

                if (selected == null) {
                    Box(
                        Modifier.fillMaxWidth().weight(1f).clip(RoundedCornerShape(16.dp)).background(Card2),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("请先选一个平台", color = Muted, fontSize = 13.sp)
                    }
                } else {
                    val platform = Platforms.byName(selected!!)!!
                    Box(
                        Modifier.fillMaxWidth().weight(1f).clip(RoundedCornerShape(16.dp)).background(Card2)
                    ) {
                        key(selected) {
                            AndroidView(factory = { c ->
                                PanWebView(c).apply {
                                    this.settings.javaScriptEnabled = true
                                    this.settings.domStorageEnabled = true
                                    this.settings.useWideViewPort = true
                                    this.settings.loadWithOverviewMode = true
                                    // 保留 WebView 原生 zoom 支持：视频号页面的 viewport 依赖它，
                                    // 关掉会导致整页白屏。不显示原生按钮，手势由 PanWebView 接管。
                                    this.settings.setSupportZoom(true)
                                    this.settings.builtInZoomControls = true
                                    this.settings.displayZoomControls = false
                                    this.settings.userAgentString = desktopUa
                                    // 视频号二维码是 iframe（login-iframe）+ postMessage 通信，
                                    // 需要完整浏览器环境：第三方 cookie、DOM storage、允许内容访问。
                                    if (android.os.Build.VERSION.SDK_INT >= 21) {
                                        this.settings.mixedContentMode = android.webkit.WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                                    }
                                    this.settings.setAllowContentAccess(true)
                                    this.settings.setAllowFileAccess(true)
                                    this.settings.loadsImagesAutomatically = true
                                    CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)
                                    // 空 WebChromeClient：激活 iframe 的 postMessage / ready 回调
                                    webChromeClient = object : android.webkit.WebChromeClient() {}
                                    webView = this
                                    // 视频号：对 body 加 CSS zoom/transform 会让整页不绘制（DOM 有内容
                                    // 但像素全白）。改用 WebView 原生缩放（zoomBy），手势走原生容器滚动。
                                    if (platform.name == "视频号") this.cssPanEnabled = false

                                    CookieVault.restore(settings.platformCookies(platform.name), platform.loginUrl)
                                    var retryCount = 0

                                    webViewClient = object : android.webkit.WebViewClient() {
                                        /**
                                         * 视频号根治：页面 <meta viewport width=device-width> 把布局视口锁成 328px，
                                         * 而桌面 CSS min-width=1096px → 二维码 iframe 被挤成 0x0 画不出来。
                                         * 在网络层把主文档 HTML 的 viewport 改成固定宽 1200，WebView 从第一帧
                                         * 就按 1200px 布局，iframe 尺寸正常；再靠 loadWithOverviewMode 原生
                                         * 缩放到屏宽（内核级缩放，无 CSS zoom/transform 的合成 bug）。
                                         */
                                        override fun shouldInterceptRequest(
                                            view: WebView?, request: WebResourceRequest?
                                        ): WebResourceResponse? {
                                            if (platform.name != "视频号") return null
                                            val req = request ?: return null
                                            val url = req.url
                                            if (!req.isForMainFrame || url.host != "channels.weixin.qq.com" ||
                                                url.path != "/login.html") return null
                                            return try {
                                                val conn = URL(url.toString()).openConnection() as HttpURLConnection
                                                conn.connectTimeout = 15000
                                                conn.readTimeout = 15000
                                                conn.requestMethod = "GET"
                                                conn.setRequestProperty("User-Agent", desktopUa)
                                                conn.setRequestProperty("Accept-Language", "zh-CN,zh;q=0.9")
                                                val ck = CookieManager.getInstance().getCookie(url.toString())
                                                if (!ck.isNullOrBlank()) conn.setRequestProperty("Cookie", ck)
                                                val raw = conn.inputStream.use { it.readBytes() }
                                                val html = String(raw, Charsets.UTF_8)
                                                    .replace("width=device-width,initial-scale=1.0",
                                                        "width=1200,initial-scale=1")
                                                Log.d("LoginSheetDiag", "intercept patched viewport, len=${html.length}")
                                                WebResourceResponse("text/html", "UTF-8",
                                                    ByteArrayInputStream(html.toByteArray(Charsets.UTF_8)))
                                            } catch (e: Exception) {
                                                Log.d("LoginSheetDiag", "intercept failed: ${e.message}")
                                                null // 失败则让 WebView 正常加载
                                            }
                                        }

                                        override fun onPageFinished(view: WebView?, u: String?) {
                                            super.onPageFinished(view, u)
                                            if (u != null) visitedUrls += u
                                            retryCount = 0
                                            CookieManager.getInstance().flush()
                                            // v177 能显示视频号的关键：dumpScrollMetrics 内部会
                                            // window.scrollTo(400,0) 再滚回，强制 WebView 合成图层。
                                            // 少了这一步 DOM 有内容但像素全空白。
                                            (view as? PanWebView)?.apply {
                                                dumpScrollMetrics(selected ?: "webview")
                                                // 视频号：不做任何缩放（CSS zoom/transform/View scale 都会让
                                                // 二维码 iframe 合成失败）。页面按 1200px 原生布局，
                                                // cssPanEnabled=false 已关掉 transform，靠原生滚动拖动看二维码。
                                                if (platform.name == "视频号") ensureQrcodeIframeSize()
                                                else autoFitContent()
                                            }
                                            // 关键：Vue 站点在 WebView 里常因未触发 layout 而白屏。
                                            // v177 就是靠这段「找登录按钮 → scrollIntoView + outline」
                                            // 强制重绘才正常显示；v181 删掉后视频号整页空白。
                                            view?.evaluateJavascript(
                                                """(function(){
                                                  var kws=['登录','登陆','立即登录','扫码登录','登录视频号助手'];
                                                  var els=document.querySelectorAll('button,a,div,span,[role=button]');
                                                  var hit=null;
                                                  for(var i=0;i<els.length;i++){
                                                    var e=els[i]; var t=(e.innerText||'').trim();
                                                    if(t.length>10) continue;
                                                    for(var j=0;j<kws.length;j++){
                                                      if(t.indexOf(kws[j])>=0){ hit=e; break; }
                                                    }
                                                    if(hit) break;
                                                  }
                                                  if(hit){
                                                    // 不 scrollIntoView：视频号页面会把 hero 滚出视口导致二维码区域空白。
                                                    // 直接回顶部，hero 主体（含二维码 iframe）就在最上方。
                                                    try{window.scrollTo(0,0);}catch(_){}
                                                    hit.style.outline='3px solid #ff6b35';
                                                  }
                                                  // 只读诊断：二维码/img/canvas 元素的位置和尺寸
                                                  var media=[];
                                                  var imgs=document.querySelectorAll('img,canvas');
                                                  for(var k=0;k<imgs.length && k<12;k++){
                                                    var m=imgs[k]; var r=m.getBoundingClientRect();
                                                    media.push((m.tagName||'')+':'+(m.className||'').toString().slice(0,20)+
                                                      '@'+Math.round(r.left)+','+Math.round(r.top)+
                                                      ' '+Math.round(r.width)+'x'+Math.round(r.height));
                                                  }
                                                  var frames=[];
                                                  var fs=document.querySelectorAll('iframe');
                                                  for(var f=0;f<fs.length && f<8;f++){
                                                    var fr=fs[f]; var rr=fr.getBoundingClientRect();
                                                    frames.push((fr.src||'').slice(-60)+' '+Math.round(rr.width)+'x'+Math.round(rr.height));
                                                  }
                                                  var txt=(document.body&&document.body.innerText||'').replace(/\s+/g,' ').slice(0,220);
                                                  // 视频号登录组件偶发「加载失败」，自动点一次重试
                                                  var retried=false;
                                                  if (document.body && document.body.innerText.indexOf('加载失败')>=0) {
                                                    var r=document.querySelectorAll('button,a,div,span');
                                                    for(var q=0;q<r.length;q++){
                                                      var rt=(r[q].innerText||'').trim();
                                                      if(rt.indexOf('重试')>=0 && rt.length<12){
                                                        try{r[q].click(); retried=true;}catch(_){}
                                                        break;
                                                      }
                                                    }
                                                  }
                                                  return JSON.stringify({hit:hit?hit.innerText:null,
                                                    media:media, frames:frames, text:txt, retried:retried});
                                                })()"""
                                            ) { d -> Log.d("LoginSheetDiag", "$u dom=$d") }
                                            checkLogin(showToast = true)
                                        }

                                        override fun doUpdateVisitedHistory(view: WebView?, u: String?, isReload: Boolean) {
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

                                    loadUrl(platform.loginUrl)
                                }
                            }, modifier = Modifier.fillMaxSize())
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
