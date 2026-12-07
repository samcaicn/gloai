package com.yunke.module_db.dao;
public final class PendingTaskSubStatusDao_Impl implements com.yunke.module_db.dao.PendingTaskSubStatusDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfPendingTaskSubStatusRecord;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByTaskSubAndKind;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByTaskSubAndPhone;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateOutcome;

    public PendingTaskSubStatusDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfPendingTaskSubStatusRecord = new com.yunke.module_db.dao.PendingTaskSubStatusDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdateOutcome = new com.yunke.module_db.dao.PendingTaskSubStatusDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteByTaskSubAndPhone = new com.yunke.module_db.dao.PendingTaskSubStatusDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteByTaskSubAndKind = new com.yunke.module_db.dao.PendingTaskSubStatusDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteAll = new com.yunke.module_db.dao.PendingTaskSubStatusDao_Impl$5(this, p2);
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

    public int deleteByTaskSubAndKind(String p4, int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteByTaskSubAndKind.acquire();
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        v0_2.bindLong(2, ((long) p5));
        this.__db.beginTransaction();
        try {
            Throwable v4_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v3_1 = this.__preparedStmtOfDeleteByTaskSubAndKind;
            v3_1.release(v0_2);
            return v4_2;
        } catch (Throwable v4_3) {
            v3_1.__db.endTransaction();
            v3_1.__preparedStmtOfDeleteByTaskSubAndKind.release(v0_2);
            throw v4_3;
        }
    }

    public int deleteByTaskSubAndPhone(String p3, String p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteByTaskSubAndPhone.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfDeleteByTaskSubAndPhone;
            v2_1.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfDeleteByTaskSubAndPhone.release(v0_2);
            throw v3_3;
        }
    }

    public long insert(com.yunke.module_db.bean.PendingTaskSubStatusRecord p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfPendingTaskSubStatusRecord.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public com.yunke.module_db.bean.PendingTaskSubStatusRecord queryByTaskSubAndPhone(String p30, String p31)
    {
        androidx.room.RoomSQLiteQuery v3_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM pending_task_sub_status WHERE task_sub_id = ? AND cellphone = ? LIMIT 1", 2);
        if (p30 != null) {
            v3_1.bindString(1, p30);
        } else {
            v3_1.bindNull(1);
        }
        if (p31 != null) {
            v3_1.bindString(2, p31);
        } else {
            v3_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.module_db.bean.PendingTaskSubStatusRecord v2_0 = 0;
        android.database.Cursor v4_0 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            int v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "_id");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "task_sub_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "cellphone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "update_time");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "kind");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "connected");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "unconnected_times");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "last_call_time");
        } catch (int v0_8) {
            v4_0.close();
            v3_1.release();
            throw v0_8;
        }
        if (v4_0.moveToFirst()) {
            String v18;
            long v16 = v4_0.getLong(v0_3);
            if (!v4_0.isNull(v6_1)) {
                v18 = v4_0.getString(v6_1);
            } else {
                v18 = 0;
            }
            if (!v4_0.isNull(v7_1)) {
                v2_0 = v4_0.getString(v7_1);
            }
            int v19 = v2_0;
            int v25;
            long v20 = v4_0.getLong(v8_1);
            long v22 = v4_0.getLong(v9_1);
            int v24 = v4_0.getInt(v10_1);
            if (v4_0.getInt(v11_1) == 0) {
                v25 = 0;
            } else {
                v25 = 1;
            }
            v2_0 = new com.yunke.module_db.bean.PendingTaskSubStatusRecord(v16, v18, v19, v20, v22, v24, v25, v4_0.getInt(v12_1), v4_0.getLong(v13_1));
        }
        v4_0.close();
        v3_1.release();
        return v2_0;
    }

    public java.util.List queryByTaskSubId(String p31)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM pending_task_sub_status WHERE task_sub_id = ?", 1);
        if (p31 != null) {
            v2_1.bindString(1, p31);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "_id");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "task_sub_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "cellphone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "update_time");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "kind");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "connected");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "unconnected_times");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "last_call_time");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_4) {
            v5.close();
            v2_1.release();
            throw v0_4;
        }
        while (v5.moveToNext()) {
            String v19;
            long v17 = v5.getLong(v0_3);
            if (!v5.isNull(v6_1)) {
                v19 = v5.getString(v6_1);
            } else {
                v19 = 0;
            }
            String v20;
            if (!v5.isNull(v7_1)) {
                v20 = v5.getString(v7_1);
            } else {
                v20 = 0;
            }
            int v26;
            long v21 = v5.getLong(v8_1);
            long v23 = v5.getLong(v9_1);
            int v25 = v5.getInt(v10_1);
            if (v5.getInt(v11_1) == 0) {
                v26 = 0;
            } else {
                v26 = 1;
            }
            v14_1.add(new com.yunke.module_db.bean.PendingTaskSubStatusRecord(v17, v19, v20, v21, v23, v25, v26, v5.getInt(v12_1), v5.getLong(v13_1)));
        }
        v5.close();
        v2_1.release();
        return v14_1;
    }

    public int updateOutcome(String p5, String p6, int p7, boolean p8, int p9, long p10, long p12)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateOutcome.acquire();
        v0_2.bindLong(1, ((long) p7));
        v0_2.bindLong(2, ((long) p8));
        v0_2.bindLong(3, ((long) p9));
        v0_2.bindLong(4, p10);
        v0_2.bindLong(5, p12);
        if (p5 != null) {
            v0_2.bindString(6, p5);
        } else {
            v0_2.bindNull(6);
        }
        if (p6 != null) {
            v0_2.bindString(7, p6);
        } else {
            v0_2.bindNull(7);
        }
        this.__db.beginTransaction();
        try {
            Throwable v5_3 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v4_1 = this.__preparedStmtOfUpdateOutcome;
            v4_1.release(v0_2);
            return v5_3;
        } catch (Throwable v5_4) {
            v4_1.__db.endTransaction();
            v4_1.__preparedStmtOfUpdateOutcome.release(v0_2);
            throw v5_4;
        }
    }
}
