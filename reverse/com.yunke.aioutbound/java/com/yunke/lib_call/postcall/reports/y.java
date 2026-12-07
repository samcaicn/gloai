package com.yunke.lib_call.postcall.reports;
public final class y extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.lib_call.postcall.reports.TaskStatusReporter this$0;

    public y(com.yunke.lib_call.postcall.reports.TaskStatusReporter p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.f(0, this);
    }
}
