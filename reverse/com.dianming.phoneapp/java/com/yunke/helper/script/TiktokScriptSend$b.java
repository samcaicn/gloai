package com.yunke.helper.script;
final class TiktokScriptSend$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.TiktokScriptSend$b a;

    static TiktokScriptSend$b()
    {
        com.yunke.helper.script.TiktokScriptSend$b.a = new com.yunke.helper.script.TiktokScriptSend$b();
        return;
    }

    TiktokScriptSend$b()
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
