package com.tuptup.speech.ui

import android.annotation.SuppressLint
import android.util.Log
import android.webkit.CookieManager
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.platform.LocalDensity
import com.tuptup.speech.live.WechatChannelsRpa
import androidx.compose.ui.window.DialogProperties
import com.tuptup.speech.data.CookieVault
import com.tuptup.speech.data.LivePlatform
import com.tuptup.speech.data.Platforms
import com.tuptup.speech.data.Settings
import com.tuptup.speech.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject

/** 平台卡片 Logo 底色（原型平台矩阵） */
private fun platformTint(name: String): Color = when {
    name.contains("视频号") -> Color(0xFF16A34A)
    name.contains("抖音") -> Color(0xFF181A1F)
    name.contains("快手") -> Color(0xFFFF6B2C)
    name.contains("B站") -> Color(0xFFFF6699)
    name.contains("淘宝") -> Color(0xFFFF6A00)
    name.contains("小红书") -> Color(0xFFFF2E4D)
    name.contains("拼多多") -> Color(0xFFE22E1F)
    name.contains("京东") -> Color(0xFFE1251B)
    else -> Accent
}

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
fun LoginSheet(settings: Settings, initial: String? = null, onClose: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    // 直播平台页点某个平台进来时直接预选该平台（原版 LivePlatformScreen 点击即进该平台登录）。
    var selected by remember { mutableStateOf<String?>(initial) }
    var rpaEnabled by remember { mutableStateOf(WechatChannelsRpa.isEnabled(ctx)) }
    var webView by remember { mutableStateOf<WebView?>(null) }
    var toast by remember { mutableStateOf<String?>(null) }
    var probeResult by remember { mutableStateOf("检测中…") }
    var showRpaFallback by remember(selected) { mutableStateOf(false) }
    val visitedUrls = remember(selected) { mutableSetOf<String>() }
    val savedOnce = remember(selected) { mutableStateOf(false) }
    /** 主文档连续加载失败：在 WebView 中央盖一个「重新加载」按钮，不再白屏 */
    var loadFailed by remember(selected) { mutableStateOf(false) }
    if (toast != null) LaunchedEffect(toast) { delay(1800); toast = null }

    LaunchedEffect(Unit) {
        CookieManager.getInstance().apply { setAcceptCookie(true); flush() }
    }

    // 视频号优先走内嵌 WebView 扫码登录；无障碍只在用户主动点兜底时启用，
    // 不因为「服务已授权」就自动标记登录，否则开播页会误判成网页登录态。
    LaunchedEffect(Unit) {
        while (true) {
            rpaEnabled = WechatChannelsRpa.isEnabled(ctx)
            kotlinx.coroutines.delay(1500)
        }
    }

    // 桌面 UA：移动 UA 下视频号跳 mobile.html 只剩「请在电脑上登录」，无二维码。
    val desktopUa = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 " +
        "(KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"

    fun saveSnapshot(platform: LivePlatform): Boolean {
        CookieManager.getInstance().flush()
        val urls = CookieVault.urlsFor(platform.loginUrl, platform.liveUrl, visitedUrls)
        val snapshot = CookieVault.export(urls)
        // 新快照为空 = 这次根本没拿到凭证。绝不能拿历史遗留的旧数据充数，否则会误报「已登录」。
        if (snapshot.isBlank()) {
            android.util.Log.w("LoginSheet", "saveSnapshot(${platform.name}) 新快照为空，放弃保存")
            return false
        }
        val merged = mergeCookies(snapshot, settings.platformCookies(platform.name))
        if (merged.isBlank()) return false
        settings.savePlatformCookies(platform.name, merged)
        settings.markPlatformLoggedIn(platform.name)
        // 网页登录成功即夺回优先级，退出无障碍兜底模式
        if (platform.name == "视频号") settings.vhUseRpaFallback = false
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
                // 只提示不自动关闭：是否登出由用户在浮动条上亲自确认，避免误判把登录页关掉
                toast = "${platform.name} 登录态已保存 · 点下方「保存并返回」"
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
            Column(Modifier.fillMaxSize().statusBarsPadding()
                // Dialog 窗口导航栏 inset 不可靠（ColorOS 报 0），用 Activity 真实值兜底
                .padding(bottom = dialogNavBarBottom(ctx, LocalDensity.current))
                .padding(horizontal = 16.dp)) {
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("平台登录", color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f))
                    IconButton(onClick = { closeSheet() }) { Icon(Icons.Default.Close, "关闭", tint = Muted) }
                }
                if (selected == "视频号") {
                    Hint("视频号优先在上方网页扫码登录；登不上再用无障碍兜底")
                } else {
                    Hint("选平台 → 在页面里登录 → 自动识别并保存，不用点按钮")
                }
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
                    maxItemsInEachRow = 2,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Platforms.ALL.forEach { p ->
                        val done = settings.isPlatformLoggedIn(p.name)
                        val rpaFallback = p.name == "视频号" && rpaEnabled
                        val sel = selected == p.name
                        Surface(
                            color = if (sel) AccentSoft else Card,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.weight(1f).clip(RoundedCornerShape(16.dp))
                                .clickable { selected = p.name },
                            tonalElevation = 1.dp
                        ) {
                            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Surface(color = platformTint(p.name), shape = RoundedCornerShape(12.dp)) {
                                    Text(p.name.take(1), color = Color.White, fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp))
                                }
                                Spacer(Modifier.width(10.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(p.name, color = TextMain, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                    Spacer(Modifier.height(3.dp))
                                    val state = when {
                                        done -> "已登录"
                                        rpaFallback -> "可无障碍兜底"
                                        else -> "未登录"
                                    }
                                    val stateColor = when {
                                        done -> Success
                                        rpaFallback -> AiPurple
                                        else -> Ink3
                                    }
                                    Text(state, color = stateColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                                if (done) Icon(Icons.Default.Check, null, tint = Success,
                                    modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))

                // ---- WebView：与 v177 完全一致的渲染配置 ----
                if (selected == null) {
                    Box(Modifier.fillMaxWidth().weight(1f).clip(RoundedCornerShape(16.dp)).background(Card2),
                        contentAlignment = Alignment.Center) {
                        Text("请先选一个平台", color = Muted, fontSize = 13.sp)
                    }
                } else {
                    val platform = Platforms.byName(selected!!)!!
                    Column(Modifier.fillMaxWidth().weight(1f)) {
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
                                        var retryClicked = false
                                        // 诊断桥：容器页/顶层页都可用 AndroidDiag.log(...) 把内部状态打到 Logcat
                                        addJavascriptInterface(object {
                                            @android.webkit.JavascriptInterface
                                            fun log(s: String) {
                                                android.util.Log.d("IframeDiag", s)
                                            }
                                        }, "AndroidDiag")
                                        webChromeClient = object : android.webkit.WebChromeClient() {
                                            override fun onConsoleMessage(m: android.webkit.ConsoleMessage?): Boolean {
                                                android.util.Log.d("IframeDiag", "console " + m?.message())
                                                return true
                                            }
                                        }
                                        webViewClient = object : android.webkit.WebViewClient() {
                                            override fun onPageStarted(
                                                view: WebView?, u: String?,
                                                favicon: android.graphics.Bitmap?
                                            ) {
                                                super.onPageStarted(view, u, favicon)
                                                android.util.Log.d("PanWebViewDiag", "页面开始 $u")
                                            }

                                            override fun shouldOverrideUrlLoading(
                                                view: WebView?, request: WebResourceRequest?
                                            ): Boolean {
                                                val u = request?.url?.toString() ?: ""
                                                android.util.Log.d("PanWebViewDiag", "URL跳转 $u")
                                                // 视频号：qrconnect 扫码确认后 302 到 oauth-callback.html?code=…，
                                                // 这里拦下 code（顶层没有宿主页面消费它），改在 channels 同源上下文里换登录态。
                                                if (platform.interceptOauth && u.contains("oauth-callback.html")) {
                                                    val code = Regex("[?&]code=([^&]+)").find(u)?.groupValues?.get(1)
                                                    if (!code.isNullOrBlank()) {
                                                        android.util.Log.d("IframeDiag", "OAUTH_CODE $code")
                                                        toast = "已收到授权码，正在换取登录态…"
                                                        // 先到 channels 同源页（会跳 login.html，但 origin 正确），再同源自调 auth_with_oauth
                                                        view?.loadUrl(platform.liveUrl)
                                                        view?.postDelayed({
                                                            view.evaluateJavascript(
                                                                "(function(){fetch('/cgi-bin/mmfinderassistant-bin/auth/auth_with_oauth'," +
                                                                    "{method:'POST',credentials:'include',headers:{'Content-Type':'application/json'}," +
                                                                    "body:JSON.stringify({oauthCode:'" + code + "'})})" +
                                                                    ".then(function(r){return r.text()}).then(function(t){AndroidDiag.log('OAUTH '+t.slice(0,400))})" +
                                                                    ".catch(function(x){AndroidDiag.log('OAUTH_ERR '+x.message)})})()", null)
                                                        }, 1500L)
                                                        return true
                                                    }
                                                }
                                                return false
                                            }

                                            override fun onPageFinished(view: WebView?, u: String?) {
                                                super.onPageFinished(view, u)
                                                if (u != null) visitedUrls += u
                                                retryCount = 0
                                                loadFailed = false
                                                CookieManager.getInstance().flush()
                                                (view as? PanWebView)?.apply {
                                                    dumpScrollMetrics(selected ?: "webview")
                                                    autoFitContent()
                                                }
                                                if (platform.autoClickRetry && !retryClicked) {
                                                    // 只点一次：反复点会让 login.html 不停重载，二维码刚出来就被冲掉
                                                    retryClicked = true
                                                    // login.html 探测 PC 微信端口失败会显示「加载失败，点击重试」，
                                                    // 点它才会切到内嵌 qrconnect 出码；同时挂上 auth_with_oauth 的观测钩子。
                                                    view?.evaluateJavascript(
                                                        "(function(){" +
                                                            "window.addEventListener('message',function(e){var m=e.data||{};" +
                                                            "if(m.type==='wx-oauth-code')AndroidDiag.log('OAUTH_CODE_MSG '+String(m.code).slice(0,40))},!0);" +
                                                            "var of=window.fetch;window.fetch=function(){var a=arguments;return of.apply(this,a).then(function(r){" +
                                                            "try{if((''+a[0]).indexOf('auth_with_oauth')>=0)r.clone().text().then(function(t){AndroidDiag.log('AUTH_RESP '+t.slice(0,300))})}catch(x){}return r})};" +
                                                            "var os=XMLHttpRequest.prototype.send,oo=XMLHttpRequest.prototype.open;" +
                                                            "XMLHttpRequest.prototype.open=function(m,u){this.__u=u;return oo.apply(this,arguments)};" +
                                                            "XMLHttpRequest.prototype.send=function(){var x=this;x.addEventListener('load',function(){" +
                                                            "try{if((''+x.__u).indexOf('auth_with_oauth')>=0)AndroidDiag.log('AUTH_RESP '+String(x.responseText).slice(0,300))}catch(y){}});return os.apply(this,arguments)};" +
                                                            "var els=document.querySelectorAll('div,span,button,a');for(var i=0;i<els.length;i++){" +
                                                            "var t=(els[i].innerText||'').trim();if(t.indexOf('重试')>=0&&t.length<12){try{els[i].click()}catch(e){};break;}}" +
                                                            "})()", null)
                                                }
                                                // 探测登录态并自动保存
                                                view?.evaluateJavascript(CookieVault.loginProbeJs()) { r ->
                                                    probeResult = if (CookieVault.isLoggedIn(r, platform.loginUrl))
                                                        "已登录 · cookie 自动保存" else "未登录 / 检测不到登录态"
                                                }
                                                // 诊断：SPA 若 JS 没跑起来 #app 会是空壳，直接读 URL + body 文本 + DOM 节点数
                                                view?.evaluateJavascript(
                                                    "(function(){var b=document.body||document.documentElement;" +
                                                    "return JSON.stringify({u:location.href,n:(b?b.getElementsByTagName('*').length:-1)," +
                                                    "t:((b&&b.innerText)?b.innerText:'').slice(0,200)})})()"
                                                ) { r -> android.util.Log.d("PanWebViewDiag", "页面内容 $selected $r") }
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
                                                android.util.Log.d("PanWebViewDiag",
                                                    "资源错误 main=${request?.isForMainFrame} url=${request?.url} code=${error?.errorCode} desc=${error?.description}")
                                                if (request?.isForMainFrame == true) {
                                                    if (retryCount < 2) {
                                                        retryCount++
                                                        view?.postDelayed({ view.reload() }, 1200L * retryCount)
                                                    } else {
                                                        // 三次都失败必须让用户看到，否则一直白屏不知道发生了什么
                                                        loadFailed = true
                                                        toast = "登录页加载失败，请检查网络后重新加载"
                                                    }
                                                }
                                            }

                                            override fun onReceivedHttpError(
                                                view: WebView?, request: WebResourceRequest?,
                                                error: android.webkit.WebResourceResponse?
                                            ) {
                                                super.onReceivedHttpError(view, request, error)
                                                android.util.Log.d("PanWebViewDiag",
                                                    "HTTP错误 main=${request?.isForMainFrame} url=${request?.url} status=${error?.statusCode}")
                                            }
                                        }
                                        if (platform.embedIframe) {
                                            // 同源容器 + iframe 嵌入：让必须在 iframe 环境里才能完成登录的站点（视频号助手）
                                            // 自己跑完「取 token→展示二维码→轮询→换登录态」，全程真实网页，Cookie 落在本域可直接导出。
                                            val diagJs =
                                                "function d(s){try{if(window.AndroidDiag)window.AndroidDiag.log(s);else console.log(s)}catch(e){}}" +
                                                "window.addEventListener('message',function(e){" +
                                                "var m=e.data||{};d('MSG '+e.origin+' '+JSON.stringify(m).slice(0,200));" +
                                                "if(m.type==='wx-oauth-code'&&m.code){" +
                                                "fetch('/cgi-bin/mmfinderassistant-bin/auth/auth_with_oauth',{" +
                                                "method:'POST',credentials:'include',headers:{'Content-Type':'application/json'}," +
                                                "body:JSON.stringify({oauthCode:m.code})}).then(function(r){return r.text()}).then(function(t){d('OAUTH '+t.slice(0,300))}).catch(function(x){d('OAUTH_ERR '+x.message)})}}" +
                                                ",!0);" +
                                                "setInterval(function(){try{var f=document.querySelector('iframe');if(!f)return;" +
                                                "var h='';try{h=f.contentWindow.location.href}catch(x){};" +
                                                "var t='';try{var b=f.contentDocument&&f.contentDocument.body;if(b)t=(b.innerText||'').slice(0,160)}catch(x){};" +
                                                "d('IFRAME '+h+' | '+t)}catch(e){}},2000);"
                                            val html = ("<!doctype html><html><head>" +
                                                "<meta name=\"viewport\" content=\"width=device-width,initial-scale=1,maximum-scale=1\">" +
                                                "<style>html,body{margin:0;padding:0;height:100%;overflow:hidden;background:#ffe0e0}" +
                                                "iframe{width:100%;height:100%;border:0;display:block;background:#e0f0ff}</style></head>" +
                                                "<body><iframe src=\"" + platform.loginUrl + "\"></iframe>" +
                                                "<script>" + diagJs + "</script></body></html>")
                                            loadDataWithBaseURL(
                                                "https://channels.weixin.qq.com/", html,
                                                "text/html", "utf-8", null
                                            )
                                        } else {
                                            // 该平台没有固定登录页（如「平台直播通用版」：URL 为 null，
                                            // 需在开播设置里手填直播链接）→ 给出说明，不加载无效地址
                                            if (platform.loginUrl.startsWith("http")) {
                                                loadUrl(platform.loginUrl)
                                            } else {
                                                loadDataWithBaseURL(
                                                    "about:blank",
                                                    "<html><body style='font:14px sans-serif;padding:24px;color:#333'>" +
                                                        "<b>${platform.label}</b><br><br>" +
                                                        "该平台没有固定登录页，请在「开播设置」里填写你的直播链接后开播，" +
                                                        "评论会自动采集并语音播讲。</body></html>",
                                                    "text/html", "utf-8", null
                                                )
                                            }
                                        }
                                    }
                                }, modifier = Modifier.fillMaxSize())
                                // 主文档重试 3 次仍失败时，盖住白屏给出重试入口
                                if (loadFailed) {
                                    Surface(
                                        color = Card, shape = RoundedCornerShape(14.dp),
                                        tonalElevation = 2.dp,
                                        modifier = Modifier.align(Alignment.Center)
                                            .clickable { webView?.reload(); loadFailed = false }
                                    ) {
                                        Text("重新加载登录页", color = AccentDeep, fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp))
                                    }
                                }
                                // 登录完成确认条：扫码/网页登录成功后由用户亲自点一下保存并返回。
                                // 不做成自动关闭——探测可能误判（例如授权页自带会话 cookie），自动关会丢登录态。
                                Surface(
                                    color = AccentDeep, shape = RoundedCornerShape(22.dp),
                                    shadowElevation = 8.dp,
                                    modifier = Modifier.align(Alignment.BottomCenter)
                                        .padding(bottom = 16.dp)
                                        .clickable {
                                            val p = Platforms.byName(selected ?: "") ?: return@clickable
                                            if (saveSnapshot(p)) {
                                                toast = "${p.name} 登录态已保存，正在返回…"
                                                scope.launch { delay(900); onClose() }
                                            } else {
                                                toast = "还没拿到登录凭证，请先在网页里完成登录"
                                            }
                                        }
                                ) {
                                    Row(Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Check, null, tint = Color.White,
                                            modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(8.dp))
                                        Text("我已完成登录 · 保存并返回", color = Color.White,
                                            fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                    if (selected == "视频号") {
                        Spacer(Modifier.height(8.dp))
                        Surface(
                            color = Card, shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().clickable { showRpaFallback = !showRpaFallback }
                        ) {
                            Column(Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("网页登不上？用无障碍兜底", color = TextMain,
                                        fontSize = 12.sp, fontWeight = FontWeight.Bold,
                                        modifier = Modifier.weight(1f))
                                    Text(if (showRpaFallback) "收起" else "展开", color = Muted, fontSize = 11.sp)
                                }
                                if (showRpaFallback) {
                                    Spacer(Modifier.height(8.dp))
                                    Text(
                                        "无障碍：${if (rpaEnabled) "已开启 ✓" else "未开启"} · 微信 App 里开播后自动读评论",
                                        color = if (rpaEnabled) Success else Muted, fontSize = 11.sp)
                                    Spacer(Modifier.height(8.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        OutlinedButton(onClick = {
                                            if (rpaEnabled) {
                                                settings.vhUseRpaFallback = true
                                                toast = "已切到无障碍兜底，扫码登录后会自动切回"
                                            } else {
                                                WechatChannelsRpa.openSettings(ctx)
                                                toast = "请在系统设置里开启「快直播」无障碍"
                                            }
                                        }, modifier = Modifier.weight(1f)) {
                                            Text(if (rpaEnabled) "切到无障碍兜底" else "去开启无障碍", fontSize = 11.sp)
                                        }
                                        OutlinedButton(onClick = { WechatChannelsRpa.openWechat(ctx) },
                                            modifier = Modifier.weight(1f)) {
                                            Text("打开微信", fontSize = 11.sp)
                                        }
                                    }
                                }
                            }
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
