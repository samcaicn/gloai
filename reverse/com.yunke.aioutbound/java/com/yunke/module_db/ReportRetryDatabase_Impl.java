package com.yunke.module_db;
public final class ReportRetryDatabase_Impl extends com.yunke.module_db.ReportRetryDatabase {
    private volatile com.yunke.module_db.dao.PendingTaskSubStatusDao _pendingTaskSubStatusDao;
    private volatile com.yunke.module_db.dao.ReportStepRetryDao _reportStepRetryDao;

    public ReportRetryDatabase_Impl()
    {
        return;
    }

    public static synthetic java.util.List access$000(com.yunke.module_db.ReportRetryDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$100(com.yunke.module_db.ReportRetryDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$1000(com.yunke.module_db.ReportRetryDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$200(com.yunke.module_db.ReportRetryDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$300(com.yunke.module_db.ReportRetryDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$400(com.yunke.module_db.ReportRetryDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$500(com.yunke.module_db.ReportRetryDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic androidx.sqlite.db.SupportSQLiteDatabase access$602(com.yunke.module_db.ReportRetryDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.mDatabase = p1;
        return p1;
    }

    public static synthetic void access$700(com.yunke.module_db.ReportRetryDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.internalInitInvalidationTracker(p1);
        return;
    }

    public static synthetic java.util.List access$800(com.yunke.module_db.ReportRetryDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$900(com.yunke.module_db.ReportRetryDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public void clearAllTables()
    {
        super.assertNotMainThread();
        androidx.sqlite.db.SupportSQLiteDatabase v2_1 = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            v2_1.execSQL("DELETE FROM `report_step_retry`");
            v2_1.execSQL("DELETE FROM `pending_task_sub_status`");
            super.setTransactionSuccessful();
            super.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
        } catch (Throwable v3_1) {
            super.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!v2_1.inTransaction()) {
                v2_1.execSQL("VACUUM");
            }
            throw v3_1;
        }
        if (!v2_1.inTransaction()) {
            v2_1.execSQL("VACUUM");
        }
        return;
    }

    public androidx.room.InvalidationTracker createInvalidationTracker()
    {
        return new androidx.room.InvalidationTracker(this, new java.util.HashMap(0), new java.util.HashMap(0), new String[] {"report_step_retry", "pending_task_sub_status"}));
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper createOpenHelper(androidx.room.DatabaseConfiguration p4)
    {
        return p4.sqliteOpenHelperFactory.create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.builder(p4.context).name(p4.name).callback(new androidx.room.RoomOpenHelper(p4, new com.yunke.module_db.ReportRetryDatabase_Impl$1(this, 3), "da85bed33d411354d24e8f558513eeb0", "fa6890301fd46dae251c27f039985f7e")).build());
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
        this.put(com.yunke.module_db.dao.ReportStepRetryDao, com.yunke.module_db.dao.ReportStepRetryDao_Impl.getRequiredConverters());
        this.put(com.yunke.module_db.dao.PendingTaskSubStatusDao, com.yunke.module_db.dao.PendingTaskSubStatusDao_Impl.getRequiredConverters());
        return this;
    }

    public com.yunke.module_db.dao.PendingTaskSubStatusDao pendingTaskSubStatusDao()
    {
        if (this._pendingTaskSubStatusDao == null) {
            if (this._pendingTaskSubStatusDao == null) {
                this._pendingTaskSubStatusDao = new com.yunke.module_db.dao.PendingTaskSubStatusDao_Impl(this);
            }
            return this._pendingTaskSubStatusDao;
        } else {
            return this._pendingTaskSubStatusDao;
        }
    }

    public com.yunke.module_db.dao.ReportStepRetryDao reportStepRetryDao()
    {
        if (this._reportStepRetryDao == null) {
            if (this._reportStepRetryDao == null) {
                this._reportStepRetryDao = new com.yunke.module_db.dao.ReportStepRetryDao_Impl(this);
            }
            return this._reportStepRetryDao;
        } else {
            return this._reportStepRetryDao;
        }
    }
}
