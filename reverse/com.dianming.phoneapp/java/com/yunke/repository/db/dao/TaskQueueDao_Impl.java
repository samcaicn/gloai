package com.yunke.repository.db.dao;
public final class TaskQueueDao_Impl implements com.yunke.repository.db.dao.TaskQueueDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfTaskQueueModel;
    private final com.yunke.repository.db.ListConverters __listConverters;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteTaskKey;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteTaskKey_1;

    public TaskQueueDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__listConverters = new com.yunke.repository.db.ListConverters();
        this.__db = p2;
        this.__insertionAdapterOfTaskQueueModel = new com.yunke.repository.db.dao.TaskQueueDao_Impl$1(this, p2);
        this.__preparedStmtOfDeleteTaskKey = new com.yunke.repository.db.dao.TaskQueueDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteTaskKey_1 = new com.yunke.repository.db.dao.TaskQueueDao_Impl$3(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.ListConverters a(com.yunke.repository.db.dao.TaskQueueDao_Impl p0)
    {
        return p0.__listConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public int deleteTaskKey(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteTaskKey_1.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteTaskKey_1.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteTaskKey_1.release(v0_2);
            throw v3_2;
        }
    }

    public int deleteTaskKey(String p3, String p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteTaskKey.acquire();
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
            this.__preparedStmtOfDeleteTaskKey.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteTaskKey.release(v0_2);
            throw v3_3;
        }
    }

    public java.util.List queryTaskAll(String p13)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from task_queue_table where userId=?", 1);
        if (p13 != null) {
            v0_1.bindString(1, p13);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v13_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            Throwable v1_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "id");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "userId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "taskKey");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "taskType");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "taskEntity");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "sendPeople");
            java.util.ArrayList v8_1 = new java.util.ArrayList(v13_1.getCount());
        } catch (Throwable v1_4) {
            v13_1.close();
            v0_1.release();
            throw v1_4;
        }
        while (v13_1.moveToNext()) {
            java.util.List v10_2;
            com.yunke.repository.db.table.TaskQueueModel v9_3 = new com.yunke.repository.db.table.TaskQueueModel();
            v9_3.setId(v13_1.getInt(v1_3));
            if (!v13_1.isNull(v3_1)) {
                v10_2 = v13_1.getString(v3_1);
            } else {
                v10_2 = 0;
            }
            java.util.List v10_4;
            v9_3.setUserId(v10_2);
            if (!v13_1.isNull(v4_1)) {
                v10_4 = v13_1.getString(v4_1);
            } else {
                v10_4 = 0;
            }
            java.util.List v10_6;
            v9_3.setTaskKey(v10_4);
            if (!v13_1.isNull(v5_1)) {
                v10_6 = v13_1.getString(v5_1);
            } else {
                v10_6 = 0;
            }
            java.util.List v10_8;
            v9_3.setTaskType(v10_6);
            if (!v13_1.isNull(v6_1)) {
                v10_8 = v13_1.getString(v6_1);
            } else {
                v10_8 = 0;
            }
            java.util.List v10_10;
            v9_3.setTaskEntity(v10_8);
            if (!v13_1.isNull(v7_1)) {
                v10_10 = v13_1.getString(v7_1);
            } else {
                v10_10 = 0;
            }
            java.util.List v10_11;
            if (v10_10 != null) {
                v10_11 = this.__listConverters.fromString(v10_10);
            } else {
                v10_11 = 0;
            }
            v9_3.setSendPeople(v10_11);
            v8_1.add(v9_3);
        }
        v13_1.close();
        v0_1.release();
        return v8_1;
    }

    public com.yunke.repository.db.table.TaskQueueModel queryTaskKey(String p9, String p10)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from task_queue_table where userId=? and taskKey =?", 2);
        if (p9 != null) {
            v0_1.bindString(1, p9);
        } else {
            v0_1.bindNull(1);
        }
        if (p10 != null) {
            v0_1.bindString(2, p10);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TaskQueueModel v1_1 = 0;
        android.database.Cursor v9_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            String v10_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_3, "id");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_3, "userId");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_3, "taskKey");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_3, "taskType");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_3, "taskEntity");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_3, "sendPeople");
        } catch (String v10_15) {
            v9_3.close();
            v0_1.release();
            throw v10_15;
        }
        if (v9_3.moveToFirst()) {
            String v10_6;
            com.yunke.repository.db.table.TaskQueueModel v7_2 = new com.yunke.repository.db.table.TaskQueueModel();
            v7_2.setId(v9_3.getInt(v10_3));
            if (!v9_3.isNull(v2_1)) {
                v10_6 = v9_3.getString(v2_1);
            } else {
                v10_6 = 0;
            }
            String v10_8;
            v7_2.setUserId(v10_6);
            if (!v9_3.isNull(v3_1)) {
                v10_8 = v9_3.getString(v3_1);
            } else {
                v10_8 = 0;
            }
            String v10_10;
            v7_2.setTaskKey(v10_8);
            if (!v9_3.isNull(v4_1)) {
                v10_10 = v9_3.getString(v4_1);
            } else {
                v10_10 = 0;
            }
            String v10_12;
            v7_2.setTaskType(v10_10);
            if (!v9_3.isNull(v5_1)) {
                v10_12 = v9_3.getString(v5_1);
            } else {
                v10_12 = 0;
            }
            String v10_14;
            v7_2.setTaskEntity(v10_12);
            if (!v9_3.isNull(v6_1)) {
                v10_14 = v9_3.getString(v6_1);
            } else {
                v10_14 = 0;
            }
            if (v10_14 != null) {
                v1_1 = this.__listConverters.fromString(v10_14);
            } else {
            }
            v7_2.setSendPeople(v1_1);
            v1_1 = v7_2;
        }
        v9_3.close();
        v0_1.release();
        return v1_1;
    }

    public long taskQueueInsert(com.yunke.repository.db.table.TaskQueueModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfTaskQueueModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }
}
