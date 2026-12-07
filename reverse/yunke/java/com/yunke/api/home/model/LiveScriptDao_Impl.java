package com.yunke.api.home.model;
public final class LiveScriptDao_Impl implements com.yunke.api.home.model.LiveScriptDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfLiveScriptEntity;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteById;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateScript;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateTime;

    public LiveScriptDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfLiveScriptEntity = new com.yunke.api.home.model.LiveScriptDao_Impl$1(this, p2);
        this.__preparedStmtOfDeleteById = new com.yunke.api.home.model.LiveScriptDao_Impl$2(this, p2);
        this.__preparedStmtOfUpdateTime = new com.yunke.api.home.model.LiveScriptDao_Impl$3(this, p2);
        this.__preparedStmtOfUpdateScript = new com.yunke.api.home.model.LiveScriptDao_Impl$4(this, p2);
        return;
    }

    public static bridge synthetic androidx.room.RoomDatabase a(com.yunke.api.home.model.LiveScriptDao_Impl p0)
    {
        return p0.__db;
    }

    public static bridge synthetic androidx.room.EntityInsertionAdapter b(com.yunke.api.home.model.LiveScriptDao_Impl p0)
    {
        return p0.__insertionAdapterOfLiveScriptEntity;
    }

    public static bridge synthetic androidx.room.SharedSQLiteStatement c(com.yunke.api.home.model.LiveScriptDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteById;
    }

    public static bridge synthetic androidx.room.SharedSQLiteStatement d(com.yunke.api.home.model.LiveScriptDao_Impl p0)
    {
        return p0.__preparedStmtOfUpdateScript;
    }

    public static bridge synthetic androidx.room.SharedSQLiteStatement e(com.yunke.api.home.model.LiveScriptDao_Impl p0)
    {
        return p0.__preparedStmtOfUpdateTime;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public Object count(kotlin.coroutines.c p6)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.LiveScriptDao_Impl$10(this, androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM live_script_table", 0)), p6);
    }

    public Object deleteById(long p3, kotlin.coroutines.c p5)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.LiveScriptDao_Impl$6(this, p3), p5);
    }

    public Object getById(long p3, kotlin.coroutines.c p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM live_script_table WHERE id = ?", 1);
        v0_1.bindLong(1, p3);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.LiveScriptDao_Impl$11(this, v0_1), p5);
    }

    public Object getPaged(int p6, int p7, kotlin.coroutines.c p8)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM live_script_table ORDER BY updateTime DESC LIMIT ? OFFSET ?", 2);
        v0_1.bindLong(1, ((long) p6));
        v0_1.bindLong(2, ((long) p7));
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.api.home.model.LiveScriptDao_Impl$9(this, v0_1), p8);
    }

    public Object insert(com.yunke.api.home.model.LiveScriptEntity p3, kotlin.coroutines.c p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.LiveScriptDao_Impl$5(this, p3), p4);
    }

    public Object updateScript(long p13, String p15, String p16, String p17, String p18, String p19, long p20, kotlin.coroutines.c p22)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.LiveScriptDao_Impl$8(this, p15, p16, p17, p18, p19, p20, p13), p22);
    }

    public Object updateTime(long p8, long p10, kotlin.coroutines.c p12)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.api.home.model.LiveScriptDao_Impl$7(this, p10, p8), p12);
    }
}
