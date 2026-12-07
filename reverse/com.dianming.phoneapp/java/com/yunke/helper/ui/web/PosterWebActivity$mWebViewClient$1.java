package com.yunke.helper.ui.web;
public final class PosterWebActivity$mWebViewClient$1 extends com.just.agentweb.WebViewClient {
    final synthetic com.yunke.helper.ui.web.PosterWebActivity a;

    PosterWebActivity$mWebViewClient$1(com.yunke.helper.ui.web.PosterWebActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onPageFinished(android.webkit.WebView p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "url");
        if ((p7.getTitle() != null) && (!android.text.TextUtils.isEmpty(p7.getTitle()))) {
            com.yunke.view.TitlebarUI v8_2 = p7.getTitle();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v8_2);
            com.yunke.helper.ui.databinding.ActivityWebViewBinding v3 = 0;
            if (!kotlin.text.StringsKt.contains$default(v8_2, "https", 0, 2, 0)) {
                com.yunke.view.TitlebarUI v8_4 = p7.getTitle();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v8_4);
                String v4 = com.blankj.utilcode.util.h.l();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "getAppName()");
                if (!kotlin.text.StringsKt.contains$default(v8_4, v4, 0, 2, 0)) {
                    com.yunke.view.TitlebarUI v8_7 = com.yunke.helper.ui.web.PosterWebActivity.J(this.a);
                    if (v8_7 != null) {
                        v3 = v8_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v3.titlebar.a(this.a, p7.getTitle());
                    return;
                }
            }
            String v7_3 = com.yunke.helper.ui.web.PosterWebActivity.J(this.a);
            if (v7_3 != null) {
                v3 = v7_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titlebar.a(this.a, "加载中...");
        }
        return;
    }
}
