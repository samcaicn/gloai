package com.yunke.helper.script.sendprivatemsg;
final class XHSGetSendPrivateMsg$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg$a a;

    static XHSGetSendPrivateMsg$a()
    {
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg$a.a = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsg$a();
        return;
    }

    XHSGetSendPrivateMsg$a()
    {
        super(1);
        return;
    }

    public final Comparable a(com.yunke.rpa.uni.UiObject p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf(p2.l().right);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.rpa.uni.UiObject) p1));
    }
}
