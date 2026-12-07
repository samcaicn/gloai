package com.yunke.helper.ui.wxWindows;
final class ShenLanWebViewActivity$MyWebChromeClient extends com.just.agentweb.WebChromeClient {
    final synthetic com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity a;

    public ShenLanWebViewActivity$MyWebChromeClient(com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onReceivedTitle(android.webkit.WebView p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "webView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "stitle");
        int v0_1 = com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity.L(this.a);
        com.yunke.helper.ui.databinding.ActivityShenLanWebViewBinding v2 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        super.onReceivedTitle(p6, v0_1.titlebar.getTitleText());
        this.a.setTitle(p7);
        com.yunke.view.TitlebarUI v6_3 = new StringBuilder();
        v6_3.append("dddd");
        v6_3.append(p7);
        com.yunke.util.j.d(v6_3.toString());
        if ((!android.text.TextUtils.isEmpty(p7)) && ((!kotlin.text.StringsKt.contains$default(p7, "登录", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p7, "深蓝", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p7, "加载中", 0, 2, 0))))) {
            com.yunke.view.TitlebarUI v6_12 = java.util.Locale.getDefault();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_12, "getDefault()");
            com.yunke.view.TitlebarUI v6_13 = p7.toLowerCase(v6_12);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_13, "this as java.lang.String).toLowerCase(locale)");
            if (!kotlin.text.StringsKt.contains$default(v6_13, "deepa", 0, 2, 0)) {
                com.yunke.view.TitlebarUI v6_16 = com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity.L(this.a);
                if (v6_16 != null) {
                    v2 = v6_16;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.titlebar.setTitleText(p7);
            }
        }
        return;
    }
}
