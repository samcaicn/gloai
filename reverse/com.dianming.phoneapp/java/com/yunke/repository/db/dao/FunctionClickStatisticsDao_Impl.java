package com.yunke.repository.db.dao;
public final class FunctionClickStatisticsDao_Impl implements com.yunke.repository.db.dao.FunctionClickStatisticsDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfFunctionClickStatisticsModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfFunctionClickStatisticsModel_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteIfBeforeTime;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteRecordsBeforeTime;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfIncrementCancelCount;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfIncrementClickCountUpdate;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfIncrementErrorCount;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfIncrementSuccessCount;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfFunctionClickStatisticsModel;

    public FunctionClickStatisticsDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfFunctionClickStatisticsModel = new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$1(this, p2);
        this.__insertionAdapterOfFunctionClickStatisticsModel_1 = new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$2(this, p2);
        this.__updateAdapterOfFunctionClickStatisticsModel = new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$3(this, p2);
        this.__preparedStmtOfIncrementClickCountUpdate = new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$4(this, p2);
        this.__preparedStmtOfIncrementSuccessCount = new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$5(this, p2);
        this.__preparedStmtOfIncrementErrorCount = new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$6(this, p2);
        this.__preparedStmtOfIncrementCancelCount = new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$7(this, p2);
        this.__preparedStmtOfDelete = new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$8(this, p2);
        this.__preparedStmtOfDeleteIfBeforeTime = new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$9(this, p2);
        this.__preparedStmtOfDeleteRecordsBeforeTime = new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$10(this, p2);
        return;
    }

    public static synthetic Object a(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p0, int p1, String p2, long p3, String p5, kotlin.coroutines.Continuation p6)
    {
        p0.getClass();
        return com.yunke.repository.db.dao.FunctionClickStatisticsDao$DefaultImpls.incrementClickCount(p0, p1, p2, p3, p5, p6);
    }

    static bridge synthetic androidx.room.RoomDatabase b(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p0)
    {
        return p0.__db;
    }

    static bridge synthetic androidx.room.EntityInsertionAdapter c(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p0)
    {
        return p0.__insertionAdapterOfFunctionClickStatisticsModel;
    }

    static bridge synthetic androidx.room.EntityInsertionAdapter d(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p0)
    {
        return p0.__insertionAdapterOfFunctionClickStatisticsModel_1;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement e(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p0)
    {
        return p0.__preparedStmtOfDelete;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement f(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteIfBeforeTime;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement g(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteRecordsBeforeTime;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement h(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p0)
    {
        return p0.__preparedStmtOfIncrementCancelCount;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement i(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p0)
    {
        return p0.__preparedStmtOfIncrementClickCountUpdate;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement j(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p0)
    {
        return p0.__preparedStmtOfIncrementErrorCount;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement k(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p0)
    {
        return p0.__preparedStmtOfIncrementSuccessCount;
    }

    static bridge synthetic androidx.room.EntityDeletionOrUpdateAdapter l(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p0)
    {
        return p0.__updateAdapterOfFunctionClickStatisticsModel;
    }

    public Object delete(int p8, String p9, String p10, String p11, kotlin.coroutines.Continuation p12)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$18(this, p8, p9, p10, p11), p12);
    }

    public Object deleteIfBeforeTime(int p10, String p11, String p12, long p13, String p15, kotlin.coroutines.Continuation p16)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$19(this, p10, p11, p12, p13, p15), p16);
    }

    public Object deleteRecordsBeforeTime(long p3, String p5, kotlin.coroutines.Continuation p6)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$20(this, p3, p5), p6);
    }

    public Object getAll(kotlin.coroutines.Continuation p6)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$24(this, androidx.room.RoomSQLiteQuery.acquire("SELECT `function_click_statistics_table`.`recordDate` AS `recordDate`, `function_click_statistics_table`.`clickType` AS `clickType`, `function_click_statistics_table`.`userId` AS `userId`, `function_click_statistics_table`.`functionKey` AS `functionKey`, `function_click_statistics_table`.`clickCount` AS `clickCount`, `function_click_statistics_table`.`taskOnSuccess` AS `taskOnSuccess`, `function_click_statistics_table`.`taskOnError` AS `taskOnError`, `function_click_statistics_table`.`taskOnCancel` AS `taskOnCancel`, `function_click_statistics_table`.`createTime` AS `createTime`, `function_click_statistics_table`.`updateTime` AS `updateTime` FROM function_click_statistics_table", 0)), p6);
    }

    public Object getByClickTypeKeyAndDate(int p6, String p7, String p8, String p9, kotlin.coroutines.Continuation p10)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM function_click_statistics_table WHERE clickType = ? AND functionKey = ? AND recordDate = ? AND userId = ?", 4);
        v0_1.bindLong(1, ((long) p6));
        if (p7 != null) {
            v0_1.bindString(2, p7);
        } else {
            v0_1.bindNull(2);
        }
        if (p8 != null) {
            v0_1.bindString(3, p8);
        } else {
            v0_1.bindNull(3);
        }
        if (p9 != 0) {
            v0_1.bindString(4, p9);
        } else {
            v0_1.bindNull(4);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$21(this, v0_1), p10);
    }

    public Object getLatestRecord(String p4, kotlin.coroutines.Continuation p5)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM function_click_statistics_table WHERE userId = ? ORDER BY updateTime DESC LIMIT 1", 1);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$22(this, v0_2), p5);
    }

    public Object getLatestRecordByClickType(int p6, String p7, kotlin.coroutines.Continuation p8)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM function_click_statistics_table WHERE clickType = ? AND userId = ? ORDER BY updateTime DESC LIMIT 1", 2);
        v0_2.bindLong(1, ((long) p6));
        if (p7 != null) {
            v0_2.bindString(2, p7);
        } else {
            v0_2.bindNull(2);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$23(this, v0_2), p8);
    }

    public Object getPendingUploadCount(long p4, String p6, kotlin.coroutines.Continuation p7)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM function_click_statistics_table WHERE updateTime < ? AND userId = ?", 2);
        v0_2.bindLong(1, p4);
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$26(this, v0_2), p7);
    }

    public Object getRecordsBeforeTime(long p4, String p6, kotlin.coroutines.Continuation p7)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM function_click_statistics_table WHERE updateTime < ? AND userId = ? ORDER BY updateTime ASC", 2);
        v0_2.bindLong(1, p4);
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$25(this, v0_2), p7);
    }

    public Object incrementCancelCount(int p9, String p10, long p11, String p13, kotlin.coroutines.Continuation p14)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$17(this, p11, p9, p10, p13), p14);
    }

    public Object incrementClickCount(int p9, String p10, long p11, String p13, kotlin.coroutines.Continuation p14)
    {
        return androidx.room.RoomDatabaseKt.withTransaction(this.__db, new com.yunke.repository.db.dao.a(this, p9, p10, p11, p13), p14);
    }

    public Object incrementClickCountUpdate(int p9, String p10, long p11, String p13, kotlin.coroutines.Continuation p14)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$14(this, p11, p9, p10, p13), p14);
    }

    public Object incrementErrorCount(int p9, String p10, long p11, String p13, kotlin.coroutines.Continuation p14)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$16(this, p11, p9, p10, p13), p14);
    }

    public Object incrementSuccessCount(int p9, String p10, long p11, String p13, kotlin.coroutines.Continuation p14)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$15(this, p11, p9, p10, p13), p14);
    }

    public Object insertIfAbsent(com.yunke.repository.db.table.FunctionClickStatisticsModel p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$12(this, p3), p4);
    }

    public Object insertOrUpdate(com.yunke.repository.db.table.FunctionClickStatisticsModel p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$11(this, p3), p4);
    }

    public Object update(com.yunke.repository.db.table.FunctionClickStatisticsModel p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl$13(this, p3), p4);
    }
}
