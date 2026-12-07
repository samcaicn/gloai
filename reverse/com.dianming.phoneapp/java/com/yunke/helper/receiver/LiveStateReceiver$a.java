package com.yunke.helper.receiver;
final class LiveStateReceiver$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.receiver.LiveStateReceiver c;
    int d;

    LiveStateReceiver$a(com.yunke.helper.receiver.LiveStateReceiver p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.b = p3;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.receiver.LiveStateReceiver.b(this.c, 0, 0, this);
    }
}
