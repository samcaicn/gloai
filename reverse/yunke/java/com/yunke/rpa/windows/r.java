package com.yunke.rpa.windows;
public abstract class r {
    public static e1.g a;
    public static com.yunke.live.databinding.LayoutKsFloatWindowBinding b;
    public static android.webkit.WebView c;
    public static final kotlin.c d;
    public static final Object e;
    public static boolean f;

    static r()
    {
        com.yunke.rpa.windows.r.d = kotlin.d.a(com.yunke.rpa.windows.KsFloatWindow$floatWindowHttpClient$2.INSTANCE);
        com.yunke.rpa.windows.r.e = new Object();
        return;
    }

    public static void a()
    {
        Object v0_9;
        Object v0_0 = com.yunke.rpa.windows.r.b;
        if (v0_0 == null) {
            v0_9 = 0;
        } else {
            v0_9 = v0_0.tvGetWss;
        }
        if (v0_9 != null) {
            v0_9.setText("获取弹幕");
        }
        Object v0_17 = com.yunke.rpa.windows.r.b;
        if (v0_17 != null) {
            Object v0_1 = v0_17.cvRefresh;
            if (v0_1 != null) {
                x.c.e(v0_1);
            }
        }
        Object v0_2 = com.yunke.rpa.windows.r.b;
        if (v0_2 != null) {
            Object v0_3 = v0_2.cvClose;
            if (v0_3 != null) {
                x.c.e(v0_3);
            }
        }
        Object v0_4 = com.yunke.rpa.windows.r.b;
        if (v0_4 != null) {
            Object v0_5 = v0_4.webview;
            if (v0_5 != null) {
                x.c.e(v0_5);
            }
        }
        Object v0_6 = com.yunke.rpa.windows.r.b;
        if (v0_6 != null) {
            Object v0_7 = v0_6.cvHelpPanel;
            if (v0_7 != null) {
                x.c.e(v0_7);
            }
        }
        Object v0_8 = com.yunke.rpa.windows.r.c;
        if (v0_8 != null) {
            v0_8.pauseTimers();
            x.c.j(v0_8);
        }
        Object v0_10 = com.yunke.rpa.windows.r.c;
        if (v0_10 != null) {
            v0_10.stopLoading();
        }
        Object v0_11 = com.yunke.rpa.windows.r.c;
        if (v0_11 != null) {
            v0_11.loadUrl("about:blank");
        }
        Object v0_12 = com.yunke.rpa.windows.r.c;
        if (v0_12 != null) {
            v0_12.removeAllViews();
        }
        Object v0_13 = com.yunke.rpa.windows.r.c;
        if (v0_13 != null) {
            v0_13.destroy();
        }
        com.yunke.rpa.windows.r.c = 0;
        Object v0_14 = com.yunke.rpa.windows.r.a;
        if (v0_14 != null) {
            v0_14.h();
        }
        e1.g.i("ks_wss_setting");
        e1.g.E("ks_wss_setting");
        try {
            com.yunke.rpa.windows.r.f = 0;
            com.yunke.rpa.windows.r.b = 0;
            com.yunke.rpa.windows.r.a = 0;
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    public static final void b(com.yunke.live.databinding.LayoutKsFloatWindowBinding p1, e1.g p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$binding");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        String v3_4 = new Object[0];
        timber.log.Timber.a.a("点击刷新按钮", v3_4);
        p1.webview.reload();
        com.android.lib.base.utils.l.a.d(com.yunke.base.YKAppContext.Companion.getContext(), "刷新页面");
        return;
    }

    public static void c(com.yunke.live.databinding.LayoutKsFloatWindowBinding p5, String p6)
    {
        int v0_0 = p5.webview;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "webview");
        com.yunke.rpa.windows.r.c = v0_0;
        v0_0.clearCache(1);
        android.webkit.CookieManager.getInstance().removeAllCookies(0);
        com.yunke.rpa.windows.l v2_0 = v0_0.getSettings();
        v2_0.setJavaScriptEnabled(1);
        v2_0.setDomStorageEnabled(1);
        v2_0.setAllowFileAccess(0);
        v2_0.setAllowContentAccess(1);
        v2_0.setSupportZoom(1);
        v2_0.setBuiltInZoomControls(1);
        v2_0.setDisplayZoomControls(0);
        v2_0.setLoadWithOverviewMode(1);
        v2_0.setUseWideViewPort(1);
        v2_0.setLayoutAlgorithm(android.webkit.WebSettings$LayoutAlgorithm.NORMAL);
        v2_0.setTextZoom(100);
        v2_0.setMinimumFontSize(8);
        v2_0.setMinimumLogicalFontSize(8);
        v2_0.setDefaultFontSize(16);
        v2_0.setDefaultFixedFontSize(16);
        v2_0.setCacheMode(2);
        v2_0.setDatabaseEnabled(0);
        v2_0.setLoadsImagesAutomatically(1);
        v2_0.setBlockNetworkImage(0);
        v2_0.setBlockNetworkLoads(0);
        v2_0.setMixedContentMode(0);
        v2_0.setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36");
        com.yunke.rpa.windows.l v2_1 = android.webkit.CookieManager.getInstance();
        v2_1.setAcceptCookie(1);
        v2_1.setAcceptThirdPartyCookies(v0_0, 1);
        v0_0.setWebChromeClient(new com.yunke.rpa.windows.j());
        v0_0.setWebViewClient(new com.yunke.rpa.windows.k());
        int v0_1 = com.yunke.rpa.windows.r.a;
        if (v0_1 != 0) {
            v0_1.O(com.yunke.live.R$id.ivExpand, new com.yunke.rpa.windows.l(p5, p6));
        }
        e1.g v6_1 = com.yunke.rpa.windows.r.a;
        if (v6_1 != null) {
            v6_1.O(com.yunke.live.R$id.cvRefresh, new com.yunke.rpa.windows.m(p5));
        }
        e1.g v6_2 = com.yunke.rpa.windows.r.a;
        if (v6_2 != null) {
            v6_2.O(com.yunke.live.R$id.btnClose, new com.yunke.rpa.windows.n());
        }
        e1.g v6_3 = com.yunke.rpa.windows.r.a;
        if (v6_3 != null) {
            v6_3.O(com.yunke.live.R$id.btnHelp, new com.yunke.rpa.windows.o());
        }
        e1.g v6_4 = com.yunke.rpa.windows.r.a;
        if (v6_4 != null) {
            v6_4.O(com.yunke.live.R$id.btnCloseHelp, new com.yunke.rpa.windows.p(p5));
        }
        e1.g v6_5 = com.yunke.rpa.windows.r.a;
        if (v6_5 != null) {
            v6_5.O(com.yunke.live.R$id.btnConfirmHelp, new com.yunke.rpa.windows.q(p5));
        }
        return;
    }

    public static final void d(com.yunke.live.databinding.LayoutKsFloatWindowBinding p1, String p2, e1.g p3, android.widget.LinearLayout p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$binding");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$roomUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 0>");
        String v4_8 = new Object[0];
        timber.log.Timber.a.a("点击获取弹幕按钮", v4_8);
        p1.tvGetWss.setText("重新获取");
        p1.webview.clearCache(1);
        p1.webview.clearHistory();
        android.webkit.CookieManager.getInstance().removeAllCookies(0);
        p1.webview.resumeTimers();
        String v3_6 = p1.webview;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "webview");
        x.c.r(v3_6);
        p1.webview.loadUrl(p2);
        com.yunke.base.YKAppContext v2_1 = p1.cvRefresh;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "cvRefresh");
        x.c.r(v2_1);
        com.android.lib.base.utils.l v1_1 = p1.cvClose;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "cvClose");
        x.c.r(v1_1);
        com.android.lib.base.utils.l.a.d(com.yunke.base.YKAppContext.Companion.getContext(), "正在加载直播间...");
        return;
    }

    public static final void e(e1.g p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<anonymous parameter 0>");
        Object[] v2_2 = new Object[0];
        timber.log.Timber.a.a("点击关闭按钮", v2_2);
        com.yunke.rpa.windows.r.a();
        return;
    }

    public static final void f(com.yunke.live.databinding.LayoutKsFloatWindowBinding p1, e1.g p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$binding");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        Object[] v3_3 = new Object[0];
        timber.log.Timber.a.a("点击关闭说明按钮", v3_3);
        androidx.cardview.widget.CardView v1_1 = p1.cvHelpPanel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "cvHelpPanel");
        x.c.e(v1_1);
        return;
    }

    public static final void g(e1.g p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<anonymous parameter 0>");
        int v2_3 = new Object[0];
        timber.log.Timber.a.a("点击操作说明按钮", v2_3);
        androidx.cardview.widget.CardView v1_4 = com.yunke.rpa.windows.r.b;
        if (v1_4 != null) {
            if (v1_4.cvHelpPanel.getVisibility() != 0) {
                androidx.cardview.widget.CardView v1_1 = v1_4.cvHelpPanel;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "cvHelpPanel");
                x.c.r(v1_1);
            } else {
                androidx.cardview.widget.CardView v1_2 = v1_4.cvHelpPanel;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "cvHelpPanel");
                x.c.e(v1_2);
                return;
            }
        }
        return;
    }

    public static final void h(com.yunke.live.databinding.LayoutKsFloatWindowBinding p1, e1.g p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$binding");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        Object[] v3_3 = new Object[0];
        timber.log.Timber.a.a("点击确认说明按钮", v3_3);
        androidx.cardview.widget.CardView v1_1 = p1.cvHelpPanel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "cvHelpPanel");
        x.c.e(v1_1);
        return;
    }
}
