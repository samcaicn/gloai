package com.yunke.helper.script.aggregateChat;
final class WhatsAppAggregateChat$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat d;
    int e;

    WhatsAppAggregateChat$c(com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.f(0, 0, this);
    }
}
