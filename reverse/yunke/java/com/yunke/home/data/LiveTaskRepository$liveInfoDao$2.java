package com.yunke.home.data;
final class LiveTaskRepository$liveInfoDao$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.data.LiveTaskRepository$liveInfoDao$2 INSTANCE;

    static LiveTaskRepository$liveInfoDao$2()
    {
        com.yunke.home.data.LiveTaskRepository$liveInfoDao$2.INSTANCE = new com.yunke.home.data.LiveTaskRepository$liveInfoDao$2();
        return;
    }

    public LiveTaskRepository$liveInfoDao$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.model.db.livetask.LiveInfoDao invoke()
    {
        return com.yunke.home.model.db.livetask.LiveTaskDatabase.Companion.getInstance().liveInfoDao();
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
