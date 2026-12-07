package com.yunke.lib_call.service;
public final class d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    synthetic Object result;
    final synthetic com.yunke.lib_call.service.CallingService this$0;

    public d(com.yunke.lib_call.service.CallingService p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.lib_call.service.CallingService.k(this.this$0, 0, 0, 0, this);
    }
}
