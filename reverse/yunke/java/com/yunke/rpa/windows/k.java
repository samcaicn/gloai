package com.yunke.rpa.windows;
public final class k extends android.webkit.WebViewClient {

    public k()
    {
        return;
    }

    public final void onPageCommitVisible(android.webkit.WebView p2, String p3)
    {
        super.onPageCommitVisible(p2, p3);
        timber.log.Timber$b v1_1 = timber.log.Timber.a.v("KsFloatWindow");
        String v2_4 = new StringBuilder();
        v2_4.append("Page commit visible: ");
        v2_4.append(p3);
        Object[] v3_2 = new Object[0];
        v1_1.a(v2_4.toString(), v3_2);
        return;
    }

    public final void onPageFinished(android.webkit.WebView p6, String p7)
    {
        String v5_1;
        super.onPageFinished(p6, p7);
        if (p6 == null) {
            v5_1 = "";
        } else {
            v5_1 = p6.getTitle();
            if (v5_1 == null) {
            }
        }
        Object[] v0_3 = timber.log.Timber.a;
        timber.log.Timber$b v2 = v0_3.v("KsFloatWindow");
        int v3_1 = new StringBuilder();
        v3_1.append("Page finished loading: ");
        v3_1.append(p7);
        Object[] v4_1 = new Object[0];
        v2.a(v3_1.toString(), v4_1);
        int v7_2 = v0_3.v("KsFloatWindow");
        Object[] v0_1 = new StringBuilder();
        v0_1.append("Page title: ");
        v0_1.append(v5_1);
        Object[] v0_2 = new Object[0];
        v7_2.a(v0_1.toString(), v0_2);
        if (p6 != null) {
            p6.evaluateJavascript("(function() {\n    // 设置viewport meta标签，确保网页按屏幕宽度显示\n    var viewport = document.querySelector(\'meta[name=viewport]\');\n    if (!viewport) {\n        viewport = document.createElement(\'meta\');\n        viewport.name = \'viewport\';\n        document.head.appendChild(viewport);\n    }\n    viewport.content = \'width=device-width, initial-scale=1.0, maximum-scale=5.0, user-scalable=yes\';\n    \n    // 移除可能限制宽度的样式\n    document.body.style.overflowX = \'auto\';\n    document.documentElement.style.overflowX = \'auto\';\n})();", 0);
        }
        return;
    }

    public final void onPageStarted(android.webkit.WebView p1, String p2, android.graphics.Bitmap p3)
    {
        super.onPageStarted(p1, p2, p3);
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("KsFloatWindow");
        String v1_4 = new StringBuilder();
        v1_4.append("Page started loading: ");
        v1_4.append(p2);
        Object[] v2_2 = new Object[0];
        v0_1.a(v1_4.toString(), v2_2);
        return;
    }

    public final void onReceivedError(android.webkit.WebView p2, int p3, String p4, String p5)
    {
        super.onReceivedError(p2, p3, p4, p5);
        android.widget.Toast v1_4 = timber.log.Timber.a.v("KsFloatWindow");
        String v2_7 = new StringBuilder();
        v2_7.append("WebView error: ");
        v2_7.append(p3);
        v2_7.append(" - ");
        v2_7.append(p4);
        v2_7.append(" for URL: ");
        v2_7.append(p5);
        String v5_1 = new Object[0];
        v1_4.r(v2_7.toString(), v5_1);
        android.widget.Toast v1_2 = com.yunke.base.YKAppContext.Companion.getContext();
        String v2_4 = new StringBuilder();
        v2_4.append("加载失败: ");
        v2_4.append(p4);
        android.widget.Toast.makeText(v1_2, v2_4.toString(), 0).show();
        return;
    }

    public final android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView p7, android.webkit.WebResourceRequest p8)
    {
        int v1_0;
        if (p8 == null) {
            v1_0 = 0;
        } else {
            v1_0 = p8.getUrl();
        }
        if (v1_0 != 0) {
            int v2_6 = v1_0.getPath();
            if ((v2_6 != 0) && (v2_6.length() != 0)) {
                int v4_0 = 0;
                if (kotlin.text.StringsKt__StringsKt.K(v2_6, "liveroom/websocketinfo", 0, 2, 0)) {
                    int v2_1 = v1_0.getHost();
                    if ((v2_1 != 0) && ((v2_1.length() != 0) && (kotlin.text.t.t(v2_1, "kuaishou.com", 0, 2, 0)))) {
                        int v1_1 = v1_0.toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "toString(...)");
                        try {
                            if (!com.yunke.rpa.windows.r.f) {
                                v4_0 = 1;
                                com.yunke.rpa.windows.r.f = 1;
                            } else {
                            }
                        } catch (kotlinx.coroutines.m0 v0_1) {
                            throw v0_1;
                        }
                        if (v4_0 != 0) {
                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.windows.KsFloatWindow$setupWebView$3$shouldInterceptRequest$1(v1_1, p8, 0), 3, 0);
                            return super.shouldInterceptRequest(p7, p8);
                        } else {
                            return super.shouldInterceptRequest(p7, p8);
                        }
                    } else {
                        return super.shouldInterceptRequest(p7, p8);
                    }
                }
            }
            return super.shouldInterceptRequest(p7, p8);
        } else {
            return super.shouldInterceptRequest(p7, p8);
        }
    }

    public final boolean shouldOverrideUrlLoading(android.webkit.WebView p1, android.webkit.WebResourceRequest p2)
    {
        return 0;
    }
}
