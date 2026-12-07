package com.yunke.helper.ui.web;
public final class LanTuWebActivity$mWebViewClient$1 extends com.just.agentweb.WebViewClient {
    final synthetic com.yunke.helper.ui.web.LanTuWebActivity a;

    LanTuWebActivity$mWebViewClient$1(com.yunke.helper.ui.web.LanTuWebActivity p1)
    {
        this.a = p1;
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

    public boolean shouldOverrideUrlLoading(android.webkit.WebView p6, android.webkit.WebResourceRequest p7)
    {
        if (p7 != null) {
            String v1_0 = p7.getUrl();
            if (v1_0 != null) {
                String v1_2 = v1_0.toString();
                if (v1_2 != null) {
                    String v3_0 = new StringBuilder();
                    v3_0.append("拦截的url: ");
                    v3_0.append(v1_2);
                    com.yunke.util.LogUtils.a.c(v3_0.toString());
                    if (!com.yunke.helper.ui.web.LanTuWebActivity.K(this.a, v1_2)) {
                        return super.shouldOverrideUrlLoading(p6, p7);
                    } else {
                        int v6_3 = new StringBuilder();
                        v6_3.append("拦截到的：");
                        v6_3.append(v1_2);
                        com.yunke.util.j.d(v6_3.toString());
                        int v6_6 = android.net.Uri.parse(v1_2).getQueryParameter("saleassistantData");
                        if (v6_6 == 0) {
                            com.yunke.util.j.d("saleassistantData参数为空");
                        } else {
                            if (v6_6.length() != 0) {
                                StringBuilder v7_5 = new StringBuilder();
                                v7_5.append("获取到携带数据: ");
                                v7_5.append(v6_6);
                                com.yunke.util.j.d(v7_5.toString());
                                this.a.R(this.a, v1_2);
                            } else {
                            }
                        }
                        return 1;
                    }
                }
            }
        }
        return 0;
    }
}
