package com.yunke.helper.ui.web;
public final class PayVipWebView$AndroidInterface {
    public static final int b = 8;
    private final com.yunke.helper.ui.web.PayVipWebView a;

    static PayVipWebView$AndroidInterface()
    {
        return;
    }

    public PayVipWebView$AndroidInterface(com.yunke.helper.ui.web.PayVipWebView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        this.a = p2;
        return;
    }

    public final com.yunke.helper.ui.web.PayVipWebView a()
    {
        return this.a;
    }

    public final void finish()
    {
        this.a.finish();
        return;
    }

    public final void payment(String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "data");
        org.json.JSONObject v0_4 = new StringBuilder();
        v0_4.append("PayVipWebView js call android:");
        v0_4.append(p10);
        com.yunke.util.j.c("PayVipWebView", v0_4.toString());
        org.json.JSONObject v0_2 = new org.json.JSONObject(p10);
        com.yunke.helper.vip.c.d(this.a).g(v0_2.optString("appId", ""), v0_2.optString("partnerId", ""), v0_2.optString("prepayId", ""), v0_2.optString("nonceStr", ""), v0_2.optString("timeStamp", ""), v0_2.optString("paySign", ""));
        return;
    }
}
