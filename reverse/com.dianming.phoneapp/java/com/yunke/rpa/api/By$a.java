package com.yunke.rpa.api;
final class By$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    int b;
    int c;
    synthetic Object d;
    final synthetic com.yunke.rpa.api.By e;
    int f;

    By$a(com.yunke.rpa.api.By p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p7)
    {
        this.d = p7;
        this.f = (this.f | -2147483648);
        return this.e.Q(0, 0, 0, 0, this);
    }
}
