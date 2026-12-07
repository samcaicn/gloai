package com.yunke.rpa.model.db;
public final class LiveDatabase_Impl extends com.yunke.rpa.model.db.LiveDatabase {
    private volatile com.yunke.rpa.model.db.dao.EndLiveDao _endLiveDao;
    private volatile com.yunke.rpa.model.db.dao.LiveAudienceDao _liveAudienceDao;
    private volatile com.yunke.rpa.model.db.dao.LiveBarrageDao _liveBarrageDao;
    private volatile com.yunke.rpa.model.db.dao.LiveFollowDao _liveFollowDao;
    private volatile com.yunke.rpa.model.db.dao.LiveLikeDao _liveLikeDao;
    private volatile com.yunke.rpa.model.db.dao.LiveMatchingRulesDao _liveMatchingRulesDao;
    private volatile com.yunke.rpa.model.db.dao.LiveShareDao _liveShareDao;
    private volatile com.yunke.rpa.model.db.dao.LiveSingleDataDao _liveSingleDataDao;

    public LiveDatabase_Impl()
    {
        return;
    }

    public static synthetic java.util.List access$000(com.yunke.rpa.model.db.LiveDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$100(com.yunke.rpa.model.db.LiveDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic androidx.sqlite.db.SupportSQLiteDatabase access$202(com.yunke.rpa.model.db.LiveDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.mDatabase = p1;
        return p1;
    }

    public static synthetic void access$300(com.yunke.rpa.model.db.LiveDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.internalInitInvalidationTracker(p1);
        return;
    }

    public static synthetic java.util.List access$400(com.yunke.rpa.model.db.LiveDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public void clearAllTables()
    {
        this.assertNotMainThread();
        androidx.sqlite.db.SupportSQLiteDatabase v2_1 = this.getOpenHelper().getWritableDatabase();
        try {
            this.beginTransaction();
            v2_1.execSQL("DELETE FROM `live_audience_table`");
            v2_1.execSQL("DELETE FROM `live_barrage_table`");
            v2_1.execSQL("DELETE FROM `live_follow_table`");
            v2_1.execSQL("DELETE FROM `live_like_table`");
            v2_1.execSQL("DELETE FROM `live_share_table`");
            v2_1.execSQL("DELETE FROM `live_matching_rules_table`");
            v2_1.execSQL("DELETE FROM `live_end_table`");
            v2_1.execSQL("DELETE FROM `live_single_data_table`");
            this.setTransactionSuccessful();
            this.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
            boolean v4_2 = v2_1.inTransaction();
        } catch (Throwable v3_7) {
            v4_2.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!v2_1.inTransaction()) {
                v2_1.execSQL("VACUUM");
            }
            throw v3_7;
        }
        if (!v4_2) {
            v2_1.execSQL("VACUUM");
        }
        return;
    }

    public androidx.room.InvalidationTracker createInvalidationTracker()
    {
        String v5 = "live_follow_table";
        String v7 = "live_share_table";
        return new androidx.room.InvalidationTracker(this, new java.util.HashMap(0), new java.util.HashMap(0), new String[] {"live_audience_table", "live_single_data_table"}));
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper createOpenHelper(androidx.room.DatabaseConfiguration p4)
    {
        return p4.sqliteOpenHelperFactory.create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.builder(p4.context).name(p4.name).callback(new androidx.room.RoomOpenHelper(p4, new com.yunke.rpa.model.db.LiveDatabase_Impl$1(this, 11), "e4dec4a18cea89087d97a81619244dd7", "d3a66eca928a9eb7dc8c71aa42341fa9")).build());
    }

    public com.yunke.rpa.model.db.dao.EndLiveDao endLiveDao()
    {
        if (this._endLiveDao == null) {
            if (this._endLiveDao == null) {
                this._endLiveDao = new com.yunke.rpa.model.db.dao.EndLiveDao_Impl(this);
            }
            return this._endLiveDao;
        } else {
            return this._endLiveDao;
        }
    }

    public java.util.List getAutoMigrations(java.util.Map p1)
    {
        this = new java.util.ArrayList;
        this();
        this.add(new com.yunke.rpa.model.db.LiveDatabase_AutoMigration_4_5_Impl());
        this.add(new com.yunke.rpa.model.db.LiveDatabase_AutoMigration_5_6_Impl());
        this.add(new com.yunke.rpa.model.db.LiveDatabase_AutoMigration_6_7_Impl());
        this.add(new com.yunke.rpa.model.db.LiveDatabase_AutoMigration_7_8_Impl());
        this.add(new com.yunke.rpa.model.db.LiveDatabase_AutoMigration_8_9_Impl());
        this.add(new com.yunke.rpa.model.db.LiveDatabase_AutoMigration_9_10_Impl());
        this.add(new com.yunke.rpa.model.db.LiveDatabase_AutoMigration_10_11_Impl());
        return this;
    }

    public java.util.Set getRequiredAutoMigrationSpecs()
    {
        this = new java.util.HashSet;
        this();
        return this;
    }

    public java.util.Map getRequiredTypeConverters()
    {
        this = new java.util.HashMap;
        this();
        this.put(com.yunke.rpa.model.db.dao.LiveAudienceDao, com.yunke.rpa.model.db.dao.LiveAudienceDao_Impl.getRequiredConverters());
        this.put(com.yunke.rpa.model.db.dao.LiveBarrageDao, com.yunke.rpa.model.db.dao.LiveBarrageDao_Impl.getRequiredConverters());
        this.put(com.yunke.rpa.model.db.dao.LiveFollowDao, com.yunke.rpa.model.db.dao.LiveFollowDao_Impl.getRequiredConverters());
        this.put(com.yunke.rpa.model.db.dao.LiveLikeDao, com.yunke.rpa.model.db.dao.LiveLikeDao_Impl.getRequiredConverters());
        this.put(com.yunke.rpa.model.db.dao.LiveShareDao, com.yunke.rpa.model.db.dao.LiveShareDao_Impl.getRequiredConverters());
        this.put(com.yunke.rpa.model.db.dao.LiveMatchingRulesDao, com.yunke.rpa.model.db.dao.LiveMatchingRulesDao_Impl.getRequiredConverters());
        this.put(com.yunke.rpa.model.db.dao.EndLiveDao, com.yunke.rpa.model.db.dao.EndLiveDao_Impl.getRequiredConverters());
        this.put(com.yunke.rpa.model.db.dao.LiveSingleDataDao, com.yunke.rpa.model.db.dao.LiveSingleDataDao_Impl.getRequiredConverters());
        return this;
    }

    public com.yunke.rpa.model.db.dao.LiveAudienceDao liveAudienceDao()
    {
        if (this._liveAudienceDao == null) {
            if (this._liveAudienceDao == null) {
                this._liveAudienceDao = new com.yunke.rpa.model.db.dao.LiveAudienceDao_Impl(this);
            }
            return this._liveAudienceDao;
        } else {
            return this._liveAudienceDao;
        }
    }

    public com.yunke.rpa.model.db.dao.LiveBarrageDao liveBarrageDao()
    {
        if (this._liveBarrageDao == null) {
            if (this._liveBarrageDao == null) {
                this._liveBarrageDao = new com.yunke.rpa.model.db.dao.LiveBarrageDao_Impl(this);
            }
            return this._liveBarrageDao;
        } else {
            return this._liveBarrageDao;
        }
    }

    public com.yunke.rpa.model.db.dao.LiveFollowDao liveFollowDao()
    {
        if (this._liveFollowDao == null) {
            if (this._liveFollowDao == null) {
                this._liveFollowDao = new com.yunke.rpa.model.db.dao.LiveFollowDao_Impl(this);
            }
            return this._liveFollowDao;
        } else {
            return this._liveFollowDao;
        }
    }

    public com.yunke.rpa.model.db.dao.LiveLikeDao liveLikeDao()
    {
        if (this._liveLikeDao == null) {
            if (this._liveLikeDao == null) {
                this._liveLikeDao = new com.yunke.rpa.model.db.dao.LiveLikeDao_Impl(this);
            }
            return this._liveLikeDao;
        } else {
            return this._liveLikeDao;
        }
    }

    public com.yunke.rpa.model.db.dao.LiveMatchingRulesDao liveMatchingRulesDao()
    {
        if (this._liveMatchingRulesDao == null) {
            if (this._liveMatchingRulesDao == null) {
                this._liveMatchingRulesDao = new com.yunke.rpa.model.db.dao.LiveMatchingRulesDao_Impl(this);
            }
            return this._liveMatchingRulesDao;
        } else {
            return this._liveMatchingRulesDao;
        }
    }

    public com.yunke.rpa.model.db.dao.LiveShareDao liveShareDao()
    {
        if (this._liveShareDao == null) {
            if (this._liveShareDao == null) {
                this._liveShareDao = new com.yunke.rpa.model.db.dao.LiveShareDao_Impl(this);
            }
            return this._liveShareDao;
        } else {
            return this._liveShareDao;
        }
    }

    public com.yunke.rpa.model.db.dao.LiveSingleDataDao liveSingleDataDao()
    {
        if (this._liveSingleDataDao == null) {
            if (this._liveSingleDataDao == null) {
                this._liveSingleDataDao = new com.yunke.rpa.model.db.dao.LiveSingleDataDao_Impl(this);
            }
            return this._liveSingleDataDao;
        } else {
            return this._liveSingleDataDao;
        }
    }
}
