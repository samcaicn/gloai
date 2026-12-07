package com.yunke.helper.script;
final class TiktokScriptSend$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.TiktokScriptSend$c a;

    static TiktokScriptSend$c()
    {
        com.yunke.helper.script.TiktokScriptSend$c.a = new com.yunke.helper.script.TiktokScriptSend$c();
        return;
    }

    TiktokScriptSend$c()
    {
        super(1);
        return;
    }

    public final Comparable a(com.yunke.rpa.uni.UiObject p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf((- p2.l().right));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.rpa.uni.UiObject) p1));
    }
}
