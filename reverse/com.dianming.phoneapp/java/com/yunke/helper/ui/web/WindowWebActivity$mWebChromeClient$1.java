package com.yunke.helper.ui.web;
public final class WindowWebActivity$mWebChromeClient$1 extends com.just.agentweb.WebChromeClient {

    WindowWebActivity$mWebChromeClient$1()
    {
        return;
    }

    public boolean onConsoleMessage(android.webkit.ConsoleMessage p1)
    {
        if (p1) {
            p1.message();
        }
        return super.onConsoleMessage(p1);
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
