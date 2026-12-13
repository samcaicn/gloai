package SVS.pdfinspector.ui

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
import android.os.Message
import android.webkit.CookieManager
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import compose.icons.TablerIcons
import compose.icons.tablericons.ChevronLeft
import SVS.pdfinspector.R
import SVS.pdfinspector.share.ShareManager

/**
 * Embedded browser for ppt.tuptup.top (PDF/PPT sharing site).
 * The site carries its own SSO login (sso-ui.js) — the WebView simply provides a
 * browser environment with cookies + DOM storage so the SDK flow works as-is.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SharingScreen(
    startUrl: String = ShareManager.HOME_URL,
    onBack: () -> Unit,
) {
    var title by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf(false) }
    var filePathCallback by remember { mutableStateOf<ValueCallback<Array<Uri>>?>(null) }

    val filePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetMultipleContents(),
    ) { uris ->
        filePathCallback?.onReceiveValue(
            if (uris.isEmpty()) null else uris.toTypedArray()
        )
        filePathCallback = null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (title.isNotBlank()) title else stringResource(R.string.share_webview_title),
                        maxLines = 1,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(TablerIcons.ChevronLeft, contentDescription = stringResource(R.string.action_back))
                    }
                },
            )
        },
    ) { inner ->
        Box(Modifier.fillMaxSize().padding(inner)) {
            AndroidView(
                factory = { ctx -> buildWebView(ctx, startUrl, onTitle = { title = it },
                    onLoading = { loading = it }, onError = { error = true },
                    onFileChosen = { cb ->
                        filePathCallback?.onReceiveValue(null)
                        filePathCallback = cb
                        filePicker.launch("*/*")
                    }) },
                modifier = Modifier.fillMaxSize(),
            )
            if (loading) {
                CircularProgressIndicator(Modifier.align(Alignment.TopCenter))
            }
            if (error) {
                Surface(
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 2.dp,
                ) {
                    Text(
                        stringResource(R.string.share_webview_error),
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
private fun buildWebView(
    ctx: Context,
    startUrl: String,
    onTitle: (String) -> Unit,
    onLoading: (Boolean) -> Unit,
    onError: () -> Unit,
    onFileChosen: (ValueCallback<Array<Uri>>) -> Unit,
): WebView = WebView(ctx).apply {
    settings.apply {
        javaScriptEnabled = true
        domStorageEnabled = true
        databaseEnabled = true
        javaScriptCanOpenWindowsAutomatically = true
        setSupportMultipleWindows(true)
        loadWithOverviewMode = true
        useWideViewPort = true
        builtInZoomControls = true
        displayZoomControls = false
        allowFileAccess = true
        cacheMode = WebSettings.LOAD_DEFAULT
        // SSO 站点会按 UA 嗅探环境（sso.js detectEnvironment）。原生 WebView 默认 UA
        // 含 "Version/4.0 ... wv" 特征，部分 SSO 风控会据此拒绝 WebView 内登录。
        // 伪装成标准 Android Chrome UA，与独立浏览器登录时一致，避免被判为受限客户端。
        userAgentString = ("Mozilla/5.0 (Linux; Android 12; Pixel 5) AppleWebKit/537.36 " +
            "(KHTML, like Gecko) Chrome/131.0.0.0 Mobile Safari/537.36")
        // 允许混合内容，避免个别 http 登录资源被拦导致登录脚本中断。
        mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
    }
    val self = this
    CookieManager.getInstance().apply {
        setAcceptCookie(true)
        // OAuth 授权码在跨域 302 链（ppt -> sso -> callback）中传递，必须放行第三方 cookie。
        setAcceptThirdPartyCookies(self, true)
        flush()
    }
    webViewClient = object : WebViewClient() {
        // 关键：授权跳转 / 回调（含自定义 scheme 的登录跳转）必须留在 WebView 栈顶加载，
        // 否则系统会外拉浏览器，登录态与 sessionStorage 留在 WebView 外，回调回不来。
        override fun shouldOverrideUrlLoading(
            view: WebView?,
            request: WebResourceRequest?,
        ): Boolean {
            val url = request?.url?.toString() ?: return false
            // http/https 一律在 WebView 内加载；非 http scheme 也交给 WebView 尝试，
            // 由外部 App（如微信）处理的场景交给系统。这里仅放行，不做拦截。
            return false
        }

        override fun onPageFinished(view: WebView?, url: String?) {
            super.onPageFinished(view, url)
            // 每次页面加载完成后 flush，确保 OAuth 状态 cookie 及时落盘。
            CookieManager.getInstance().flush()
            onLoading(false)
            view?.title?.let(onTitle)
        }
        override fun onReceivedError(
            view: WebView?,
            request: WebResourceRequest?,
            error: WebResourceError?,
        ) {
            super.onReceivedError(view, request, error)
            if (request?.isForMainFrame == true) onError()
        }
    }
    webChromeClient = object : WebChromeClient() {
        override fun onReceivedTitle(view: WebView?, title: String?) {
            super.onReceivedTitle(view, title)
            if (!title.isNullOrBlank()) onTitle(title)
        }

        // 站点 sso-ui.js 存在 target=_blank 登录/注册链接。开启了多窗口支持就必须
        // 处理 onCreateWindow：把新窗口请求指回当前 WebView，否则登录弹窗被静默丢弃。
        override fun onCreateWindow(
            view: WebView?,
            isDialog: Boolean,
            isUserGesture: Boolean,
            resultMsg: Message?,
        ): Boolean {
            val transport = resultMsg?.obj as? WebView.WebViewTransport ?: return false
            transport.webView = view
            resultMsg?.sendToTarget()
            return true
        }

        override fun onShowFileChooser(
            webView: WebView?,
            filePathCallback: ValueCallback<Array<Uri>>?,
            fileChooserParams: FileChooserParams?,
        ): Boolean {
            if (filePathCallback == null) return false
            onFileChosen(filePathCallback)
            return true
        }
    }
    loadUrl(startUrl)
}
