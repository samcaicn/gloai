package com.yunke.helper.script.aggregateChat;
final class WechatAggregateChat$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    int e;
    int f;
    int g;
    boolean h;
    synthetic Object i;
    final synthetic com.yunke.helper.script.aggregateChat.WechatAggregateChat j;
    int k;

    WechatAggregateChat$d(com.yunke.helper.script.aggregateChat.WechatAggregateChat p1, kotlin.coroutines.Continuation p2)
    {
        this.j = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.i = p2;
        this.k = (this.k | -2147483648);
        return this.j.i(0, this);
    }
}
