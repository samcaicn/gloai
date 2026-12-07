package com.yunke.rpa.api;
final class By$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    int b;
    int c;
    long d;
    synthetic Object e;
    final synthetic com.yunke.rpa.api.By f;
    int g;

    By$b(com.yunke.rpa.api.By p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p7)
    {
        this.e = p7;
        this.g = (this.g | -2147483648);
        return this.f.S(0, 0, 0, this);
    }
}
