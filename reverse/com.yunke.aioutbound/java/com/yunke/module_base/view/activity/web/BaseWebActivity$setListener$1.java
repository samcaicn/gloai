package com.yunke.module_base.view.activity.web;
public final class BaseWebActivity$setListener$1 extends android.webkit.WebViewClient {
    final synthetic com.yunke.module_base.view.activity.web.BaseWebActivity this$0;

    public BaseWebActivity$setListener$1(com.yunke.module_base.view.activity.web.BaseWebActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onPageFinished(android.webkit.WebView p3, String p4)
    {
        super.onPageFinished(p3, p4);
        String v0_1 = this.this$0.getProgress();
        if (v0_1 != null) {
            v0_1.setVisibility(8);
        }
        com.yunke.lib_common.util.LogUtil.w("BaseWebActivity", "onPageFinished");
        this.this$0.onWebPageFinished(p3, p4);
        return;
    }

    public void onPageStarted(android.webkit.WebView p1, String p2, android.graphics.Bitmap p3)
    {
        super.onPageStarted(p1, p2, p3);
        String v0_2 = this.this$0.getProgress();
        if (v0_2 != null) {
            v0_2.setVisibility(0);
        }
        com.yunke.lib_common.util.LogUtil.w("BaseWebActivity", "onPageStarted ");
        return;
    }

    public void onReceivedError(android.webkit.WebView p1, android.webkit.WebResourceRequest p2, android.webkit.WebResourceError p3)
    {
        super.onReceivedError(p1, p2, p3);
        String v0_0 = new StringBuilder;
        v0_0("onReceivedError error=");
        v0_0.append(p3);
        com.yunke.lib_common.util.LogUtil.w("BaseWebActivity", v0_0.toString());
        return;
    }

    public void onReceivedHttpError(android.webkit.WebView p1, android.webkit.WebResourceRequest p2, android.webkit.WebResourceResponse p3)
    {
        super.onReceivedHttpError(p1, p2, p3);
        String v0_0 = new StringBuilder;
        v0_0("onReceivedHttpError errorResponse=");
        v0_0.append(p3);
        com.yunke.lib_common.util.LogUtil.w("BaseWebActivity", v0_0.toString());
        return;
    }
}
