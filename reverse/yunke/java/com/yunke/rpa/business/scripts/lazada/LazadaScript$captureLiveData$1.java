package com.yunke.rpa.business.scripts.lazada;
final class LazadaScript$captureLiveData$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.rpa.business.scripts.lazada.e this$0;

    public LazadaScript$captureLiveData$1(com.yunke.rpa.business.scripts.lazada.e p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.a(this);
    }
}
