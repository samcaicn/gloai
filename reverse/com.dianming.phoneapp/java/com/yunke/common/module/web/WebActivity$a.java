package com.yunke.common.module.web;
 class WebActivity$a extends com.just.agentweb.WebViewClient {
    final synthetic com.yunke.common.module.web.WebActivity a;

    WebActivity$a(com.yunke.common.module.web.WebActivity p1)
    {
        this.a = p1;
        return;
    }

    public boolean shouldOverrideUrlLoading(android.webkit.WebView p3, android.webkit.WebResourceRequest p4)
    {
        if (!"jump://pay.vip".equals(p4.getUrl().toString())) {
            return super.shouldOverrideUrlLoading(p3, p4);
        } else {
            com.yunke.common.i.c().s(this.a);
            return 1;
        }
    }
}
