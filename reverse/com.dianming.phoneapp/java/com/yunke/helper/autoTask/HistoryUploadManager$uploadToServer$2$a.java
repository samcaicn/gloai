package com.yunke.helper.autoTask;
final class HistoryUploadManager$uploadToServer$2$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic retrofit2.Call a;

    HistoryUploadManager$uploadToServer$2$a(retrofit2.Call p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Throwable) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(Throwable p2)
    {
        this.a.cancel();
        com.yunke.util.j.c("HistoryUploadManager", "上传请求被取消");
        return;
    }
}
