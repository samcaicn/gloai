package com.yunke.module_db.dao;
public final class ReportStepRetryDao_Impl implements com.yunke.module_db.dao.ReportStepRetryDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfReportStepRetryRecord;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteOldSuccess;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateStatus;

    public ReportStepRetryDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfReportStepRetryRecord = new com.yunke.module_db.dao.ReportStepRetryDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdateStatus = new com.yunke.module_db.dao.ReportStepRetryDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteOldSuccess = new com.yunke.module_db.dao.ReportStepRetryDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteAll = new com.yunke.module_db.dao.ReportStepRetryDao_Impl$4(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public int deleteAll()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            Throwable v1_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v3_1 = this.__preparedStmtOfDeleteAll;
            v3_1.release(v0_2);
            return v1_2;
        } catch (Throwable v1_0) {
            v3_1.__db.endTransaction();
            v3_1.__preparedStmtOfDeleteAll.release(v0_2);
            throw v1_0;
        }
    }

    public int deleteOldSuccess(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteOldSuccess.acquire();
        v0_2.bindLong(1, p3);
        this.__db.beginTransaction();
        try {
            Throwable v3_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfDeleteOldSuccess;
            v2_1.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfDeleteOldSuccess.release(v0_2);
            throw v3_2;
        }
    }

    public long insert(com.yunke.module_db.bean.ReportStepRetryRecord p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfReportStepRetryRecord.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public java.util.List queryPending(int p30)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM report_step_retry WHERE status = 0 ORDER BY create_time DESC LIMIT ?", 1);
        v1_1.bindLong(1, ((long) p30));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "report_id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_action_id");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "step");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "retry_count");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "payload");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "last_error");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "create_time");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "update_time");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (Throwable v0_4) {
            v2_1.close();
            v1_1.release();
            throw v0_4;
        }
        while (v2_1.moveToNext()) {
            String v18;
            long v16 = v2_1.getLong(v0_3);
            if (!v2_1.isNull(v4_1)) {
                v18 = v2_1.getString(v4_1);
            } else {
                v18 = 0;
            }
            String v19;
            if (!v2_1.isNull(v5_1)) {
                v19 = v2_1.getString(v5_1);
            } else {
                v19 = 0;
            }
            String v20;
            if (!v2_1.isNull(v6_1)) {
                v20 = v2_1.getString(v6_1);
            } else {
                v20 = 0;
            }
            String v23;
            int v21 = v2_1.getInt(v7_1);
            int v22 = v2_1.getInt(v8_1);
            if (!v2_1.isNull(v9_1)) {
                v23 = v2_1.getString(v9_1);
            } else {
                v23 = 0;
            }
            String v24;
            if (!v2_1.isNull(v10_1)) {
                v24 = v2_1.getString(v10_1);
            } else {
                v24 = 0;
            }
            v13_1.add(new com.yunke.module_db.bean.ReportStepRetryRecord(v16, v18, v19, v20, v21, v22, v23, v24, v2_1.getLong(v11_1), v2_1.getLong(v12_1)));
        }
        v2_1.close();
        v1_1.release();
        return v13_1;
    }

    public int updateStatus(long p5, int p7, int p8, String p9, long p10)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateStatus.acquire();
        v0_2.bindLong(1, ((long) p7));
        v0_2.bindLong(2, ((long) p8));
        if (p9 != null) {
            v0_2.bindString(3, p9);
        } else {
            v0_2.bindNull(3);
        }
        v0_2.bindLong(4, p10);
        v0_2.bindLong(5, p5);
        this.__db.beginTransaction();
        try {
            Throwable v5_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v4_1 = this.__preparedStmtOfUpdateStatus;
            v4_1.release(v0_2);
            return v5_2;
        } catch (Throwable v5_3) {
            v4_1.__db.endTransaction();
            v4_1.__preparedStmtOfUpdateStatus.release(v0_2);
            throw v5_3;
        }
    }
}
