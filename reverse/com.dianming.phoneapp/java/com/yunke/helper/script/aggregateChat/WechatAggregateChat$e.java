package com.yunke.helper.script.aggregateChat;
final class WechatAggregateChat$e extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    long f;
    int g;
    int h;
    synthetic Object i;
    final synthetic com.yunke.helper.script.aggregateChat.WechatAggregateChat j;
    int k;

    WechatAggregateChat$e(com.yunke.helper.script.aggregateChat.WechatAggregateChat p1, kotlin.coroutines.Continuation p2)
    {
        this.j = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p7)
    {
        this.i = p7;
        this.k = (this.k | -2147483648);
        return this.j.k(0, 0, 0, this);
    }
}
