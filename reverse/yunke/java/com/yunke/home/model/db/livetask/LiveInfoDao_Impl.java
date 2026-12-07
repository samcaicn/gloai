package com.yunke.home.model.db.livetask;
public final class LiveInfoDao_Impl implements com.yunke.home.model.db.livetask.LiveInfoDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfLiveInfoEntity;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateStatus;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateStatusByLiveTaskId;

    public LiveInfoDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfLiveInfoEntity = new com.yunke.home.model.db.livetask.LiveInfoDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdateStatus = new com.yunke.home.model.db.livetask.LiveInfoDao_Impl$2(this, p2);
        this.__preparedStmtOfUpdateStatusByLiveTaskId = new com.yunke.home.model.db.livetask.LiveInfoDao_Impl$3(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public Long getNotPreExecuteTaskIdByTaskId(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT taskId FROM live_info WHERE taskId=? AND status != 0", 1);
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

    public com.yunke.home.model.db.livetask.LiveInfoEntity getTaskById(long p26)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM LIVE_INFO WHERE taskId=?", 1);
        v1_1.bindLong(1, p26);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.home.model.db.livetask.LiveInfoEntity v3_0 = 0;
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
            v3_0 = new com.yunke.home.model.db.livetask.LiveInfoEntity(v2_1.getLong(v0_2), v2_1.getString(v4_1), v2_1.getLong(v5_1), v2_1.getLong(v6_1), v2_1.getLong(v7_1), v2_1.getInt(v8_1), v2_1.getInt(v9_1), v2_1.getString(v10_1));
        }
        v2_1.close();
        v1_1.release();
        return v3_0;
    }

    public Long hasTask(long p4, long p6, long p8)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT taskId FROM live_info WHERE status = 0 and startTime > ? and ((? between startTime and endTime) or (? between startTime and endTime) or (? <= startTime and ? >= endTime))  limit 1", 5);
        v0_1.bindLong(1, p8);
        v0_1.bindLong(2, p4);
        v0_1.bindLong(3, p6);
        v0_1.bindLong(4, p4);
        v0_1.bindLong(5, p6);
        this.__db.assertNotSuspendingTransaction();
        Long v5 = 0;
        android.database.Cursor v3_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v3_2.moveToFirst()) {
                if (!v3_2.isNull(0)) {
                    v5 = Long.valueOf(v3_2.getLong(0));
                } else {
                }
            }
        } catch (long v4_4) {
            v3_2.close();
            v0_1.release();
            throw v4_4;
        }
        v3_2.close();
        v0_1.release();
        return v5;
    }

    public void insert(com.yunke.home.model.db.livetask.LiveInfoEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfLiveInfoEntity.insert(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }

    public java.util.List queryTaskByStatus(int p26)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM live_info WHERE status =? order by startTime desc", 1);
        v1_1.bindLong(1, ((long) p26));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "taskId");
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "liveTaskId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "startTime");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "endTime");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "duration");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "livePlatform");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "content");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (Throwable v0_4) {
            v2_1.close();
            v1_1.release();
            throw v0_4;
        }
        while (v2_1.moveToNext()) {
            v10_1.add(new com.yunke.home.model.db.livetask.LiveInfoEntity(v2_1.getLong(v0_3), v2_1.getString(v3_2), v2_1.getLong(v4_1), v2_1.getLong(v5_1), v2_1.getLong(v6_1), v2_1.getInt(v7_1), v2_1.getInt(v8_1), v2_1.getString(v9_1)));
        }
        v2_1.close();
        v1_1.release();
        return v10_1;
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
}
