package com.yunke.common.module.web;
 class WebActivity$b extends com.just.agentweb.WebChromeClient {
    final synthetic com.yunke.common.module.web.WebActivity a;

    WebActivity$b(com.yunke.common.module.web.WebActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onProgressChanged(android.webkit.WebView p1, int p2)
    {
        super.onProgressChanged(p1, p2);
        return;
    }

    public void onReceivedTitle(android.webkit.WebView p1, String p2)
    {
        super.onReceivedTitle(p1, p2);
        if (android.text.TextUtils.isEmpty(com.yunke.common.module.web.WebActivity.K(this.a))) {
            com.yunke.common.module.web.WebActivity.L(this.a).setTitle(p2);
            return;
        } else {
            com.yunke.common.module.web.WebActivity.L(this.a).setTitle(com.yunke.common.module.web.WebActivity.K(this.a));
            return;
        }
    }
}
