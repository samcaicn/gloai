package com.bytedance.android.monitor.webview.b;

import android.graphics.Bitmap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;

/* compiled from: IWebviewLifeCycle.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface i {
    void a(WebView webView, int i);

    void a(WebView webView, int i, String str, String str2);

    void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError);

    void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);

    void a(WebView webView, com.bytedance.android.monitor.entity.d dVar);

    @Deprecated
    void a(WebView webView, String str, Bitmap bitmap);

    void d(WebView webView, String str);

    void f(WebView webView, String str);

    void j(WebView webView);

    void l(WebView webView);

    void n(WebView webView);

    void p(WebView webView);

    void r(WebView webView);
}
