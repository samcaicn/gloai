package com.yunke.api.home.model;
public final class ScriptDao_Impl implements com.yunke.api.home.model.ScriptDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfScriptEntity;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByGoodsId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteById;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByRoomScriptId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateContent;

    public ScriptDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfScriptEntity = new com.yunke.api.home.model.ScriptDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdateContent = new com.yunke.api.home.model.ScriptDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteById = new com.yunke.api.home.model.ScriptDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteByGoodsId = new com.yunke.api.home.model.ScriptDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteByRoomScriptId = new com.yunke.api.home.model.ScriptDao_Impl$5(this, p2);
        return;
    }

    public static bridge synthetic androidx.room.RoomDatabase a(com.yunke.api.home.model.ScriptDao_Impl p0)
    {
        return p0.__db;
    }

    public static bridge synthetic androidx.room.EntityInsertionAdapter b(com.yunke.api.home.model.ScriptDao_Impl p0)
    {
        return p0.__insertionAdapterOfScriptEntity;
    }

    public static bridge synthetic androidx.room.SharedSQLiteStatement c(com.yunke.api.home.model.ScriptDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteByGoodsId;
    }

    public static bridge synthetic androidx.room.SharedSQLiteStatement d(com.yunke.api.home.model.ScriptDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteById;
    }

    public static bridge synthetic androidx.room.SharedSQLiteStatement e(com.yunke.api.home.model.ScriptDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteByRoomScriptId;
    }

    public static bridge synthetic androidx.room.SharedSQLiteStatement f(com.yunke.api.home.model.ScriptDao_Impl p0)
    {
        return p0.__preparedStmtOfUpdateContent;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public Object deleteByGoodsId(long p3, kotlin.coroutines.c p5)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.ScriptDao_Impl$9(this, p3), p5);
    }

    public Object deleteById(long p3, kotlin.coroutines.c p5)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.ScriptDao_Impl$8(this, p3), p5);
    }

    public Object deleteByRoomScriptId(long p3, kotlin.coroutines.c p5)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.ScriptDao_Impl$10(this, p3), p5);
    }

    public Object getAll(kotlin.coroutines.c p6)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.ScriptDao_Impl$17(this, androidx.room.RoomSQLiteQuery.acquire("SELECT `script_table`.`id` AS `id`, `script_table`.`goodsId` AS `goodsId`, `script_table`.`roomScriptId` AS `roomScriptId`, `script_table`.`content` AS `content`, `script_table`.`createTime` AS `createTime` FROM script_table ORDER BY createTime DESC", 0)), p6);
    }

    public Object getByGoodsId(long p3, kotlin.coroutines.c p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_table WHERE goodsId = ? ORDER BY createTime DESC", 1);
        v0_1.bindLong(1, p3);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.ScriptDao_Impl$11(this, v0_1), p5);
    }

    public Object getByGoodsIdPaged(long p5, int p7, int p8, kotlin.coroutines.c p9)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_table WHERE goodsId = ? ORDER BY createTime DESC LIMIT ? OFFSET ?", 3);
        v0_1.bindLong(1, p5);
        v0_1.bindLong(2, ((long) p8));
        v0_1.bindLong(3, ((long) p7));
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.ScriptDao_Impl$12(this, v0_1), p9);
    }

    public Object getByRoomScriptId(long p3, kotlin.coroutines.c p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_table WHERE roomScriptId = ? ORDER BY createTime DESC", 1);
        v0_1.bindLong(1, p3);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.ScriptDao_Impl$14(this, v0_1), p5);
    }

    public Object getByRoomScriptIdAndGoodsIdPaged(long p4, long p6, int p8, int p9, kotlin.coroutines.c p10)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_table WHERE roomScriptId = ? AND goodsId = ? ORDER BY createTime DESC LIMIT ? OFFSET ?", 4);
        v0_1.bindLong(1, p4);
        v0_1.bindLong(2, p6);
        v0_1.bindLong(3, ((long) p9));
        v0_1.bindLong(4, ((long) p8));
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.ScriptDao_Impl$15(this, v0_1), p10);
    }

    public Object getCountByGoodsId(long p3, kotlin.coroutines.c p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM script_table WHERE goodsId = ?", 1);
        v0_1.bindLong(1, p3);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.ScriptDao_Impl$13(this, v0_1), p5);
    }

    public Object getCountByRoomScriptIdAndGoodsId(long p4, long p6, kotlin.coroutines.c p8)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM script_table WHERE roomScriptId = ? AND goodsId = ?", 2);
        v0_1.bindLong(1, p4);
        v0_1.bindLong(2, p6);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.ScriptDao_Impl$16(this, v0_1), p8);
    }

    public Object insert(com.yunke.api.home.model.ScriptEntity p3, kotlin.coroutines.c p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.ScriptDao_Impl$6(this, p3), p4);
    }

    public Object updateContent(long p3, String p5, kotlin.coroutines.c p6)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.ScriptDao_Impl$7(this, p5, p3), p6);
    }
}
