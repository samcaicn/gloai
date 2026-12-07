package com.yunke.helper.script.aggregateChat;
final class WeworkAggregateChat$h extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.aggregateChat.WeworkAggregateChat d;
    int e;

    WeworkAggregateChat$h(com.yunke.helper.script.aggregateChat.WeworkAggregateChat p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.c = p3;
        this.e = (this.e | -2147483648);
        return this.d.i(0, 0, this);
    }
}
