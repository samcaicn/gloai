package com.yunke.home.business.download;
public final class TaskDownloadManager$start$1$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.home.business.download.TaskDownloadManager this$0;

    public TaskDownloadManager$start$1$a(com.yunke.home.business.download.TaskDownloadManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((Boolean) p1).booleanValue(), p2);
    }

    public final Object emit(boolean p2, kotlin.coroutines.c p3)
    {
        Object[] v3_1 = new Object[0];
        timber.log.Timber.a.k("connected:  startAutoDownload()", v3_1);
        com.yunke.home.business.download.TaskDownloadManager.b(this.this$0);
        return kotlin.l.a;
    }
}
