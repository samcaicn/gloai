package com.yunke.helper.ui.workmanager;
final class FunctionClickStatisticsUploadWorker$uploadBatch$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker c;
    int d;

    FunctionClickStatisticsUploadWorker$uploadBatch$1(com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker.b(this.c, 0, this);
    }
}
