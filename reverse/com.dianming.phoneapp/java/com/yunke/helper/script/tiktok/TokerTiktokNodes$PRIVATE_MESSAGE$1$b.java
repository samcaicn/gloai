package com.yunke.helper.script.tiktok;
final class TokerTiktokNodes$PRIVATE_MESSAGE$1$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1 c;
    int d;

    TokerTiktokNodes$PRIVATE_MESSAGE$1$b(com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1 p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return this.c.a(this);
    }
}
