package com.yunke.helper.script.wechat;
final class WechatMassTextingScript$l0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.wechat.WechatMassTextingScript$l0 a;

    static WechatMassTextingScript$l0()
    {
        com.yunke.helper.script.wechat.WechatMassTextingScript$l0.a = new com.yunke.helper.script.wechat.WechatMassTextingScript$l0();
        return;
    }

    WechatMassTextingScript$l0()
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
