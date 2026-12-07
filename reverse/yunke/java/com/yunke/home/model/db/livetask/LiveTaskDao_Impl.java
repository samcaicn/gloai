package com.yunke.home.model.db.livetask;
public final class LiveTaskDao_Impl implements com.yunke.home.model.db.livetask.LiveTaskDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfCleanLiveTask;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfCleanLiveTaskByStartTime;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfCleanLiveTaskDetail;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfCleanLiveTaskDetailByTaskId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfSetDownloadComplete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfStopByUser;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfLiveTaskDetailEntity;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfLiveTaskEntity;

    public LiveTaskDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__db = p4;
        this.__preparedStmtOfCleanLiveTask = new com.yunke.home.model.db.livetask.LiveTaskDao_Impl$1(this, p4);
        this.__preparedStmtOfCleanLiveTaskDetail = new com.yunke.home.model.db.livetask.LiveTaskDao_Impl$2(this, p4);
        this.__preparedStmtOfCleanLiveTaskByStartTime = new com.yunke.home.model.db.livetask.LiveTaskDao_Impl$3(this, p4);
        this.__preparedStmtOfCleanLiveTaskDetailByTaskId = new com.yunke.home.model.db.livetask.LiveTaskDao_Impl$4(this, p4);
        this.__preparedStmtOfSetDownloadComplete = new com.yunke.home.model.db.livetask.LiveTaskDao_Impl$5(this, p4);
        this.__preparedStmtOfStopByUser = new com.yunke.home.model.db.livetask.LiveTaskDao_Impl$6(this, p4);
        this.__upsertionAdapterOfLiveTaskEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.home.model.db.livetask.LiveTaskDao_Impl$7(this, p4), new com.yunke.home.model.db.livetask.LiveTaskDao_Impl$8(this, p4));
        this.__upsertionAdapterOfLiveTaskDetailEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.home.model.db.livetask.LiveTaskDao_Impl$9(this, p4), new com.yunke.home.model.db.livetask.LiveTaskDao_Impl$10(this, p4));
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void cleanLiveTask(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfCleanLiveTask.acquire();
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
            this = this.__preparedStmtOfCleanLiveTask;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfCleanLiveTask.release(v0_2);
            throw v3_4;
        }
    }

    public void cleanLiveTaskByStartTime(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfCleanLiveTaskByStartTime.acquire();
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
            this = this.__preparedStmtOfCleanLiveTaskByStartTime;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfCleanLiveTaskByStartTime.release(v0_2);
            throw v3_4;
        }
    }

    public void cleanLiveTaskDetail(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfCleanLiveTaskDetail.acquire();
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
            this = this.__preparedStmtOfCleanLiveTaskDetail;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfCleanLiveTaskDetail.release(v0_2);
            throw v3_4;
        }
    }

    public void cleanLiveTaskDetailByTaskId(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfCleanLiveTaskDetailByTaskId.acquire();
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
            this = this.__preparedStmtOfCleanLiveTaskDetailByTaskId;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfCleanLiveTaskDetailByTaskId.release(v0_2);
            throw v3_4;
        }
    }

    public int getExecutedTaskCount(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT count(taskId) FROM LIVE_TASK WHERE stopByUser = 1 or endTime <=? order by startTime ASC", 1);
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

    public java.util.List getLiveDetail(long p37, long p39)
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM LIVE_TASK_DETAIL WHERE taskId=? AND endTime> ?", 2);
        v1_1.bindLong(1, p37);
        v1_1.bindLong(2, p39);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "id");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "name");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "startTime");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "endTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "duration");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "sourceUrl");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "transcodeUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "width");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "height");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isAudio");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "aspect");
            int v2_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "portrait");
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "taskId");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v38_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isDownloadCompleted");
                java.util.ArrayList v1_3 = new java.util.ArrayList(v5.getCount());
            } catch (Throwable v0_1) {
                v5.close();
                v16.release();
                throw v0_1;
            }
            while (v5.moveToNext()) {
                String v27;
                String v18 = v5.getString(v0_4);
                String v19 = v5.getString(v6_1);
                long v20 = v5.getLong(v7_1);
                long v22 = v5.getLong(v8_1);
                long v24 = v5.getLong(v9_1);
                String v26 = v5.getString(v10_1);
                if (!v5.isNull(v11_1)) {
                    v27 = v5.getString(v11_1);
                } else {
                    v27 = 0;
                }
                int v30;
                int v28 = v5.getInt(v12_1);
                int v29 = v5.getInt(v13_1);
                if (v5.getInt(v14_1) == 0) {
                    v30 = 0;
                } else {
                    v30 = 1;
                }
                String v31;
                if (!v5.isNull(v15_1)) {
                    v31 = v5.getString(v15_1);
                } else {
                    v31 = 0;
                }
                int v35;
                int v32 = v5.getInt(v2_4);
                long v33 = v5.getLong(v3_2);
                int v4_2 = v38_1;
                if (v5.getInt(v4_2) == 0) {
                    v35 = 0;
                } else {
                    v35 = 1;
                }
                int v38_0 = v0_4;
                v1_3.add(new com.yunke.home.model.db.livetask.LiveTaskDetailEntity(v18, v19, v20, v22, v24, v26, v27, v28, v29, v30, v31, v32, v33, v35));
                v0_4 = v38_0;
                v38_1 = v4_2;
            }
            v5.close();
            v16.release();
            return v1_3;
        } catch (Throwable v0_1) {
            v16 = v1_1;
        }
    }

    public com.yunke.home.model.db.livetask.LiveTaskEntity getPreStartTask(long p40)
    {
        int v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM LIVE_TASK WHERE stopByUser = 0 AND endTime>? order by endTime ASC limit 1", 1);
        v1_1.bindLong(1, p40);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v0_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "taskId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "name");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "roomCode");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "roomNumber");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "startTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "endTime");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "duration");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "liveRadio");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "autoStart");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "date");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isCreateByUser");
            boolean v2_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "stopByUser");
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "livePlatform");
            com.yunke.home.model.db.livetask.LiveTaskEntity v4_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "liveTitle");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                com.yunke.home.model.db.livetask.LiveTaskEntity v4_2;
                int v41 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "liveUrl");
                int v1_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "type");
            } catch (int v0_5) {
                v5.close();
                v16.release();
                throw v0_5;
            }
            if (!v5.moveToFirst()) {
                v4_2 = 0;
            } else {
                String v21;
                long v19 = v5.getLong(v0_7);
                if (!v5.isNull(v6_1)) {
                    v21 = v5.getString(v6_1);
                } else {
                    v21 = 0;
                }
                int v33;
                String v22 = v5.getString(v7_1);
                String v23 = v5.getString(v8_1);
                long v24 = v5.getLong(v9_1);
                long v26 = v5.getLong(v10_1);
                long v28 = v5.getLong(v11_1);
                int v30 = v5.getInt(v12_1);
                int v31 = v5.getInt(v13_1);
                String v32 = v5.getString(v14_1);
                if (v5.getInt(v15_1) == 0) {
                    v33 = 0;
                } else {
                    v33 = 1;
                }
                int v34;
                if (v5.getInt(v2_3) == 0) {
                    v34 = 0;
                } else {
                    v34 = 1;
                }
                String v36;
                int v35 = v5.getInt(v3_3);
                if (!v5.isNull(v4_4)) {
                    v36 = v5.getString(v4_4);
                } else {
                    v36 = 0;
                }
                int v0_4 = v41;
                String v37;
                if (!v5.isNull(v0_4)) {
                    v37 = v5.getString(v0_4);
                } else {
                    v37 = 0;
                }
                v4_2 = new com.yunke.home.model.db.livetask.LiveTaskEntity(v19, v21, v22, v23, v24, v26, v28, v30, v31, v32, v33, v34, v35, v36, v37, v5.getInt(v1_5));
            }
            v5.close();
            v16.release();
            return v4_2;
        } catch (int v0_5) {
            v16 = v1_1;
        }
    }

    public com.yunke.home.model.db.livetask.LiveTaskEntity getPreStartTaskByStartTime(long p40)
    {
        int v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM LIVE_TASK WHERE stopByUser = 0 AND startTime < ? order by endTime ASC limit 1", 1);
        v1_1.bindLong(1, p40);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v0_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "taskId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "name");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "roomCode");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "roomNumber");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "startTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "endTime");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "duration");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "liveRadio");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "autoStart");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "date");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isCreateByUser");
            boolean v2_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "stopByUser");
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "livePlatform");
            com.yunke.home.model.db.livetask.LiveTaskEntity v4_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "liveTitle");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                com.yunke.home.model.db.livetask.LiveTaskEntity v4_2;
                int v41 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "liveUrl");
                int v1_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "type");
            } catch (int v0_5) {
                v5.close();
                v16.release();
                throw v0_5;
            }
            if (!v5.moveToFirst()) {
                v4_2 = 0;
            } else {
                String v21;
                long v19 = v5.getLong(v0_7);
                if (!v5.isNull(v6_1)) {
                    v21 = v5.getString(v6_1);
                } else {
                    v21 = 0;
                }
                int v33;
                String v22 = v5.getString(v7_1);
                String v23 = v5.getString(v8_1);
                long v24 = v5.getLong(v9_1);
                long v26 = v5.getLong(v10_1);
                long v28 = v5.getLong(v11_1);
                int v30 = v5.getInt(v12_1);
                int v31 = v5.getInt(v13_1);
                String v32 = v5.getString(v14_1);
                if (v5.getInt(v15_1) == 0) {
                    v33 = 0;
                } else {
                    v33 = 1;
                }
                int v34;
                if (v5.getInt(v2_3) == 0) {
                    v34 = 0;
                } else {
                    v34 = 1;
                }
                String v36;
                int v35 = v5.getInt(v3_3);
                if (!v5.isNull(v4_4)) {
                    v36 = v5.getString(v4_4);
                } else {
                    v36 = 0;
                }
                int v0_4 = v41;
                String v37;
                if (!v5.isNull(v0_4)) {
                    v37 = v5.getString(v0_4);
                } else {
                    v37 = 0;
                }
                v4_2 = new com.yunke.home.model.db.livetask.LiveTaskEntity(v19, v21, v22, v23, v24, v26, v28, v30, v31, v32, v33, v34, v35, v36, v37, v5.getInt(v1_5));
            }
            v5.close();
            v16.release();
            return v4_2;
        } catch (int v0_5) {
            v16 = v1_1;
        }
    }

    public int getPreStartTaskCount(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT count(taskId) FROM LIVE_TASK WHERE stopByUser = 0 AND startTime>? ", 1);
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

    public java.util.List getPreStartTaskList(long p41)
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM LIVE_TASK WHERE stopByUser = 0 AND startTime>? order by startTime ASC", 1);
        v1_1.bindLong(1, p41);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v0_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "taskId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "name");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "roomCode");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "roomNumber");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "startTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "endTime");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "duration");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "liveRadio");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "autoStart");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "date");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isCreateByUser");
            int v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "stopByUser");
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "livePlatform");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v42_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "liveUrl");
                Throwable v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "type");
                int v18_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "liveTitle");
                java.util.ArrayList v1_7 = new java.util.ArrayList(v5.getCount());
            } catch (int v0_4) {
                v5.close();
                v16.release();
                throw v0_4;
            }
            while (v5.moveToNext()) {
                String v22;
                long v20 = v5.getLong(v0_6);
                if (!v5.isNull(v6_1)) {
                    v22 = v5.getString(v6_1);
                } else {
                    v22 = 0;
                }
                int v34;
                String v23 = v5.getString(v7_1);
                String v24 = v5.getString(v8_1);
                long v25 = v5.getLong(v9_1);
                long v27 = v5.getLong(v10_1);
                long v29 = v5.getLong(v11_1);
                int v31 = v5.getInt(v12_1);
                int v32 = v5.getInt(v13_1);
                String v33 = v5.getString(v14_1);
                if (v5.getInt(v15_1) == 0) {
                    v34 = 0;
                } else {
                    v34 = 1;
                }
                int v35;
                if (v5.getInt(v2_2) == 0) {
                    v35 = 0;
                } else {
                    v35 = 1;
                }
                String v37_1;
                int v42_0;
                int v0_1;
                int v36 = v5.getInt(v3_3);
                int v4_3 = v18_5;
                if (!v5.isNull(v4_3)) {
                    v0_1 = v42_1;
                    v42_0 = v0_6;
                    v37_1 = v5.getString(v4_3);
                } else {
                    v0_1 = v42_1;
                    v42_0 = v0_6;
                    v37_1 = 0;
                }
                String v38_1;
                int v0_2;
                Throwable v17_0;
                if (!v5.isNull(v0_1)) {
                    v17_0 = v0_1;
                    v0_2 = v17_1;
                    v38_1 = v5.getString(v0_1);
                } else {
                    v17_0 = v0_1;
                    v0_2 = v17_1;
                    v38_1 = 0;
                }
                int v18_4 = v0_2;
                v1_7.add(new com.yunke.home.model.db.livetask.LiveTaskEntity(v20, v22, v23, v24, v25, v27, v29, v31, v32, v33, v34, v35, v36, v37_1, v38_1, v5.getInt(v0_2)));
                v0_6 = v42_0;
                v42_1 = v17_0;
                v17_1 = v18_4;
                v18_5 = v4_3;
            }
            v5.close();
            v16.release();
            return v1_7;
        } catch (int v0_4) {
            v16 = v1_1;
        }
    }

    public Long getStopTaskIdByTaskId(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT taskId FROM LIVE_TASK WHERE taskId=? AND stopByUser=1", 1);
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

    public java.util.List getUnDownloadTaskDetailList(long p37)
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM LIVE_TASK_DETAIL WHERE isDownloadCompleted=0 And endTime >? order by startTime ASC", 1);
        v1_1.bindLong(1, p37);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "id");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "name");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "startTime");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "endTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "duration");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "sourceUrl");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "transcodeUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "width");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "height");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isAudio");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "aspect");
            int v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "portrait");
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "taskId");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v38_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isDownloadCompleted");
                java.util.ArrayList v1_3 = new java.util.ArrayList(v5.getCount());
            } catch (Throwable v0_1) {
                v5.close();
                v16.release();
                throw v0_1;
            }
            while (v5.moveToNext()) {
                String v27;
                String v18 = v5.getString(v0_3);
                String v19 = v5.getString(v6_1);
                long v20 = v5.getLong(v7_1);
                long v22 = v5.getLong(v8_1);
                long v24 = v5.getLong(v9_1);
                String v26 = v5.getString(v10_1);
                if (!v5.isNull(v11_1)) {
                    v27 = v5.getString(v11_1);
                } else {
                    v27 = 0;
                }
                int v30;
                int v28 = v5.getInt(v12_1);
                int v29 = v5.getInt(v13_1);
                if (v5.getInt(v14_1) == 0) {
                    v30 = 0;
                } else {
                    v30 = 1;
                }
                String v31;
                if (!v5.isNull(v15_1)) {
                    v31 = v5.getString(v15_1);
                } else {
                    v31 = 0;
                }
                int v35;
                int v32 = v5.getInt(v2_2);
                long v33 = v5.getLong(v3_3);
                int v4_1 = v38_1;
                if (v5.getInt(v4_1) == 0) {
                    v35 = 0;
                } else {
                    v35 = 1;
                }
                int v38_0 = v0_3;
                v1_3.add(new com.yunke.home.model.db.livetask.LiveTaskDetailEntity(v18, v19, v20, v22, v24, v26, v27, v28, v29, v30, v31, v32, v33, v35));
                v0_3 = v38_0;
                v38_1 = v4_1;
            }
            v5.close();
            v16.release();
            return v1_3;
        } catch (Throwable v0_1) {
            v16 = v1_1;
        }
    }

    public void setDownloadComplete(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfSetDownloadComplete.acquire();
        v0_2.bindString(1, p3);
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
            this = this.__preparedStmtOfSetDownloadComplete;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfSetDownloadComplete.release(v0_2);
            throw v3_4;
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

    public void upsert(com.yunke.home.model.db.livetask.LiveTaskDetailEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__upsertionAdapterOfLiveTaskDetailEntity.upsert(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }

    public void upsert(com.yunke.home.model.db.livetask.LiveTaskEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__upsertionAdapterOfLiveTaskEntity.upsert(p2);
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
