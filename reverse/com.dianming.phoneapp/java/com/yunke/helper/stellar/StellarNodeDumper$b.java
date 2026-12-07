package com.yunke.helper.stellar;
final class StellarNodeDumper$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    long c;
    synthetic Object d;
    final synthetic com.yunke.helper.stellar.StellarNodeDumper e;
    int f;

    StellarNodeDumper$b(com.yunke.helper.stellar.StellarNodeDumper p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return com.yunke.helper.stellar.StellarNodeDumper.a(this.e, 0, this);
    }
}
