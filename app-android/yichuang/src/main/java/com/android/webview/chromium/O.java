package com.android.webview.chromium;

import WV.C1323k00;
import android.os.Handler;
import android.os.Message;
import android.webkit.WebView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class O extends Handler {
    public final /* synthetic */ C1323k00 a;

    public O(C1323k00 c1323k00) {
        this.a = c1323k00;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 100) {
            WebView webView = ((WebView.WebViewTransport) message.obj).getWebView();
            WebView webView2 = this.a.e;
            if (webView != webView2) {
                if (webView != null && webView.copyBackForwardList().getSize() != 0) {
                    throw new IllegalArgumentException("New WebView for popup window must not have been  previously navigated.");
                }
                WebViewChromium.b(webView2, webView);
                return;
            }
            throw new IllegalArgumentException("Parent WebView cannot host its own popup window. Please use WebSettings.setSupportMultipleWindows(false)");
        }
        throw new IllegalStateException();
    }
}
