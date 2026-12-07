package com.yunke.home.model.db.goods;
public abstract class GoodsDatabase extends androidx.room.RoomDatabase {
    public static final com.yunke.home.model.db.goods.GoodsDatabase$Companion Companion = None;
    private static final String DB_NAME = "yk_goods.db";
    private static volatile com.yunke.home.model.db.goods.GoodsDatabase instance;

    static GoodsDatabase()
    {
        com.yunke.home.model.db.goods.GoodsDatabase.Companion = new com.yunke.home.model.db.goods.GoodsDatabase$Companion(0);
        return;
    }

    public GoodsDatabase()
    {
        return;
    }

    public static final synthetic com.yunke.home.model.db.goods.GoodsDatabase access$getInstance$cp()
    {
        return com.yunke.home.model.db.goods.GoodsDatabase.instance;
    }

    public static final synthetic void access$setInstance$cp(com.yunke.home.model.db.goods.GoodsDatabase p0)
    {
        com.yunke.home.model.db.goods.GoodsDatabase.instance = p0;
        return;
    }

    public static final com.yunke.home.model.db.goods.GoodsDatabase getInstance()
    {
        return com.yunke.home.model.db.goods.GoodsDatabase.Companion.getInstance();
    }

    public abstract com.yunke.home.model.db.goods.GoodsDao goodsDao();
}
