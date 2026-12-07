package com.yunke.home.model.db.goods;
public final class GoodsDao_Impl implements com.yunke.home.model.db.goods.GoodsDao {
    private final androidx.room.RoomDatabase __db;
    private final com.yunke.home.model.db.goods.GoodsConverters __goodsConverters;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfGoodsEntity;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteById;

    public GoodsDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__goodsConverters = new com.yunke.home.model.db.goods.GoodsConverters();
        this.__db = p2;
        this.__insertionAdapterOfGoodsEntity = new com.yunke.home.model.db.goods.GoodsDao_Impl$1(this, p2);
        this.__preparedStmtOfDeleteById = new com.yunke.home.model.db.goods.GoodsDao_Impl$2(this, p2);
        return;
    }

    public static bridge synthetic androidx.room.RoomDatabase a(com.yunke.home.model.db.goods.GoodsDao_Impl p0)
    {
        return p0.__db;
    }

    public static bridge synthetic com.yunke.home.model.db.goods.GoodsConverters b(com.yunke.home.model.db.goods.GoodsDao_Impl p0)
    {
        return p0.__goodsConverters;
    }

    public static bridge synthetic androidx.room.EntityInsertionAdapter c(com.yunke.home.model.db.goods.GoodsDao_Impl p0)
    {
        return p0.__insertionAdapterOfGoodsEntity;
    }

    public static bridge synthetic androidx.room.SharedSQLiteStatement d(com.yunke.home.model.db.goods.GoodsDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteById;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public Object deleteById(long p3, kotlin.coroutines.c p5)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.home.model.db.goods.GoodsDao_Impl$4(this, p3), p5);
    }

    public Object getAll(kotlin.coroutines.c p6)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.home.model.db.goods.GoodsDao_Impl$5(this, androidx.room.RoomSQLiteQuery.acquire("SELECT `goods_table`.`id` AS `id`, `goods_table`.`name` AS `name`, `goods_table`.`price` AS `price`, `goods_table`.`originPrice` AS `originPrice`, `goods_table`.`mainPicPaths` AS `mainPicPaths`, `goods_table`.`detailPicPaths` AS `detailPicPaths`, `goods_table`.`goodsUrl` AS `goodsUrl`, `goods_table`.`firstCategory` AS `firstCategory`, `goods_table`.`secondCategory` AS `secondCategory`, `goods_table`.`saleTips` AS `saleTips`, `goods_table`.`discounts` AS `discounts`, `goods_table`.`salesGuarantee` AS `salesGuarantee`, `goods_table`.`createTime` AS `createTime` FROM goods_table ORDER BY createTime DESC", 0)), p6);
    }

    public Object getById(long p3, kotlin.coroutines.c p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM goods_table WHERE id = ?", 1);
        v0_1.bindLong(1, p3);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.home.model.db.goods.GoodsDao_Impl$8(this, v0_1), p5);
    }

    public Object getCount(kotlin.coroutines.c p6)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.home.model.db.goods.GoodsDao_Impl$7(this, androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM goods_table", 0)), p6);
    }

    public Object getPage(int p6, int p7, kotlin.coroutines.c p8)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM goods_table ORDER BY createTime DESC LIMIT ? OFFSET ?", 2);
        v0_1.bindLong(1, ((long) p7));
        v0_1.bindLong(2, ((long) p6));
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.home.model.db.goods.GoodsDao_Impl$6(this, v0_1), p8);
    }

    public Object insert(com.yunke.home.model.db.goods.GoodsEntity p3, kotlin.coroutines.c p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.home.model.db.goods.GoodsDao_Impl$3(this, p3), p4);
    }
}
