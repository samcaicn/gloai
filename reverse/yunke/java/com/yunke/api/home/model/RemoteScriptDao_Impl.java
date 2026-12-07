package com.yunke.api.home.model;
public final class RemoteScriptDao_Impl implements com.yunke.api.home.model.RemoteScriptDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfRemoteScriptEntity;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByTaskId;

    public RemoteScriptDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfRemoteScriptEntity = new com.yunke.api.home.model.RemoteScriptDao_Impl$1(this, p2);
        this.__preparedStmtOfDeleteByTaskId = new com.yunke.api.home.model.RemoteScriptDao_Impl$2(this, p2);
        return;
    }

    public static bridge synthetic androidx.room.RoomDatabase a(com.yunke.api.home.model.RemoteScriptDao_Impl p0)
    {
        return p0.__db;
    }

    public static bridge synthetic androidx.room.EntityInsertionAdapter b(com.yunke.api.home.model.RemoteScriptDao_Impl p0)
    {
        return p0.__insertionAdapterOfRemoteScriptEntity;
    }

    public static bridge synthetic androidx.room.SharedSQLiteStatement c(com.yunke.api.home.model.RemoteScriptDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteByTaskId;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public Object deleteByTaskId(String p3, kotlin.coroutines.c p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.RemoteScriptDao_Impl$5(this, p3), p4);
    }

    public Object getByTaskId(String p4, kotlin.coroutines.c p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM remote_script_table WHERE taskId = ? ORDER BY `order` ASC", 1);
        v0_1.bindString(1, p4);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.RemoteScriptDao_Impl$6(this, v0_1), p5);
    }

    public Object getByTaskIdAndOrder(String p4, int p5, kotlin.coroutines.c p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM remote_script_table WHERE taskId = ? AND `order` = ? LIMIT 1", 2);
        v0_1.bindString(1, p4);
        v0_1.bindLong(2, ((long) p5));
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.RemoteScriptDao_Impl$8(this, v0_1), p6);
    }

    public Object getByTaskIdWithOffset(String p4, int p5, kotlin.coroutines.c p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM remote_script_table WHERE taskId = ? ORDER BY `order` ASC LIMIT 1 OFFSET ?", 2);
        v0_1.bindString(1, p4);
        v0_1.bindLong(2, ((long) p5));
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.RemoteScriptDao_Impl$7(this, v0_1), p6);
    }

    public Object getCountByTaskId(String p4, kotlin.coroutines.c p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM remote_script_table WHERE taskId = ?", 1);
        v0_1.bindString(1, p4);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.RemoteScriptDao_Impl$9(this, v0_1), p5);
    }

    public Object insert(com.yunke.api.home.model.RemoteScriptEntity p3, kotlin.coroutines.c p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.RemoteScriptDao_Impl$3(this, p3), p4);
    }

    public Object insertAll(java.util.List p3, kotlin.coroutines.c p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.RemoteScriptDao_Impl$4(this, p3), p4);
    }
}
