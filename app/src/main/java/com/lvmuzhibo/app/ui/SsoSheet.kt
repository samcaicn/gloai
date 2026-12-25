package com.lvmuzhibo.app.ui

import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.viewinterop.AndroidView

/**
 * SSO 登录 / 支付页：App 内 WebView，登录会话（sso_sess）留在同域 cookie，
 * 登录回调 deep link lvmuzhibo://callback?code=... 在 shouldOverrideUrlLoading 里截获。
 */
@Composable
fun SsoWebViewSheet(
    url: String,
    onClose: () -> Unit,
    onCode: (String) -> Unit,
) {
    Dialog(onDismissRequest = onClose) {
        Surface(shape = RoundedCornerShape(16.dp), color = Color.White) {
            Box(Modifier.fillMaxWidth().height(620.dp)) {
                AndroidView(
                    modifier = Modifier.fillMaxWidth().height(620.dp),
                    factory = { ctx ->
                        WebView(ctx).apply {
                            settings.javaScriptEnabled = true
                            settings.domStorageEnabled = true
                            webViewClient = object : WebViewClient() {
                                override fun shouldOverrideUrlLoading(
                                    view: WebView?,
                                    request: android.webkit.WebResourceRequest?
                                ): Boolean {
                                    val u = request?.url ?: return false
                                    if (u.scheme == "lvmuzhibo") {
                                        u.getQueryParameter("code")?.let(onCode)
                                        return true
                                    }
                                    return false
                                }
                            }
                            loadUrl(url)
                        }
                    }
                )
                IconButton(onClick = onClose, modifier = Modifier.align(Alignment.TopEnd)) {
                    Icon(Icons.Default.Close, contentDescription = "关闭", tint = Color(0xFF333333))
                }
            }
        }
    }
}
