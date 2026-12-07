package com.yunke.home.model.db.livetask;
public final class TaskContentDao_Impl implements com.yunke.home.model.db.livetask.TaskContentDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfRemoveTaskByTaskId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfRemoveTodayPreStartTask;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfStopByUser;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateStatus;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateStatusByLiveTaskId;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfTaskContent;

    public TaskContentDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__db = p4;
        this.__preparedStmtOfUpdateStatus = new com.yunke.home.model.db.livetask.TaskContentDao_Impl$1(this, p4);
        this.__preparedStmtOfUpdateStatusByLiveTaskId = new com.yunke.home.model.db.livetask.TaskContentDao_Impl$2(this, p4);
        this.__preparedStmtOfStopByUser = new com.yunke.home.model.db.livetask.TaskContentDao_Impl$3(this, p4);
        this.__preparedStmtOfRemoveTodayPreStartTask = new com.yunke.home.model.db.livetask.TaskContentDao_Impl$4(this, p4);
        this.__preparedStmtOfRemoveTaskByTaskId = new com.yunke.home.model.db.livetask.TaskContentDao_Impl$5(this, p4);
        this.__upsertionAdapterOfTaskContent = new androidx.room.EntityUpsertionAdapter(new com.yunke.home.model.db.livetask.TaskContentDao_Impl$6(this, p4), new com.yunke.home.model.db.livetask.TaskContentDao_Impl$7(this, p4));
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public java.util.List getErrorTask(long p26, long p28)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM TASK_CONTENT WHERE status = 1 AND startTime<? and taskId != ? order by startTime desc limit 10", 2);
        v1_1.bindLong(1, p26);
        v1_1.bindLong(2, p28);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "taskId");
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "liveTaskId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "startTime");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "endTime");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "duration");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "status");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "livePlatform");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "content");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v0_4) {
            v2_2.close();
            v1_1.release();
            throw v0_4;
        }
        while (v2_2.moveToNext()) {
            v10_1.add(new com.yunke.home.model.db.livetask.TaskContent(v2_2.getLong(v0_3), v2_2.getString(v3_2), v2_2.getLong(v4_1), v2_2.getLong(v5_1), v2_2.getLong(v6_1), v2_2.getInt(v7_1), v2_2.getInt(v8_1), v2_2.getString(v9_1)));
        }
        v2_2.close();
        v1_1.release();
        return v10_1;
    }

    public int getExecutedTaskCount(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT count(taskId) FROM TASK_CONTENT WHERE status = 2 or endTime <=? order by startTime ASC", 1);
        v0_1.bindLong(1, p3);
        this.__db.assertNotSuspendingTransaction();
        int v4 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_1.moveToFirst()) {
                v4 = v2_1.getInt(0);
            }
        } catch (Throwable v3_2) {
            v2_1.close();
            v0_1.release();
            throw v3_2;
        }
        v2_1.close();
        v0_1.release();
        return v4;
    }

    public com.yunke.home.model.db.livetask.TaskContent getInWindowNotStartedTask(long p26)
    {
        androidx.room.RoomSQLiteQuery v3_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM TASK_CONTENT WHERE status = 0 AND startTime <= ? AND endTime > ? ORDER BY startTime ASC LIMIT 1", 2);
        v3_1.bindLong(1, p26);
        v3_1.bindLong(2, p26);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.home.model.db.livetask.TaskContent v2 = 0;
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "taskId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "liveTaskId");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "startTime");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "endTime");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "duration");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "status");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "livePlatform");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "content");
        } catch (Throwable v0_4) {
            v1_2.close();
            v3_1.release();
            throw v0_4;
        }
        if (v1_2.moveToFirst()) {
            v2 = new com.yunke.home.model.db.livetask.TaskContent(v1_2.getLong(v0_3), v1_2.getString(v4_1), v1_2.getLong(v5_1), v1_2.getLong(v6_1), v1_2.getLong(v7_1), v1_2.getInt(v8_1), v1_2.getInt(v9_1), v1_2.getString(v10_1));
        }
        v1_2.close();
        v3_1.release();
        return v2;
    }

    public Long getNotPreExecuteTaskIdByTaskId(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT taskId FROM TASK_CONTENT WHERE taskId=? AND status != 0", 1);
        v0_1.bindLong(1, p3);
        this.__db.assertNotSuspendingTransaction();
        Long v4 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_1.moveToFirst()) {
                if (!v2_1.isNull(0)) {
                    v4 = Long.valueOf(v2_1.getLong(0));
                } else {
                }
            }
        } catch (long v3_2) {
            v2_1.close();
            v0_1.release();
            throw v3_2;
        }
        v2_1.close();
        v0_1.release();
        return v4;
    }

    public com.yunke.home.model.db.livetask.TaskContent getPreStartTask(long p26)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM TASK_CONTENT WHERE status = 0 AND startTime > ? ORDER BY startTime ASC LIMIT 1", 1);
        v1_1.bindLong(1, p26);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.home.model.db.livetask.TaskContent v3_0 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "taskId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "liveTaskId");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "startTime");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "endTime");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "duration");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "livePlatform");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "content");
        } catch (Throwable v0_3) {
            v2_1.close();
            v1_1.release();
            throw v0_3;
        }
        if (v2_1.moveToFirst()) {
            v3_0 = new com.yunke.home.model.db.livetask.TaskContent(v2_1.getLong(v0_2), v2_1.getString(v4_1), v2_1.getLong(v5_1), v2_1.getLong(v6_1), v2_1.getLong(v7_1), v2_1.getInt(v8_1), v2_1.getInt(v9_1), v2_1.getString(v10_1));
        }
        v2_1.close();
        v1_1.release();
        return v3_0;
    }

    public int getPreStartTaskCount(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT count(taskId) FROM TASK_CONTENT WHERE status = 0 AND startTime>? ", 1);
        v0_1.bindLong(1, p3);
        this.__db.assertNotSuspendingTransaction();
        int v4 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_1.moveToFirst()) {
                v4 = v2_1.getInt(0);
            }
        } catch (Throwable v3_2) {
            v2_1.close();
            v0_1.release();
            throw v3_2;
        }
        v2_1.close();
        v0_1.release();
        return v4;
    }

    public java.util.List getPreStartTaskList(long p26)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM TASK_CONTENT WHERE status = 0 AND startTime>? order by startTime ASC", 1);
        v1_1.bindLong(1, p26);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "taskId");
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "liveTaskId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "startTime");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "endTime");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "duration");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "livePlatform");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "content");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (Throwable v0_3) {
            v2_1.close();
            v1_1.release();
            throw v0_3;
        }
        while (v2_1.moveToNext()) {
            v10_1.add(new com.yunke.home.model.db.livetask.TaskContent(v2_1.getLong(v0_2), v2_1.getString(v3_2), v2_1.getLong(v4_1), v2_1.getLong(v5_1), v2_1.getLong(v6_1), v2_1.getInt(v7_1), v2_1.getInt(v8_1), v2_1.getString(v9_1)));
        }
        v2_1.close();
        v1_1.release();
        return v10_1;
    }

    public Long getStopTaskIdByTaskId(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT taskId FROM TASK_CONTENT WHERE taskId=? AND status = 2", 1);
        v0_1.bindLong(1, p3);
        this.__db.assertNotSuspendingTransaction();
        Long v4 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_1.moveToFirst()) {
                if (!v2_1.isNull(0)) {
                    v4 = Long.valueOf(v2_1.getLong(0));
                } else {
                }
            }
        } catch (long v3_2) {
            v2_1.close();
            v0_1.release();
            throw v3_2;
        }
        v2_1.close();
        v0_1.release();
        return v4;
    }

    public com.yunke.home.model.db.livetask.TaskContent getTaskContent(long p26)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM TASK_CONTENT WHERE taskId=?", 1);
        v1_1.bindLong(1, p26);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.home.model.db.livetask.TaskContent v3_0 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "taskId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "liveTaskId");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "startTime");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "endTime");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "duration");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "livePlatform");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "content");
        } catch (Throwable v0_3) {
            v2_1.close();
            v1_1.release();
            throw v0_3;
        }
        if (v2_1.moveToFirst()) {
            v3_0 = new com.yunke.home.model.db.livetask.TaskContent(v2_1.getLong(v0_2), v2_1.getString(v4_1), v2_1.getLong(v5_1), v2_1.getLong(v6_1), v2_1.getLong(v7_1), v2_1.getInt(v8_1), v2_1.getInt(v9_1), v2_1.getString(v10_1));
        }
        v2_1.close();
        v1_1.release();
        return v3_0;
    }

    public void removeTaskByTaskId(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfRemoveTaskByTaskId.acquire();
        v0_2.bindLong(1, p3);
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v3_2) {
                this.__db.endTransaction();
                throw v3_2;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfRemoveTaskByTaskId;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfRemoveTaskByTaskId.release(v0_2);
            throw v3_4;
        }
    }

    public void removeTodayPreStartTask()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfRemoveTodayPreStartTask.acquire();
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v1_0) {
                this.__db.endTransaction();
                throw v1_0;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfRemoveTodayPreStartTask;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v1_2) {
            this.__preparedStmtOfRemoveTodayPreStartTask.release(v0_2);
            throw v1_2;
        }
    }

    public void stopByUser(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfStopByUser.acquire();
        v0_2.bindLong(1, p3);
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v3_2) {
                this.__db.endTransaction();
                throw v3_2;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfStopByUser;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfStopByUser.release(v0_2);
            throw v3_4;
        }
    }

    public void updateStatus(long p5, int p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateStatus.acquire();
        v0_2.bindLong(1, ((long) p7));
        v0_2.bindLong(2, p5);
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v5_3) {
                this.__db.endTransaction();
                throw v5_3;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfUpdateStatus;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v5_5) {
            this.__preparedStmtOfUpdateStatus.release(v0_2);
            throw v5_5;
        }
    }

    public void updateStatusByLiveTaskId(String p5, int p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateStatusByLiveTaskId.acquire();
        v0_2.bindLong(1, ((long) p6));
        v0_2.bindString(2, p5);
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v5_3) {
                this.__db.endTransaction();
                throw v5_3;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfUpdateStatusByLiveTaskId;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v5_5) {
            this.__preparedStmtOfUpdateStatusByLiveTaskId.release(v0_2);
            throw v5_5;
        }
    }

    public void upsert(com.yunke.home.model.db.livetask.TaskContent p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__upsertionAdapterOfTaskContent.upsert(p2);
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
