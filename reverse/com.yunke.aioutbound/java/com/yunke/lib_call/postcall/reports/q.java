package com.yunke.lib_call.postcall.reports;
public final class q extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.lib_call.postcall.reports.NonTaskCallReporter this$0;

    public q(com.yunke.lib_call.postcall.reports.NonTaskCallReporter p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.c(0, this);
    }
}
