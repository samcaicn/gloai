package com.yunke.helper.script.sendprivatemsg;
final class WechatWorkGetSendPrivateMsg$e extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$e a;

    static WechatWorkGetSendPrivateMsg$e()
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$e.a = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$e();
        return;
    }

    WechatWorkGetSendPrivateMsg$e()
    {
        super(1);
        return;
    }

    public final Comparable a(com.yunke.rpa.uni.UiObject p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf(p2.l().left);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.rpa.uni.UiObject) p1));
    }
}
