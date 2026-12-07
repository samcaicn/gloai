package com.yunke.home.business.report;
final class EndLiveDataReportService$reportNow$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    synthetic Object result;
    final synthetic com.yunke.home.business.report.EndLiveDataReportService this$0;

    public EndLiveDataReportService$reportNow$1(com.yunke.home.business.report.EndLiveDataReportService p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.home.business.report.EndLiveDataReportService.b(this.this$0, this);
    }
}
