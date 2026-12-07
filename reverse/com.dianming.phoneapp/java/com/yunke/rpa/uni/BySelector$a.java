package com.yunke.rpa.uni;
final class BySelector$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    long b;
    synthetic Object c;
    final synthetic com.yunke.rpa.uni.BySelector d;
    int e;

    BySelector$a(com.yunke.rpa.uni.BySelector p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.c = p3;
        this.e = (this.e | -2147483648);
        return this.d.l0(0, this);
    }
}
