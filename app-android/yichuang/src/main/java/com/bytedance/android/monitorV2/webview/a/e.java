package com.bytedance.android.monitorV2.webview.a;

import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;

/* compiled from: IWebviewLifeCycle.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface e {
    void a(WebView webView, int i);

    void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError);

    void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);

    void a(WebView webView, String str);

    void b(WebView webView);

    void c(WebView webView, String str);

    void d(WebView webView);

    void e(WebView webView, String str);

    void f(WebView webView);

    void h(WebView webView);

    @Deprecated
    void j(WebView webView);
}
