package com.yunke.helper.ui.workmanager;
final class FunctionClickStatisticsUploadWorker$doWork$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker b;
    int c;

    FunctionClickStatisticsUploadWorker$doWork$1(com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.doWork(this);
    }
}
