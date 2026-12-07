package com.yunke.repository.db.dao;
public final class DailyExecutionFrequencyDao_Impl implements com.yunke.repository.db.dao.DailyExecutionFrequencyDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfDailyExecutionFrequencyModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfRestAddBatchCount;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfRestAddSearchBatchCount;

    public DailyExecutionFrequencyDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfDailyExecutionFrequencyModel = new com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl$1(this, p2);
        this.__preparedStmtOfDeleteAll = new com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl$2(this, p2);
        this.__preparedStmtOfRestAddBatchCount = new com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl$3(this, p2);
        this.__preparedStmtOfRestAddSearchBatchCount = new com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl$4(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void deleteAll()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(v0_2);
            throw v1_2;
        }
    }

    public com.yunke.repository.db.table.DailyExecutionFrequencyModel getDailyExecutionFrequencyByType(String p28, String p29)
    {
        androidx.room.RoomSQLiteQuery v3_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM daily_execution_frequency_table WHERE type = ? AND wechatId = ?", 2);
        if (p28 != null) {
            v3_1.bindString(1, p28);
        } else {
            v3_1.bindNull(1);
        }
        if (p29 != null) {
            v3_1.bindString(2, p29);
        } else {
            v3_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.DailyExecutionFrequencyModel v4_1 = 0;
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            com.yunke.repository.db.DataConverters v0_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "wechatId");
            com.yunke.repository.db.DataConverters v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "type");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "dayCount");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "hourCount");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "batchCount");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "searchHourCount");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "searchBatchCount");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "lastHourTime");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "lastDayTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "lastBatchTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "updateTime");
        } catch (com.yunke.repository.db.DataConverters v0_4) {
            v2_2.close();
            v3_1.release();
            throw v0_4;
        }
        if (v2_2.moveToFirst()) {
            String v16;
            if (!v2_2.isNull(v0_9)) {
                v16 = v2_2.getString(v0_9);
            } else {
                v16 = 0;
            }
            String v17;
            if (!v2_2.isNull(v5_4)) {
                v17 = v2_2.getString(v5_4);
            } else {
                v17 = 0;
            }
            com.yunke.repository.db.DataConverters v0_14;
            int v18 = v2_2.getInt(v6_1);
            int v19 = v2_2.getInt(v7_1);
            int v20 = v2_2.getInt(v8_1);
            int v21 = v2_2.getInt(v9_1);
            int v22 = v2_2.getInt(v10_1);
            if (!v2_2.isNull(v11_1)) {
                v0_14 = Long.valueOf(v2_2.getLong(v11_1));
            } else {
                v0_14 = 0;
            }
            com.yunke.repository.db.DataConverters v0_16;
            java.util.Date v23 = this.__dataConverters.fromTimestamp(v0_14);
            if (!v2_2.isNull(v12_1)) {
                v0_16 = Long.valueOf(v2_2.getLong(v12_1));
            } else {
                v0_16 = 0;
            }
            com.yunke.repository.db.DataConverters v0_2;
            java.util.Date v24 = this.__dataConverters.fromTimestamp(v0_16);
            if (!v2_2.isNull(v13_1)) {
                v0_2 = Long.valueOf(v2_2.getLong(v13_1));
            } else {
                v0_2 = 0;
            }
            java.util.Date v25 = this.__dataConverters.fromTimestamp(v0_2);
            if (!v2_2.isNull(v14_1)) {
                v4_1 = Long.valueOf(v2_2.getLong(v14_1));
            } else {
            }
            v4_1 = new com.yunke.repository.db.table.DailyExecutionFrequencyModel(v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, this.__dataConverters.fromTimestamp(v4_1));
        }
        v2_2.close();
        v3_1.release();
        return v4_1;
    }

    public void insert(com.yunke.repository.db.table.DailyExecutionFrequencyModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfDailyExecutionFrequencyModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public void restAddBatchCount(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfRestAddBatchCount.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfRestAddBatchCount.release(v0_2);
            return;
        } catch (Throwable v3_4) {
            this.__db.endTransaction();
            this.__preparedStmtOfRestAddBatchCount.release(v0_2);
            throw v3_4;
        }
    }

    public void restAddSearchBatchCount(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfRestAddSearchBatchCount.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfRestAddSearchBatchCount.release(v0_2);
            return;
        } catch (Throwable v3_4) {
            this.__db.endTransaction();
            this.__preparedStmtOfRestAddSearchBatchCount.release(v0_2);
            throw v3_4;
        }
    }
}
