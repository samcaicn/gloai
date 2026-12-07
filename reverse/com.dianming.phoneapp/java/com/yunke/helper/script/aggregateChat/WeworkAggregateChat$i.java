package com.yunke.helper.script.aggregateChat;
final class WeworkAggregateChat$i extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    int d;
    int e;
    int f;
    synthetic Object g;
    final synthetic com.yunke.helper.script.aggregateChat.WeworkAggregateChat h;
    int i;

    WeworkAggregateChat$i(com.yunke.helper.script.aggregateChat.WeworkAggregateChat p1, kotlin.coroutines.Continuation p2)
    {
        this.h = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.g = p2;
        this.i = (this.i | -2147483648);
        return this.h.k(0, this);
    }
}
