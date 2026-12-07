package com.yunke.helper.script.growupnew;
final class XHSGrowUpBaseScript$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.growupnew.XHSGrowUpBaseScript f;
    int g;

    XHSGrowUpBaseScript$a(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return this.f.m(0, 0, this);
    }
}
