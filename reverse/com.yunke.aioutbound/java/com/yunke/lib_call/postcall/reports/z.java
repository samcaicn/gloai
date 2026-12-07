package com.yunke.lib_call.postcall.reports;
public final class z extends kotlin.coroutines.jvm.internal.ContinuationImpl {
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
    final synthetic com.yunke.lib_call.postcall.reports.TaskStatusReporter this$0;

    public z(com.yunke.lib_call.postcall.reports.TaskStatusReporter p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p11)
    {
        this.result = p11;
        this.label = (this.label | -2147483648);
        return this.this$0.h(0, 0, 0, 0, 0, 0, 0, this);
    }
}
