package com.yunke.tts.db;
public final class TTSCacheDatabase_Impl extends com.yunke.tts.db.TTSCacheDatabase {
    public volatile com.yunke.tts.db.dao.TTSCacheDao d;

    public TTSCacheDatabase_Impl()
    {
        return;
    }

    public static synthetic java.util.List f(com.yunke.tts.db.TTSCacheDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List g(com.yunke.tts.db.TTSCacheDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic androidx.sqlite.db.SupportSQLiteDatabase h(com.yunke.tts.db.TTSCacheDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.mDatabase = p1;
        return p1;
    }

    public static synthetic void i(com.yunke.tts.db.TTSCacheDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.internalInitInvalidationTracker(p1);
        return;
    }

    public static synthetic java.util.List j(com.yunke.tts.db.TTSCacheDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public void clearAllTables()
    {
        super.assertNotMainThread();
        androidx.sqlite.db.SupportSQLiteDatabase v2_1 = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            v2_1.execSQL("DELETE FROM `tts_cache`");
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
        return new androidx.room.InvalidationTracker(this, new java.util.HashMap(0), new java.util.HashMap(0), new String[] {"tts_cache"}));
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper createOpenHelper(androidx.room.DatabaseConfiguration p4)
    {
        return p4.sqliteOpenHelperFactory.create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.builder(p4.context).name(p4.name).callback(new androidx.room.RoomOpenHelper(p4, new com.yunke.tts.db.TTSCacheDatabase_Impl$a(this, 3), "b6d77fa6eb773ff268678d5b0862f4ad", "b6398ec8b4832d601c48111d006978ba")).build());
    }

    public com.yunke.tts.db.dao.TTSCacheDao e()
    {
        if (this.d == null) {
            if (this.d == null) {
                this.d = new p3.a(this);
            }
            return this.d;
        } else {
            return this.d;
        }
    }

    public java.util.List getAutoMigrations(java.util.Map p1)
    {
        this = new java.util.ArrayList;
        this();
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
        this.put(com.yunke.tts.db.dao.TTSCacheDao, p3.a.h());
        return this;
    }
}
