package com.yunke.api.home.model;
public final class ScriptDatabase_Impl extends com.yunke.api.home.model.ScriptDatabase {
    private volatile com.yunke.api.home.model.LiveScriptDao _liveScriptDao;
    private volatile com.yunke.api.home.model.RemoteScriptDao _remoteScriptDao;
    private volatile com.yunke.api.home.model.RoomScriptGoodsDao _roomScriptGoodsDao;
    private volatile com.yunke.api.home.model.ScriptDao _scriptDao;

    public ScriptDatabase_Impl()
    {
        return;
    }

    public static synthetic java.util.List access$000(com.yunke.api.home.model.ScriptDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$100(com.yunke.api.home.model.ScriptDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic androidx.sqlite.db.SupportSQLiteDatabase access$202(com.yunke.api.home.model.ScriptDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.mDatabase = p1;
        return p1;
    }

    public static synthetic void access$300(com.yunke.api.home.model.ScriptDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.internalInitInvalidationTracker(p1);
        return;
    }

    public static synthetic java.util.List access$400(com.yunke.api.home.model.ScriptDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public void clearAllTables()
    {
        super.assertNotMainThread();
        androidx.sqlite.db.SupportSQLiteDatabase v2_1 = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            v2_1.execSQL("DELETE FROM `script_table`");
            v2_1.execSQL("DELETE FROM `live_script_table`");
            v2_1.execSQL("DELETE FROM `room_script_goods_table`");
            v2_1.execSQL("DELETE FROM `remote_script_table`");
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
        return new androidx.room.InvalidationTracker(this, new java.util.HashMap(0), new java.util.HashMap(0), new String[] {"script_table", "live_script_table", "room_script_goods_table", "remote_script_table"}));
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper createOpenHelper(androidx.room.DatabaseConfiguration p4)
    {
        return p4.sqliteOpenHelperFactory.create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.builder(p4.context).name(p4.name).callback(new androidx.room.RoomOpenHelper(p4, new com.yunke.api.home.model.ScriptDatabase_Impl$1(this, 1), "0125ae2672d9ec1c24aa1c846501b769", "2707188ff71914f70ca9048580643443")).build());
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
        this.put(com.yunke.api.home.model.ScriptDao, com.yunke.api.home.model.ScriptDao_Impl.getRequiredConverters());
        this.put(com.yunke.api.home.model.LiveScriptDao, com.yunke.api.home.model.LiveScriptDao_Impl.getRequiredConverters());
        this.put(com.yunke.api.home.model.RoomScriptGoodsDao, com.yunke.api.home.model.RoomScriptGoodsDao_Impl.getRequiredConverters());
        this.put(com.yunke.api.home.model.RemoteScriptDao, com.yunke.api.home.model.RemoteScriptDao_Impl.getRequiredConverters());
        return this;
    }

    public com.yunke.api.home.model.LiveScriptDao liveScriptDao()
    {
        if (this._liveScriptDao == null) {
            if (this._liveScriptDao == null) {
                this._liveScriptDao = new com.yunke.api.home.model.LiveScriptDao_Impl(this);
            }
            return this._liveScriptDao;
        } else {
            return this._liveScriptDao;
        }
    }

    public com.yunke.api.home.model.RemoteScriptDao remoteScriptDao()
    {
        if (this._remoteScriptDao == null) {
            if (this._remoteScriptDao == null) {
                this._remoteScriptDao = new com.yunke.api.home.model.RemoteScriptDao_Impl(this);
            }
            return this._remoteScriptDao;
        } else {
            return this._remoteScriptDao;
        }
    }

    public com.yunke.api.home.model.RoomScriptGoodsDao roomScriptGoodsDao()
    {
        if (this._roomScriptGoodsDao == null) {
            if (this._roomScriptGoodsDao == null) {
                this._roomScriptGoodsDao = new com.yunke.api.home.model.RoomScriptGoodsDao_Impl(this);
            }
            return this._roomScriptGoodsDao;
        } else {
            return this._roomScriptGoodsDao;
        }
    }

    public com.yunke.api.home.model.ScriptDao scriptDao()
    {
        if (this._scriptDao == null) {
            if (this._scriptDao == null) {
                this._scriptDao = new com.yunke.api.home.model.ScriptDao_Impl(this);
            }
            return this._scriptDao;
        } else {
            return this._scriptDao;
        }
    }
}
