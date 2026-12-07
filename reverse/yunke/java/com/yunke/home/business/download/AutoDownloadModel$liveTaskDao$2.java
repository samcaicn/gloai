package com.yunke.home.business.download;
final class AutoDownloadModel$liveTaskDao$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.business.download.AutoDownloadModel$liveTaskDao$2 INSTANCE;

    static AutoDownloadModel$liveTaskDao$2()
    {
        com.yunke.home.business.download.AutoDownloadModel$liveTaskDao$2.INSTANCE = new com.yunke.home.business.download.AutoDownloadModel$liveTaskDao$2();
        return;
    }

    public AutoDownloadModel$liveTaskDao$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.model.db.livetask.LiveTaskDao invoke()
    {
        return com.yunke.home.model.db.livetask.LiveTaskDatabase.Companion.getInstance().liveTaskDao();
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
