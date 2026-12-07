package com.yunke.lib_call.postcall;
public final class a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.lib_call.postcall.DefaultDataReportService this$0;

    public a(com.yunke.lib_call.postcall.DefaultDataReportService p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p4)
    {
        this.result = p4;
        this.label = (this.label | -2147483648);
        return com.yunke.lib_call.postcall.DefaultDataReportService.a(this.this$0, 0, 0, this);
    }
}
