package com.tuptup.speech.ui

import android.webkit.WebView
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * WebView 顶部悬浮的兜底平移/缩放按钮，横向一排保证 6 个都可见。
 * 单指拖动已由 PanWebView 接管；这里给站点拦截 touch 时一个显式入口。
 */
@Composable
fun WebViewPanControls(webView: WebView?, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.padding(start = 6.dp, top = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        PanButton("←") { webView?.panBySafe(-160, 0) }
        PanButton("→") { webView?.panBySafe(160, 0) }
        PanButton("↑") { webView?.panBySafe(0, -160) }
        PanButton("↓") { webView?.panBySafe(0, 160) }
        PanButton("−") {
            if (webView is PanWebView) webView.zoomOutCss() else webView?.zoomOut()
        }
        PanButton("+") {
            if (webView is PanWebView) webView.zoomInCss() else webView?.zoomIn()
        }
    }
}

private fun WebView.panBySafe(dx: Int, dy: Int) {
    if (this is PanWebView) panBy(dx, dy) else scrollBy(dx, dy)
}

@Composable
private fun PanButton(label: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = Color(0x99000000),
        shadowElevation = 2.dp
    ) {
        Text(
            label,
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.size(26.dp)
        )
    }
}
