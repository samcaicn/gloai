package com.yunke.lib_call.postcall.reports;
public final class i extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    synthetic Object result;
    final synthetic com.yunke.lib_call.postcall.reports.CallMediaReporter this$0;

    public i(com.yunke.lib_call.postcall.reports.CallMediaReporter p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.a(0, this);
    }
}
