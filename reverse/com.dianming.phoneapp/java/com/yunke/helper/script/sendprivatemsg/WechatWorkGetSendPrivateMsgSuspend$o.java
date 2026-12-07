package com.yunke.helper.script.sendprivatemsg;
final class WechatWorkGetSendPrivateMsgSuspend$o extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$o a;

    static WechatWorkGetSendPrivateMsgSuspend$o()
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$o.a = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$o();
        return;
    }

    WechatWorkGetSendPrivateMsgSuspend$o()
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
