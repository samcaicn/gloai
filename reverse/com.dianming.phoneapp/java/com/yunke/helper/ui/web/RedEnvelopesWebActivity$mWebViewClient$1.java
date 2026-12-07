package com.yunke.helper.ui.web;
public final class RedEnvelopesWebActivity$mWebViewClient$1 extends com.just.agentweb.WebViewClient {

    RedEnvelopesWebActivity$mWebViewClient$1()
    {
        return;
    }

    public void onPageFinished(android.webkit.WebView p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "url");
        p4.getTitle();
        String v4_1 = p4.getTitle();
        if (v4_1 != null) {
            kotlin.text.StringsKt.contains$default(v4_1, "https", 0, 2, 0);
        }
        return;
    }
}
