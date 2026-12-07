package com.yunke.helper.script.growupnew;
final class XHSGrowUpBaseScript$e extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.growupnew.XHSGrowUpBaseScript b;
    int c;

    XHSGrowUpBaseScript$e(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.w(this);
    }
}
