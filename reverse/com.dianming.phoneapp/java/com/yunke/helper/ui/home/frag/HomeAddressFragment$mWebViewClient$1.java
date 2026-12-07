package com.yunke.helper.ui.home.frag;
public final class HomeAddressFragment$mWebViewClient$1 extends com.just.agentweb.WebViewClient {

    HomeAddressFragment$mWebViewClient$1()
    {
        return;
    }

    public void onPageFinished(android.webkit.WebView p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        String v3_2 = p3.getTitle();
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("-------title wocacaca");
        v0_3.append(v3_2);
        com.yunke.util.LogUtils.a.c(v0_3.toString());
        return;
    }
}
