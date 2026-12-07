package com.yunke.api.home.model;
public final class RoomScriptGoodsDao_Impl implements com.yunke.api.home.model.RoomScriptGoodsDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfRoomScriptGoodsEntity;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByRoomScriptId;

    public RoomScriptGoodsDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfRoomScriptGoodsEntity = new com.yunke.api.home.model.RoomScriptGoodsDao_Impl$1(this, p2);
        this.__preparedStmtOfDelete = new com.yunke.api.home.model.RoomScriptGoodsDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteByRoomScriptId = new com.yunke.api.home.model.RoomScriptGoodsDao_Impl$3(this, p2);
        return;
    }

    public static bridge synthetic androidx.room.RoomDatabase a(com.yunke.api.home.model.RoomScriptGoodsDao_Impl p0)
    {
        return p0.__db;
    }

    public static bridge synthetic androidx.room.EntityInsertionAdapter b(com.yunke.api.home.model.RoomScriptGoodsDao_Impl p0)
    {
        return p0.__insertionAdapterOfRoomScriptGoodsEntity;
    }

    public static bridge synthetic androidx.room.SharedSQLiteStatement c(com.yunke.api.home.model.RoomScriptGoodsDao_Impl p0)
    {
        return p0.__preparedStmtOfDelete;
    }

    public static bridge synthetic androidx.room.SharedSQLiteStatement d(com.yunke.api.home.model.RoomScriptGoodsDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteByRoomScriptId;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public Object delete(long p8, long p10, kotlin.coroutines.c p12)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.RoomScriptGoodsDao_Impl$5(this, p8, p10), p12);
    }

    public Object deleteByRoomScriptId(long p3, kotlin.coroutines.c p5)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.RoomScriptGoodsDao_Impl$6(this, p3), p5);
    }

    public Object getGoodsIdsByRoomScriptId(long p3, kotlin.coroutines.c p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT goodsId FROM room_script_goods_table WHERE roomScriptId = ? ORDER BY sortOrder ASC", 1);
        v0_1.bindLong(1, p3);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.RoomScriptGoodsDao_Impl$7(this, v0_1), p5);
    }

    public Object insert(com.yunke.api.home.model.RoomScriptGoodsEntity p3, kotlin.coroutines.c p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.RoomScriptGoodsDao_Impl$4(this, p3), p4);
    }
}
