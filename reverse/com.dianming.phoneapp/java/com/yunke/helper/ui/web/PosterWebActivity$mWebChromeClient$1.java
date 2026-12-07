package com.yunke.helper.ui.web;
public final class PosterWebActivity$mWebChromeClient$1 extends com.just.agentweb.WebChromeClient {

    PosterWebActivity$mWebChromeClient$1()
    {
        return;
    }

    public void onProgressChanged(android.webkit.WebView p1, int p2)
    {
        if (p1 != null) {
            p1.getUrl();
        }
        super.onProgressChanged(p1, p2);
        return;
    }
}
