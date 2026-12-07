package com.yunke.home.model.db.livetask;
public final class LiveTaskDatabase_Impl extends com.yunke.home.model.db.livetask.LiveTaskDatabase {
    private volatile com.yunke.home.model.db.livetask.LiveInfoDao _liveInfoDao;
    private volatile com.yunke.home.model.db.livetask.LiveTaskDao _liveTaskDao;
    private volatile com.yunke.home.model.db.livetask.TaskContentDao _taskContentDao;

    public LiveTaskDatabase_Impl()
    {
        return;
    }

    public static synthetic java.util.List access$000(com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$100(com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic androidx.sqlite.db.SupportSQLiteDatabase access$202(com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.mDatabase = p1;
        return p1;
    }

    public static synthetic void access$300(com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.internalInitInvalidationTracker(p1);
        return;
    }

    public static synthetic java.util.List access$400(com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public void clearAllTables()
    {
        super.assertNotMainThread();
        androidx.sqlite.db.SupportSQLiteDatabase v2_1 = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            v2_1.execSQL("DELETE FROM `live_task`");
            v2_1.execSQL("DELETE FROM `live_task_detail`");
            v2_1.execSQL("DELETE FROM `live_info`");
            v2_1.execSQL("DELETE FROM `task_content`");
            super.setTransactionSuccessful();
            super.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
        } catch (Throwable v3_3) {
            super.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!v2_1.inTransaction()) {
                v2_1.execSQL("VACUUM");
            }
            throw v3_3;
        }
        if (!v2_1.inTransaction()) {
            v2_1.execSQL("VACUUM");
        }
        return;
    }

    public androidx.room.InvalidationTracker createInvalidationTracker()
    {
        return new androidx.room.InvalidationTracker(this, new java.util.HashMap(0), new java.util.HashMap(0), new String[] {"live_task", "live_task_detail", "live_info", "task_content"}));
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper createOpenHelper(androidx.room.DatabaseConfiguration p4)
    {
        return p4.sqliteOpenHelperFactory.create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.builder(p4.context).name(p4.name).callback(new androidx.room.RoomOpenHelper(p4, new com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl$1(this, 7), "e97be9ee3d24cc304dd96f333cd00019", "0dc1ad3b513870b787b948e9f4daf60d")).build());
    }

    public java.util.List getAutoMigrations(java.util.Map p1)
    {
        this = new java.util.ArrayList;
        this();
        this.add(new com.yunke.home.model.db.livetask.LiveTaskDatabase_AutoMigration_1_2_Impl());
        this.add(new com.yunke.home.model.db.livetask.LiveTaskDatabase_AutoMigration_2_3_Impl());
        this.add(new com.yunke.home.model.db.livetask.LiveTaskDatabase_AutoMigration_3_4_Impl());
        this.add(new com.yunke.home.model.db.livetask.LiveTaskDatabase_AutoMigration_4_5_Impl());
        this.add(new com.yunke.home.model.db.livetask.LiveTaskDatabase_AutoMigration_5_6_Impl());
        this.add(new com.yunke.home.model.db.livetask.LiveTaskDatabase_AutoMigration_6_7_Impl());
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
        this.put(com.yunke.home.model.db.livetask.LiveTaskDao, com.yunke.home.model.db.livetask.LiveTaskDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.livetask.LiveInfoDao, com.yunke.home.model.db.livetask.LiveInfoDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.livetask.TaskContentDao, com.yunke.home.model.db.livetask.TaskContentDao_Impl.getRequiredConverters());
        return this;
    }

    public com.yunke.home.model.db.livetask.LiveInfoDao liveInfoDao()
    {
        if (this._liveInfoDao == null) {
            if (this._liveInfoDao == null) {
                this._liveInfoDao = new com.yunke.home.model.db.livetask.LiveInfoDao_Impl(this);
            }
            return this._liveInfoDao;
        } else {
            return this._liveInfoDao;
        }
    }

    public com.yunke.home.model.db.livetask.LiveTaskDao liveTaskDao()
    {
        if (this._liveTaskDao == null) {
            if (this._liveTaskDao == null) {
                this._liveTaskDao = new com.yunke.home.model.db.livetask.LiveTaskDao_Impl(this);
            }
            return this._liveTaskDao;
        } else {
            return this._liveTaskDao;
        }
    }

    public com.yunke.home.model.db.livetask.TaskContentDao taskContentDao()
    {
        if (this._taskContentDao == null) {
            if (this._taskContentDao == null) {
                this._taskContentDao = new com.yunke.home.model.db.livetask.TaskContentDao_Impl(this);
            }
            return this._taskContentDao;
        } else {
            return this._taskContentDao;
        }
    }
}
