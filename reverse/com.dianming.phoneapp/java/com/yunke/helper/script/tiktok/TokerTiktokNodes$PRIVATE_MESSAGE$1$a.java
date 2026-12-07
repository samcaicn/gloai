package com.yunke.helper.script.tiktok;
final class TokerTiktokNodes$PRIVATE_MESSAGE$1$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1 b;
    int c;

    TokerTiktokNodes$PRIVATE_MESSAGE$1$a(com.yunke.helper.script.tiktok.TokerTiktokNodes$PRIVATE_MESSAGE$1 p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.b(this);
    }
}
