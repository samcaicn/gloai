package com.yunke.lib_call.postcall.reports;
public final class v extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.lib_call.postcall.reports.TaskStatusReporter this$0;

    public v(com.yunke.lib_call.postcall.reports.TaskStatusReporter p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p9)
    {
        this.result = p9;
        this.label = (this.label | -2147483648);
        return com.yunke.lib_call.postcall.reports.TaskStatusReporter.a(this.this$0, 0, 0, 0, 0, 0, this);
    }
}
