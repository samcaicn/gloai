package com.yunke.home.model.db.livetask;
public abstract class LiveTaskDatabase extends androidx.room.RoomDatabase {
    public static final com.yunke.home.model.db.livetask.LiveTaskDatabase$Companion Companion;
    private static final kotlin.c instance$delegate;

    static LiveTaskDatabase()
    {
        com.yunke.home.model.db.livetask.LiveTaskDatabase.Companion = new com.yunke.home.model.db.livetask.LiveTaskDatabase$Companion(0);
        com.yunke.home.model.db.livetask.LiveTaskDatabase.instance$delegate = kotlin.d.b(kotlin.LazyThreadSafetyMode.SYNCHRONIZED, com.yunke.home.model.db.livetask.LiveTaskDatabase$Companion$instance$2.INSTANCE);
        return;
    }

    public LiveTaskDatabase()
    {
        return;
    }

    public static final synthetic kotlin.c access$getInstance$delegate$cp()
    {
        return com.yunke.home.model.db.livetask.LiveTaskDatabase.instance$delegate;
    }

    public static final com.yunke.home.model.db.livetask.LiveTaskDatabase getInstance()
    {
        return com.yunke.home.model.db.livetask.LiveTaskDatabase.Companion.getInstance();
    }

    public abstract com.yunke.home.model.db.livetask.LiveInfoDao liveInfoDao();

    public abstract com.yunke.home.model.db.livetask.LiveTaskDao liveTaskDao();

    public abstract com.yunke.home.model.db.livetask.TaskContentDao taskContentDao();
}
