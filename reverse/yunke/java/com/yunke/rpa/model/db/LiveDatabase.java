package com.yunke.rpa.model.db;
public abstract class LiveDatabase extends androidx.room.RoomDatabase {
    public static final com.yunke.rpa.model.db.LiveDatabase$Companion Companion;
    private static final kotlin.c instance$delegate;

    static LiveDatabase()
    {
        com.yunke.rpa.model.db.LiveDatabase.Companion = new com.yunke.rpa.model.db.LiveDatabase$Companion(0);
        com.yunke.rpa.model.db.LiveDatabase.instance$delegate = kotlin.d.b(kotlin.LazyThreadSafetyMode.SYNCHRONIZED, com.yunke.rpa.model.db.LiveDatabase$Companion$instance$2.INSTANCE);
        return;
    }

    public LiveDatabase()
    {
        return;
    }

    public static final synthetic kotlin.c access$getInstance$delegate$cp()
    {
        return com.yunke.rpa.model.db.LiveDatabase.instance$delegate;
    }

    public static final com.yunke.rpa.model.db.LiveDatabase getInstance()
    {
        return com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance();
    }

    public abstract com.yunke.rpa.model.db.dao.EndLiveDao endLiveDao();

    public abstract com.yunke.rpa.model.db.dao.LiveAudienceDao liveAudienceDao();

    public abstract com.yunke.rpa.model.db.dao.LiveBarrageDao liveBarrageDao();

    public abstract com.yunke.rpa.model.db.dao.LiveFollowDao liveFollowDao();

    public abstract com.yunke.rpa.model.db.dao.LiveLikeDao liveLikeDao();

    public abstract com.yunke.rpa.model.db.dao.LiveMatchingRulesDao liveMatchingRulesDao();

    public abstract com.yunke.rpa.model.db.dao.LiveShareDao liveShareDao();

    public abstract com.yunke.rpa.model.db.dao.LiveSingleDataDao liveSingleDataDao();
}
