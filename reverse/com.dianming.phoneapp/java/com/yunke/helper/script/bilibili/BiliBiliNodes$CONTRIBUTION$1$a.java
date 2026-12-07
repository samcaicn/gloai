package com.yunke.helper.script.bilibili;
final class BiliBiliNodes$CONTRIBUTION$1$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1 c;
    int d;

    BiliBiliNodes$CONTRIBUTION$1$a(com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1 p1, kotlin.coroutines.Continuation p2)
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
