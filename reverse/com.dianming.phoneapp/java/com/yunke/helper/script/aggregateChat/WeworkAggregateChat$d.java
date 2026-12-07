package com.yunke.helper.script.aggregateChat;
final class WeworkAggregateChat$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.aggregateChat.WeworkAggregateChat$d a;

    static WeworkAggregateChat$d()
    {
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat$d.a = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$d();
        return;
    }

    WeworkAggregateChat$d()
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
