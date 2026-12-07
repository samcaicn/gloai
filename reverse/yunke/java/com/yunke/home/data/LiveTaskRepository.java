package com.yunke.home.data;
public final class LiveTaskRepository {
    public final kotlin.c a;

    public LiveTaskRepository()
    {
        this.a = kotlin.d.a(com.yunke.home.data.LiveTaskRepository$liveInfoDao$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.model.db.livetask.LiveInfoDao a(com.yunke.home.data.LiveTaskRepository p0)
    {
        return p0.c();
    }

    public final Object b(com.yunke.api.live.model.LiveInfo p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.LiveTaskRepository$addNewTask$2(p4, this, 0), p5);
    }

    public final com.yunke.home.model.db.livetask.LiveInfoDao c()
    {
        return ((com.yunke.home.model.db.livetask.LiveInfoDao) this.a.getValue());
    }
}
