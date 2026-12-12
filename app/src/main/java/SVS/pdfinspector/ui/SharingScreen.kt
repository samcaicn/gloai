package SVS.pdfinspector.ui

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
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
        userAgentString = "$userAgentString PDFEdit/1.0"
    }
    val self = this
    CookieManager.getInstance().apply {
        setAcceptCookie(true)
        setAcceptThirdPartyCookies(self, true)
    }
    webViewClient = object : WebViewClient() {
        override fun onPageFinished(view: WebView?, url: String?) {
            super.onPageFinished(view, url)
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
