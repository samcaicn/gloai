package com.yunke.helper.script;
final class TokerTiktokVideoScript$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.TokerTiktokVideoScript$b a;

    static TokerTiktokVideoScript$b()
    {
        com.yunke.helper.script.TokerTiktokVideoScript$b.a = new com.yunke.helper.script.TokerTiktokVideoScript$b();
        return;
    }

    TokerTiktokVideoScript$b()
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
