package com.yunke.module_db;
public final class YunkePushMsgDatabase_Impl extends com.yunke.module_db.YunkePushMsgDatabase {
    private volatile com.yunke.module_db.dao.YunkePushExecutedMsgDao _yunkePushExecutedMsgDao;

    public YunkePushMsgDatabase_Impl()
    {
        return;
    }

    public static synthetic java.util.List access$000(com.yunke.module_db.YunkePushMsgDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$100(com.yunke.module_db.YunkePushMsgDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$1000(com.yunke.module_db.YunkePushMsgDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$200(com.yunke.module_db.YunkePushMsgDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$300(com.yunke.module_db.YunkePushMsgDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$400(com.yunke.module_db.YunkePushMsgDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$500(com.yunke.module_db.YunkePushMsgDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic androidx.sqlite.db.SupportSQLiteDatabase access$602(com.yunke.module_db.YunkePushMsgDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.mDatabase = p1;
        return p1;
    }

    public static synthetic void access$700(com.yunke.module_db.YunkePushMsgDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.internalInitInvalidationTracker(p1);
        return;
    }

    public static synthetic java.util.List access$800(com.yunke.module_db.YunkePushMsgDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$900(com.yunke.module_db.YunkePushMsgDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public void clearAllTables()
    {
        super.assertNotMainThread();
        androidx.sqlite.db.SupportSQLiteDatabase v2_1 = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            v2_1.execSQL("DELETE FROM `yunke_push_executed_msg`");
            super.setTransactionSuccessful();
            super.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
        } catch (Throwable v3_0) {
            super.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!v2_1.inTransaction()) {
                v2_1.execSQL("VACUUM");
            }
            throw v3_0;
        }
        if (!v2_1.inTransaction()) {
            v2_1.execSQL("VACUUM");
        }
        return;
    }

    public androidx.room.InvalidationTracker createInvalidationTracker()
    {
        return new androidx.room.InvalidationTracker(this, new java.util.HashMap(0), new java.util.HashMap(0), new String[] {"yunke_push_executed_msg"}));
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper createOpenHelper(androidx.room.DatabaseConfiguration p4)
    {
        return p4.sqliteOpenHelperFactory.create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.builder(p4.context).name(p4.name).callback(new androidx.room.RoomOpenHelper(p4, new com.yunke.module_db.YunkePushMsgDatabase_Impl$1(this, 1), "a1e5ba33a7e267b032b5891ae38a5701", "a069fc5379a8456f1d3cb3c855a6d963")).build());
    }

    public com.yunke.module_db.dao.YunkePushExecutedMsgDao executedMsgDao()
    {
        if (this._yunkePushExecutedMsgDao == null) {
            if (this._yunkePushExecutedMsgDao == null) {
                this._yunkePushExecutedMsgDao = new com.yunke.module_db.dao.YunkePushExecutedMsgDao_Impl(this);
            }
            return this._yunkePushExecutedMsgDao;
        } else {
            return this._yunkePushExecutedMsgDao;
        }
    }

    public java.util.List getAutoMigrations(java.util.Map p1)
    {
        java.util.List v0_1 = new androidx.room.migration.Migration[0];
        return java.util.Arrays.asList(v0_1);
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
        this.put(com.yunke.module_db.dao.YunkePushExecutedMsgDao, com.yunke.module_db.dao.YunkePushExecutedMsgDao_Impl.getRequiredConverters());
        return this;
    }
}
