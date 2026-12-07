package com.yunke.helper.ui.web;
public final class ProbeWebActivity$mWebViewClient$1 extends com.just.agentweb.WebViewClient {
    final synthetic com.yunke.helper.ui.web.ProbeWebActivity a;

    ProbeWebActivity$mWebViewClient$1(com.yunke.helper.ui.web.ProbeWebActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onPageFinished(android.webkit.WebView p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        com.yunke.view.TitlebarUI v3_1 = com.yunke.helper.ui.web.ProbeWebActivity.J(this.a);
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        v3_1.titlebar.a(this.a, p2.getTitle());
        return;
    }
}
