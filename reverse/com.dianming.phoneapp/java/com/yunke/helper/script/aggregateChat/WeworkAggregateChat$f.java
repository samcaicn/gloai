package com.yunke.helper.script.aggregateChat;
final class WeworkAggregateChat$f extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    int e;
    synthetic Object f;
    final synthetic com.yunke.helper.script.aggregateChat.WeworkAggregateChat g;
    int h;

    WeworkAggregateChat$f(com.yunke.helper.script.aggregateChat.WeworkAggregateChat p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.f = p2;
        this.h = (this.h | -2147483648);
        return this.g.e(0, this);
    }
}
