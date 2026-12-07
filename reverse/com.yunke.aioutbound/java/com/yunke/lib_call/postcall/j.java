package com.yunke.lib_call.postcall;
public final class j extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.lib_call.postcall.DefaultDataReportService this$0;

    public j(com.yunke.lib_call.postcall.DefaultDataReportService p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.lib_call.postcall.DefaultDataReportService.f(this.this$0, 0, this);
    }
}
