package com.yunke.helper.ui.web;
public final class WindowWebActivity$mWebViewClient$1 extends com.just.agentweb.WebViewClient {
    final synthetic com.yunke.helper.ui.web.WindowWebActivity a;

    WindowWebActivity$mWebViewClient$1(com.yunke.helper.ui.web.WindowWebActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onPageFinished(android.webkit.WebView p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        com.yunke.util.j.c("WindowWebActivity", "----onPageFinished----");
        if (com.yunke.helper.ui.web.WindowWebActivity.N(this.a)) {
            com.yunke.helper.ui.web.WindowWebActivity.J(this.a);
            com.yunke.helper.ui.web.WindowWebActivity v2_3 = com.yunke.helper.ui.web.WindowWebActivity.K(this.a);
            if (v2_3 != null) {
                v2_3.t();
            }
            com.yunke.helper.ui.web.WindowWebActivity.O(this.a, 0);
        }
        return;
    }

    public void onPageStarted(android.webkit.WebView p1, String p2, android.graphics.Bitmap p3)
    {
        super.onPageStarted(p1, p2, p3);
        com.yunke.util.j.c("WindowWebActivity", "----onPageStarted----");
        if (com.yunke.helper.ui.web.WindowWebActivity.N(this.a)) {
            com.yunke.helper.ui.web.WindowWebActivity.P(this.a, p1);
            com.lxj.xpopup.core.BasePopupView v1_2 = com.yunke.helper.ui.web.WindowWebActivity.K(this.a);
            if (v1_2 != null) {
                v1_2.P();
            }
        }
        return;
    }

    public void onReceivedError(android.webkit.WebView p1, int p2, String p3, String p4)
    {
        super.onReceivedError(p1, p2, p3, p4);
        if (com.yunke.helper.ui.web.WindowWebActivity.N(this.a)) {
            com.yunke.helper.ui.web.WindowWebActivity.J(this.a);
            com.yunke.helper.ui.web.WindowWebActivity v1_9 = com.yunke.helper.ui.web.WindowWebActivity.K(this.a);
            if (v1_9 != null) {
                v1_9.t();
            }
            com.yunke.helper.ui.web.WindowWebActivity.O(this.a, 0);
        }
        com.yunke.helper.ui.web.WindowWebActivity v1_4 = new StringBuilder();
        v1_4.append("页面加载错误: ");
        v1_4.append(p3);
        v1_4.append(", URL: ");
        v1_4.append(p4);
        com.yunke.util.j.c("WindowWebActivity", v1_4.toString());
        return;
    }
}
