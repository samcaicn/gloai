package com.yunke.helper.script.sendprivatemsg;
final class WechatWorkGetSendPrivateMsg$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$d a;

    static WechatWorkGetSendPrivateMsg$d()
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$d.a = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$d();
        return;
    }

    WechatWorkGetSendPrivateMsg$d()
    {
        super(1);
        return;
    }

    public final Comparable a(com.yunke.rpa.uni.UiObject p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf(p2.l().top);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.rpa.uni.UiObject) p1));
    }
}
