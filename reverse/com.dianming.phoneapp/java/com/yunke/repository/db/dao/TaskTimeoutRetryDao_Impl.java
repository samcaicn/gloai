package com.yunke.repository.db.dao;
public final class TaskTimeoutRetryDao_Impl implements com.yunke.repository.db.dao.TaskTimeoutRetryDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfTaskTimeoutRetryModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfTaskTimeoutRetryDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfTaskTimeoutRetryDelete_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfTaskTimeoutRetryUpdateRetryCount;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfTaskTimeoutRetryUpdateRetryCount_1;

    public TaskTimeoutRetryDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfTaskTimeoutRetryModel = new com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl$1(this, p2);
        this.__preparedStmtOfTaskTimeoutRetryUpdateRetryCount = new com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl$2(this, p2);
        this.__preparedStmtOfTaskTimeoutRetryUpdateRetryCount_1 = new com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl$3(this, p2);
        this.__preparedStmtOfTaskTimeoutRetryDelete = new com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl$4(this, p2);
        this.__preparedStmtOfTaskTimeoutRetryDelete_1 = new com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl$5(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void taskTimeoutRetryDelete(String p3, String p4, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfTaskTimeoutRetryDelete_1.acquire();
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
        if (p5 != null) {
            v0_2.bindString(3, p5);
        } else {
            v0_2.bindNull(3);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfTaskTimeoutRetryDelete_1.release(v0_2);
            return;
        } catch (Throwable v3_6) {
            this.__db.endTransaction();
            this.__preparedStmtOfTaskTimeoutRetryDelete_1.release(v0_2);
            throw v3_6;
        }
    }

    public void taskTimeoutRetryDelete(String p3, String p4, String p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfTaskTimeoutRetryDelete.acquire();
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
        if (p5 != null) {
            v0_2.bindString(3, p5);
        } else {
            v0_2.bindNull(3);
        }
        if (p6 != null) {
            v0_2.bindString(4, p6);
        } else {
            v0_2.bindNull(4);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfTaskTimeoutRetryDelete.release(v0_2);
            return;
        } catch (Throwable v3_7) {
            this.__db.endTransaction();
            this.__preparedStmtOfTaskTimeoutRetryDelete.release(v0_2);
            throw v3_7;
        }
    }

    public long taskTimeoutRetryInsert(com.yunke.repository.db.table.TaskTimeoutRetryModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfTaskTimeoutRetryModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public com.yunke.repository.db.table.TaskTimeoutRetryModel taskTimeoutRetryQuery(String p10, String p11, String p12)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from task_timeout_retry_table where userId=? and taskType=? and taskKey=?", 3);
        if (p10 != null) {
            v0_1.bindString(1, p10);
        } else {
            v0_1.bindNull(1);
        }
        if (p11) {
            v0_1.bindString(2, p11);
        } else {
            v0_1.bindNull(2);
        }
        if (p12 != null) {
            v0_1.bindString(3, p12);
        } else {
            v0_1.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TaskTimeoutRetryModel v12_1 = 0;
        android.database.Cursor v10_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            boolean v11_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "id");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "userId");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "taskType");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "taskCompleteBodyJson");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "retryCount");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "taskKey");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "taskFriendKey");
        } catch (boolean v11_18) {
            v10_3.close();
            v0_1.release();
            throw v11_18;
        }
        if (v10_3.moveToFirst()) {
            boolean v11_5;
            com.yunke.repository.db.table.TaskTimeoutRetryModel v7_2 = new com.yunke.repository.db.table.TaskTimeoutRetryModel();
            if (!v10_3.isNull(v11_3)) {
                v11_5 = Integer.valueOf(v10_3.getInt(v11_3));
            } else {
                v11_5 = 0;
            }
            boolean v11_7;
            v7_2.setId(v11_5);
            if (!v10_3.isNull(v1_2)) {
                v11_7 = v10_3.getString(v1_2);
            } else {
                v11_7 = 0;
            }
            boolean v11_9;
            v7_2.setUserId(v11_7);
            if (!v10_3.isNull(v2_1)) {
                v11_9 = v10_3.getString(v2_1);
            } else {
                v11_9 = 0;
            }
            boolean v11_11;
            v7_2.setTaskType(v11_9);
            if (!v10_3.isNull(v3_1)) {
                v11_11 = v10_3.getString(v3_1);
            } else {
                v11_11 = 0;
            }
            boolean v11_14;
            v7_2.setTaskCompleteBodyJson(v11_11);
            if (!v10_3.isNull(v4_1)) {
                v11_14 = Integer.valueOf(v10_3.getInt(v4_1));
            } else {
                v11_14 = 0;
            }
            boolean v11_16;
            v7_2.setRetryCount(v11_14);
            if (!v10_3.isNull(v5_1)) {
                v11_16 = v10_3.getString(v5_1);
            } else {
                v11_16 = 0;
            }
            v7_2.setTaskKey(v11_16);
            if (!v10_3.isNull(v6_1)) {
                v12_1 = v10_3.getString(v6_1);
            } else {
            }
            v7_2.setTaskFriendKey(v12_1);
            v12_1 = v7_2;
        }
        v10_3.close();
        v0_1.release();
        return v12_1;
    }

    public java.util.List taskTimeoutRetryQueryAll(String p11, int p12, int p13)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from task_timeout_retry_table where userId=? limit ? offset ?", 3);
        if (p11 != null) {
            v0_1.bindString(1, p11);
        } else {
            v0_1.bindNull(1);
        }
        v0_1.bindLong(2, ((long) p12));
        v0_1.bindLong(3, ((long) p13));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v11_4 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            Throwable v12_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "id");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "userId");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "taskType");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "taskCompleteBodyJson");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "retryCount");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "taskKey");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "taskFriendKey");
            java.util.ArrayList v7_1 = new java.util.ArrayList(v11_4.getCount());
        } catch (Throwable v12_1) {
            v11_4.close();
            v0_1.release();
            throw v12_1;
        }
        while (v11_4.moveToNext()) {
            String v9_4;
            com.yunke.repository.db.table.TaskTimeoutRetryModel v8_3 = new com.yunke.repository.db.table.TaskTimeoutRetryModel();
            if (!v11_4.isNull(v12_4)) {
                v9_4 = Integer.valueOf(v11_4.getInt(v12_4));
            } else {
                v9_4 = 0;
            }
            String v9_6;
            v8_3.setId(v9_4);
            if (!v11_4.isNull(v1_2)) {
                v9_6 = v11_4.getString(v1_2);
            } else {
                v9_6 = 0;
            }
            String v9_8;
            v8_3.setUserId(v9_6);
            if (!v11_4.isNull(v2_1)) {
                v9_8 = v11_4.getString(v2_1);
            } else {
                v9_8 = 0;
            }
            String v9_10;
            v8_3.setTaskType(v9_8);
            if (!v11_4.isNull(v3_1)) {
                v9_10 = v11_4.getString(v3_1);
            } else {
                v9_10 = 0;
            }
            String v9_13;
            v8_3.setTaskCompleteBodyJson(v9_10);
            if (!v11_4.isNull(v4_1)) {
                v9_13 = Integer.valueOf(v11_4.getInt(v4_1));
            } else {
                v9_13 = 0;
            }
            String v9_15;
            v8_3.setRetryCount(v9_13);
            if (!v11_4.isNull(v5_1)) {
                v9_15 = v11_4.getString(v5_1);
            } else {
                v9_15 = 0;
            }
            String v9_1;
            v8_3.setTaskKey(v9_15);
            if (!v11_4.isNull(v6_1)) {
                v9_1 = v11_4.getString(v6_1);
            } else {
                v9_1 = 0;
            }
            v8_3.setTaskFriendKey(v9_1);
            v7_1.add(v8_3);
        }
        v11_4.close();
        v0_1.release();
        return v7_1;
    }

    public long taskTimeoutRetryQueryCount(String p4, String p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select COUNT(*) from task_timeout_retry_table where userId=? and taskType=?", 2);
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        if (p5 != null) {
            v0_1.bindString(2, p5);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            long v1_2;
            if (!v4_3.moveToFirst()) {
                v1_2 = 0;
            } else {
                v1_2 = v4_3.getLong(0);
            }
        } catch (Throwable v5_3) {
            v4_3.close();
            v0_1.release();
            throw v5_3;
        }
        v4_3.close();
        v0_1.release();
        return v1_2;
    }

    public com.yunke.repository.db.table.TaskTimeoutRetryModel taskTimeoutRetryQueryFriend(String p9, String p10, String p11, String p12)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from task_timeout_retry_table where userId=? and taskType=? and taskKey=? and taskFriendKey=?", 4);
        if (p9 != null) {
            v0_1.bindString(1, p9);
        } else {
            v0_1.bindNull(1);
        }
        if (p10) {
            v0_1.bindString(2, p10);
        } else {
            v0_1.bindNull(2);
        }
        if (p11 != null) {
            v0_1.bindString(3, p11);
        } else {
            v0_1.bindNull(3);
        }
        if (p12 != 0) {
            v0_1.bindString(4, p12);
        } else {
            v0_1.bindNull(4);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TaskTimeoutRetryModel v11_1 = 0;
        android.database.Cursor v9_4 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            boolean v10_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "id");
            int v12_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "userId");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "taskType");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "taskCompleteBodyJson");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "retryCount");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "taskKey");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "taskFriendKey");
        } catch (boolean v10_1) {
            v9_4.close();
            v0_1.release();
            throw v10_1;
        }
        if (v9_4.moveToFirst()) {
            boolean v10_6;
            com.yunke.repository.db.table.TaskTimeoutRetryModel v6_2 = new com.yunke.repository.db.table.TaskTimeoutRetryModel();
            if (!v9_4.isNull(v10_4)) {
                v10_6 = Integer.valueOf(v9_4.getInt(v10_4));
            } else {
                v10_6 = 0;
            }
            boolean v10_8;
            v6_2.setId(v10_6);
            if (!v9_4.isNull(v12_2)) {
                v10_8 = v9_4.getString(v12_2);
            } else {
                v10_8 = 0;
            }
            boolean v10_10;
            v6_2.setUserId(v10_8);
            if (!v9_4.isNull(v1_2)) {
                v10_10 = v9_4.getString(v1_2);
            } else {
                v10_10 = 0;
            }
            boolean v10_12;
            v6_2.setTaskType(v10_10);
            if (!v9_4.isNull(v2_1)) {
                v10_12 = v9_4.getString(v2_1);
            } else {
                v10_12 = 0;
            }
            boolean v10_15;
            v6_2.setTaskCompleteBodyJson(v10_12);
            if (!v9_4.isNull(v3_1)) {
                v10_15 = Integer.valueOf(v9_4.getInt(v3_1));
            } else {
                v10_15 = 0;
            }
            boolean v10_17;
            v6_2.setRetryCount(v10_15);
            if (!v9_4.isNull(v4_1)) {
                v10_17 = v9_4.getString(v4_1);
            } else {
                v10_17 = 0;
            }
            v6_2.setTaskKey(v10_17);
            if (!v9_4.isNull(v5_1)) {
                v11_1 = v9_4.getString(v5_1);
            } else {
            }
            v6_2.setTaskFriendKey(v11_1);
            v11_1 = v6_2;
        }
        v9_4.close();
        v0_1.release();
        return v11_1;
    }

    public void taskTimeoutRetryUpdateRetryCount(int p5, String p6, String p7, String p8)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfTaskTimeoutRetryUpdateRetryCount_1.acquire();
        v0_2.bindLong(1, ((long) p5));
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        if (p7 != null) {
            v0_2.bindString(3, p7);
        } else {
            v0_2.bindNull(3);
        }
        if (p8 != null) {
            v0_2.bindString(4, p8);
        } else {
            v0_2.bindNull(4);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfTaskTimeoutRetryUpdateRetryCount_1.release(v0_2);
            return;
        } catch (Throwable v5_7) {
            this.__db.endTransaction();
            this.__preparedStmtOfTaskTimeoutRetryUpdateRetryCount_1.release(v0_2);
            throw v5_7;
        }
    }

    public void taskTimeoutRetryUpdateRetryCount(int p5, String p6, String p7, String p8, String p9)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfTaskTimeoutRetryUpdateRetryCount.acquire();
        v0_2.bindLong(1, ((long) p5));
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        if (p7 != null) {
            v0_2.bindString(3, p7);
        } else {
            v0_2.bindNull(3);
        }
        if (p8 != null) {
            v0_2.bindString(4, p8);
        } else {
            v0_2.bindNull(4);
        }
        if (p9 != null) {
            v0_2.bindString(5, p9);
        } else {
            v0_2.bindNull(5);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfTaskTimeoutRetryUpdateRetryCount.release(v0_2);
            return;
        } catch (Throwable v5_8) {
            this.__db.endTransaction();
            this.__preparedStmtOfTaskTimeoutRetryUpdateRetryCount.release(v0_2);
            throw v5_8;
        }
    }
}
