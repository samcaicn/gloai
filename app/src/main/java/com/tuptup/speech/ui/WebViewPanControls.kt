package com.tuptup.speech.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.webkit.WebView

/**
 * WebView 右侧悬浮的兜底平移/缩放按钮。
 * 单指拖动已由 PanWebView 强制接管，这里再给一层显式按钮：
 * 即使某些站点把 touch 事件全拦了，也能把超宽页面拖进来。
 */
@Composable
fun WebViewPanControls(webView: WebView?, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(end = 6.dp).padding(vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        PanButton("←") { webView?.panBySafe(-160, 0) }
        PanButton("→") { webView?.panBySafe(160, 0) }
        PanButton("↑") { webView?.panBySafe(0, -160) }
        PanButton("↓") { webView?.panBySafe(0, 160) }
        PanButton("−") {
            if (webView is PanWebView) (webView as PanWebView).zoomOutCss() else webView?.zoomOut()
        }
        PanButton("+") {
            if (webView is PanWebView) (webView as PanWebView).zoomInCss() else webView?.zoomIn()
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
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.size(30.dp).padding(top = 4.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}
