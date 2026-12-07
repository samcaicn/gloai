package com.yunke.helper.script.aggregateChat;
final class WhatsAppAggregateChat$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat c;
    int d;

    WhatsAppAggregateChat$a(com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return this.c.b(0, this);
    }
}
