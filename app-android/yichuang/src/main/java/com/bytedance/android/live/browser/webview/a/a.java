package com.bytedance.android.live.browser.webview.a;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.android.live.browser.debug.HybridInfo;
import com.bytedance.android.live.browser.security.SecurityHelper;
import com.bytedance.ies.web.a.c;

/* compiled from: IESWebViewClientDelegate.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends c {

    /* renamed from: a, reason: collision with root package name */
    private WebViewClient f3151a;

    public a(WebViewClient webViewClient) {
        this.f3151a = webViewClient;
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        SecurityHelper.a(webView, str);
        super.onPageStarted(webView, str, bitmap);
        HybridInfo.b();
        WebViewClient webViewClient = this.f3151a;
        if (webViewClient != null) {
            webViewClient.onPageStarted(webView, str, bitmap);
        }
    }

    public void onPageFinished(WebView webView, String str) {
        WebViewClient webViewClient = this.f3151a;
        if (webViewClient != null) {
            webViewClient.onPageFinished(webView, str);
        }
        HybridInfo.c();
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        WebViewClient webViewClient = this.f3151a;
        if (webViewClient != null) {
            webViewClient.onReceivedError(webView, i, str, str2);
        }
        HybridInfo.a(i, str);
    }
}
