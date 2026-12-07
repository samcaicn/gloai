package com.yunke.module_db.dao;
public final class YunkePushExecutedMsgDao_Impl implements com.yunke.module_db.dao.YunkePushExecutedMsgDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfYunkePushExecutedMsgRecord;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteOlderThan;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteOldest;

    public YunkePushExecutedMsgDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfYunkePushExecutedMsgRecord = new com.yunke.module_db.dao.YunkePushExecutedMsgDao_Impl$1(this, p2);
        this.__preparedStmtOfDeleteOlderThan = new com.yunke.module_db.dao.YunkePushExecutedMsgDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteOldest = new com.yunke.module_db.dao.YunkePushExecutedMsgDao_Impl$3(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public int countByUser(String p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM yunke_push_executed_msg WHERE user_id = ?", 1);
        if (p3 != null) {
            v0_1.bindString(1, p3);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        int v1_1 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_1.moveToFirst()) {
                v1_1 = v2_1.getInt(0);
            }
        } catch (Throwable v3_3) {
            v2_1.close();
            v0_1.release();
            throw v3_3;
        }
        v2_1.close();
        v0_1.release();
        return v1_1;
    }

    public int deleteOlderThan(String p3, long p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteOlderThan.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        v0_2.bindLong(2, p4);
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfDeleteOlderThan;
            v2_1.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfDeleteOlderThan.release(v0_2);
            throw v3_3;
        }
    }

    public int deleteOldest(String p4, int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteOldest.acquire();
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
            androidx.room.SharedSQLiteStatement v3_1 = this.__preparedStmtOfDeleteOldest;
            v3_1.release(v0_2);
            return v4_2;
        } catch (Throwable v4_3) {
            v3_1.__db.endTransaction();
            v3_1.__preparedStmtOfDeleteOldest.release(v0_2);
            throw v4_3;
        }
    }

    public java.util.List loadByUser(String p10, int p11)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM yunke_push_executed_msg WHERE user_id = ? ORDER BY executed_at ASC LIMIT ?", 2);
        if (p10 != null) {
            v0_1.bindString(1, p10);
        } else {
            v0_1.bindNull(1);
        }
        v0_1.bindLong(2, ((long) p11));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v9_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            Throwable v10_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_2, "user_id");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_2, "msg_id");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_2, "executed_at");
            java.util.ArrayList v3_1 = new java.util.ArrayList(v9_2.getCount());
        } catch (Throwable v10_5) {
            v9_2.close();
            v0_1.release();
            throw v10_5;
        }
        while (v9_2.moveToNext()) {
            String v4_3;
            if (!v9_2.isNull(v10_4)) {
                v4_3 = v9_2.getString(v10_4);
            } else {
                v4_3 = 0;
            }
            String v5_1;
            if (!v9_2.isNull(v1_2)) {
                v5_1 = v9_2.getString(v1_2);
            } else {
                v5_1 = 0;
            }
            v3_1.add(new com.yunke.module_db.bean.YunkePushExecutedMsgRecord(v4_3, v5_1, v9_2.getLong(v2_1)));
        }
        v9_2.close();
        v0_1.release();
        return v3_1;
    }

    public void upsert(com.yunke.module_db.bean.YunkePushExecutedMsgRecord p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfYunkePushExecutedMsgRecord.insert(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }

    public void upsertAll(java.util.List p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfYunkePushExecutedMsgRecord.insert(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }
}
