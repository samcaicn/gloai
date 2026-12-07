package com.yunke.home.model.db.goods;
public final class GoodsDatabase_Impl extends com.yunke.home.model.db.goods.GoodsDatabase {
    private volatile com.yunke.home.model.db.goods.GoodsDao _goodsDao;

    public GoodsDatabase_Impl()
    {
        return;
    }

    public static synthetic java.util.List access$000(com.yunke.home.model.db.goods.GoodsDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$100(com.yunke.home.model.db.goods.GoodsDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic androidx.sqlite.db.SupportSQLiteDatabase access$202(com.yunke.home.model.db.goods.GoodsDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.mDatabase = p1;
        return p1;
    }

    public static synthetic void access$300(com.yunke.home.model.db.goods.GoodsDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.internalInitInvalidationTracker(p1);
        return;
    }

    public static synthetic java.util.List access$400(com.yunke.home.model.db.goods.GoodsDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public void clearAllTables()
    {
        super.assertNotMainThread();
        androidx.sqlite.db.SupportSQLiteDatabase v2_1 = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            v2_1.execSQL("DELETE FROM `goods_table`");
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
        return new androidx.room.InvalidationTracker(this, new java.util.HashMap(0), new java.util.HashMap(0), new String[] {"goods_table"}));
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper createOpenHelper(androidx.room.DatabaseConfiguration p4)
    {
        return p4.sqliteOpenHelperFactory.create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.builder(p4.context).name(p4.name).callback(new androidx.room.RoomOpenHelper(p4, new com.yunke.home.model.db.goods.GoodsDatabase_Impl$1(this, 1), "cc23e006d6216a5a7b004a063862e624", "9ca25c027f53f41f0fc9e26ebc6739ad")).build());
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
        this.put(com.yunke.home.model.db.goods.GoodsDao, com.yunke.home.model.db.goods.GoodsDao_Impl.getRequiredConverters());
        return this;
    }

    public com.yunke.home.model.db.goods.GoodsDao goodsDao()
    {
        if (this._goodsDao == null) {
            if (this._goodsDao == null) {
                this._goodsDao = new com.yunke.home.model.db.goods.GoodsDao_Impl(this);
            }
            return this._goodsDao;
        } else {
            return this._goodsDao;
        }
    }
}
