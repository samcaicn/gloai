package com.yunke.helper.script;
final class TokerTiktokVideoScript$f extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.TokerTiktokVideoScript$f a;

    static TokerTiktokVideoScript$f()
    {
        com.yunke.helper.script.TokerTiktokVideoScript$f.a = new com.yunke.helper.script.TokerTiktokVideoScript$f();
        return;
    }

    TokerTiktokVideoScript$f()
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
