package com.yunke.tts.db;
public final class TTSPhraseDatabase_Impl extends com.yunke.tts.db.TTSPhraseDatabase {
    public volatile com.yunke.tts.db.dao.TTSPhraseDao b;

    public TTSPhraseDatabase_Impl()
    {
        return;
    }

    public static synthetic java.util.List d(com.yunke.tts.db.TTSPhraseDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List e(com.yunke.tts.db.TTSPhraseDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic androidx.sqlite.db.SupportSQLiteDatabase f(com.yunke.tts.db.TTSPhraseDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.mDatabase = p1;
        return p1;
    }

    public static synthetic void g(com.yunke.tts.db.TTSPhraseDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.internalInitInvalidationTracker(p1);
        return;
    }

    public static synthetic java.util.List h(com.yunke.tts.db.TTSPhraseDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public com.yunke.tts.db.dao.TTSPhraseDao c()
    {
        if (this.b == null) {
            if (this.b == null) {
                this.b = new p3.b(this);
            }
            return this.b;
        } else {
            return this.b;
        }
    }

    public void clearAllTables()
    {
        super.assertNotMainThread();
        androidx.sqlite.db.SupportSQLiteDatabase v2_1 = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            v2_1.execSQL("DELETE FROM `tts_phrase`");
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
        return new androidx.room.InvalidationTracker(this, new java.util.HashMap(0), new java.util.HashMap(0), new String[] {"tts_phrase"}));
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper createOpenHelper(androidx.room.DatabaseConfiguration p4)
    {
        return p4.sqliteOpenHelperFactory.create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.builder(p4.context).name(p4.name).callback(new androidx.room.RoomOpenHelper(p4, new com.yunke.tts.db.TTSPhraseDatabase_Impl$a(this, 1), "72d0d70fff0cc2cc86c1d62016a31077", "ac3758251f05e29a46ea9ded59e25853")).build());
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
        this.put(com.yunke.tts.db.dao.TTSPhraseDao, p3.b.l());
        return this;
    }
}
