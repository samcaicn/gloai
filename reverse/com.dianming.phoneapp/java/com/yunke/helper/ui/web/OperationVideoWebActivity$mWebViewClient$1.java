package com.yunke.helper.ui.web;
public final class OperationVideoWebActivity$mWebViewClient$1 extends com.just.agentweb.WebViewClient {
    final synthetic com.yunke.helper.ui.web.OperationVideoWebActivity a;

    OperationVideoWebActivity$mWebViewClient$1(com.yunke.helper.ui.web.OperationVideoWebActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onPageFinished(android.webkit.WebView p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "url");
        if ((p6.getTitle() != null) && (!android.text.TextUtils.isEmpty(p6.getTitle()))) {
            String[] v7_2 = p6.getTitle();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_2);
            String v3 = 0;
            if (!kotlin.text.StringsKt.contains$default(v7_2, "https", 0, 2, 0)) {
                com.just.agentweb.JsAccessEntrace v6_1 = p6.getTitle();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
                String[] v7_4 = com.blankj.utilcode.util.h.l();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "getAppName()");
                if (!kotlin.text.StringsKt.contains$default(v6_1, v7_4, 0, 2, 0)) {
                    com.just.agentweb.JsAccessEntrace v6_4 = com.yunke.helper.ui.web.OperationVideoWebActivity.J(this.a);
                    if (v6_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v6_4 = 0;
                    }
                    String[] v7_5 = this.a;
                    v6_4.titlebar.a(v7_5, com.yunke.helper.ui.web.OperationVideoWebActivity.M(v7_5));
                    com.just.agentweb.JsAccessEntrace v6_7 = com.yunke.helper.ui.web.OperationVideoWebActivity.K(this.a);
                    if (v6_7 != null) {
                        v3 = v6_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
                    }
                    v3.getJsAccessEntrace().quickCallJs("setValuesJson", new String[] {com.yunke.helper.ui.web.OperationVideoWebActivity.L(this.a)}));
                    return;
                }
            }
            com.just.agentweb.JsAccessEntrace v6_11 = com.yunke.helper.ui.web.OperationVideoWebActivity.J(this.a);
            if (v6_11 != null) {
                v3 = v6_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titlebar.a(this.a, "加载中...");
        }
        return;
    }
}
