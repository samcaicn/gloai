package com.yunke.helper.autoTask;
final class HistoryUploadManager$g extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.autoTask.HistoryUploadManager b;
    int c;

    HistoryUploadManager$g(com.yunke.helper.autoTask.HistoryUploadManager p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.autoTask.HistoryUploadManager.b(this.b, 0, this);
    }
}
