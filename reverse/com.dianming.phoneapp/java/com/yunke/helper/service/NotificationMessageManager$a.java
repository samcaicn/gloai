package com.yunke.helper.service;
final class NotificationMessageManager$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.service.NotificationMessageManager b;
    int c;

    NotificationMessageManager$a(com.yunke.helper.service.NotificationMessageManager p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.saveMsgToPending(0, this);
    }
}
