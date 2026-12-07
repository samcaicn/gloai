package com.yunke.repository.db.dao;
public final class TaskAddFriendDao_Impl implements com.yunke.repository.db.dao.TaskAddFriendDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityDeletionOrUpdateAdapter __deletionAdapterOfTaskAddFriendModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfTaskAddFriendModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfTaskAddFriendModel_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfTaskAddFriendDeleteByPushComplete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfTaskAddFriendDeleteTable;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfTaskAddFriendUpdateTaskStatus;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfTaskAddFriendModel;

    public TaskAddFriendDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfTaskAddFriendModel = new com.yunke.repository.db.dao.TaskAddFriendDao_Impl$1(this, p2);
        this.__insertionAdapterOfTaskAddFriendModel_1 = new com.yunke.repository.db.dao.TaskAddFriendDao_Impl$2(this, p2);
        this.__deletionAdapterOfTaskAddFriendModel = new com.yunke.repository.db.dao.TaskAddFriendDao_Impl$3(this, p2);
        this.__updateAdapterOfTaskAddFriendModel = new com.yunke.repository.db.dao.TaskAddFriendDao_Impl$4(this, p2);
        this.__preparedStmtOfTaskAddFriendDeleteTable = new com.yunke.repository.db.dao.TaskAddFriendDao_Impl$5(this, p2);
        this.__preparedStmtOfTaskAddFriendDeleteByPushComplete = new com.yunke.repository.db.dao.TaskAddFriendDao_Impl$6(this, p2);
        this.__preparedStmtOfTaskAddFriendUpdateTaskStatus = new com.yunke.repository.db.dao.TaskAddFriendDao_Impl$7(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void taskAddFriendDeleteByObject(com.yunke.repository.db.table.TaskAddFriendModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfTaskAddFriendModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public varargs void taskAddFriendDeleteByObject(com.yunke.repository.db.table.TaskAddFriendModel[] p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfTaskAddFriendModel.handleMultiple(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public void taskAddFriendDeleteByPushComplete()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfTaskAddFriendDeleteByPushComplete.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfTaskAddFriendDeleteByPushComplete.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfTaskAddFriendDeleteByPushComplete.release(v0_2);
            throw v1_2;
        }
    }

    public void taskAddFriendDeleteTable()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfTaskAddFriendDeleteTable.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfTaskAddFriendDeleteTable.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfTaskAddFriendDeleteTable.release(v0_2);
            throw v1_2;
        }
    }

    public int taskAddFriendExecuteCount(long p4, long p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT count(*) FROM task_add_friend_table  WHERE executeTime>=? AND executeTime<=? ", 2);
        v0_1.bindLong(1, p4);
        v0_1.bindLong(2, p6);
        this.__db.assertNotSuspendingTransaction();
        int v6_1 = 0;
        android.database.Cursor v4_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v4_1.moveToFirst()) {
                v6_1 = v4_1.getInt(0);
            }
        } catch (Throwable v5_2) {
            v4_1.close();
            v0_1.release();
            throw v5_2;
        }
        v4_1.close();
        v0_1.release();
        return v6_1;
    }

    public long taskAddFriendInsert(com.yunke.repository.db.table.TaskAddFriendModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfTaskAddFriendModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public varargs void taskAddFriendInsert(com.yunke.repository.db.table.TaskAddFriendModel[] p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfTaskAddFriendModel_1.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public com.yunke.repository.db.table.TaskAddFriendModel taskAddFriendQueryAddFriendId(int p18)
    {
        com.yunke.repository.db.table.TaskAddFriendModel v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT  * FROM task_add_friend_table WHERE addFriendId=?", 1);
        v3_0.bindLong(1, ((long) p18));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            androidx.room.RoomSQLiteQuery v16_1;
            com.yunke.repository.db.table.TaskAddFriendModel v5_1;
            long v0_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "addFriendId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendKey");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "securityFriendKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendCompany");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendPhone");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "message");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "label");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "detail");
            int v2_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "status");
            long v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "push_status");
            com.yunke.repository.db.table.TaskAddFriendModel v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "executeTime");
        } catch (long v0_14) {
            v16_1 = v3_0;
            v6.close();
            v16_1.release();
            throw v0_14;
        }
        if (!v6.moveToFirst()) {
            v16_1 = v3_0;
            v5_1 = 0;
        } else {
            v16_1 = v3_0;
            try {
                long v0_21;
                com.yunke.repository.db.table.TaskAddFriendModel v3_2 = new com.yunke.repository.db.table.TaskAddFriendModel();
                v3_2.setAddFriendId(v6.getInt(v0_17));
            } catch (long v0_14) {
            }
            if (!v6.isNull(v7_1)) {
                v0_21 = v6.getString(v7_1);
            } else {
                v0_21 = 0;
            }
            long v0_24;
            v3_2.setTaskKey(v0_21);
            if (!v6.isNull(v8_1)) {
                v0_24 = v6.getString(v8_1);
            } else {
                v0_24 = 0;
            }
            long v0_26;
            v3_2.setFriendKey(v0_24);
            if (!v6.isNull(v9_1)) {
                v0_26 = v6.getString(v9_1);
            } else {
                v0_26 = 0;
            }
            long v0_28;
            v3_2.setSecurityFriendKey(v0_26);
            if (!v6.isNull(v10_1)) {
                v0_28 = v6.getString(v10_1);
            } else {
                v0_28 = 0;
            }
            long v0_2;
            v3_2.setFriendCompany(v0_28);
            if (!v6.isNull(v11_1)) {
                v0_2 = v6.getString(v11_1);
            } else {
                v0_2 = 0;
            }
            long v0_4;
            v3_2.setFriendPhone(v0_2);
            if (!v6.isNull(v12_1)) {
                v0_4 = v6.getString(v12_1);
            } else {
                v0_4 = 0;
            }
            long v0_6;
            v3_2.setMessage(v0_4);
            if (!v6.isNull(v13_1)) {
                v0_6 = v6.getString(v13_1);
            } else {
                v0_6 = 0;
            }
            long v0_8;
            v3_2.setRemark(v0_6);
            if (!v6.isNull(v14_1)) {
                v0_8 = v6.getString(v14_1);
            } else {
                v0_8 = 0;
            }
            long v0_10;
            v3_2.setLabel(v0_8);
            if (!v6.isNull(v15_1)) {
                v0_10 = v6.getString(v15_1);
            } else {
                v0_10 = 0;
            }
            long v0_12;
            v3_2.setDetail(v0_10);
            if (!v6.isNull(v2_3)) {
                v0_12 = v6.getString(v2_3);
            } else {
                v0_12 = 0;
            }
            int v2_0;
            v3_2.setStatus(v0_12);
            if (v6.getInt(v4_3) == 0) {
                v2_0 = 0;
            } else {
                v2_0 = 1;
            }
            v3_2.setPush_status(v2_0);
            v3_2.setCreateTime(v6.getLong(v5_3));
            v3_2.setExecuteTime(v6.getLong(v1_2));
            v5_1 = v3_2;
        }
        v6.close();
        v16_1.release();
        return v5_1;
    }

    public java.util.List taskAddFriendQueryAll()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT `task_add_friend_table`.`addFriendId` AS `addFriendId`, `task_add_friend_table`.`taskKey` AS `taskKey`, `task_add_friend_table`.`friendKey` AS `friendKey`, `task_add_friend_table`.`securityFriendKey` AS `securityFriendKey`, `task_add_friend_table`.`friendCompany` AS `friendCompany`, `task_add_friend_table`.`friendPhone` AS `friendPhone`, `task_add_friend_table`.`message` AS `message`, `task_add_friend_table`.`remark` AS `remark`, `task_add_friend_table`.`label` AS `label`, `task_add_friend_table`.`detail` AS `detail`, `task_add_friend_table`.`status` AS `status`, `task_add_friend_table`.`push_status` AS `push_status`, `task_add_friend_table`.`createTime` AS `createTime`, `task_add_friend_table`.`executeTime` AS `executeTime` FROM task_add_friend_table", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v4_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v1_1) {
            v2_2.close();
            v0_1.release();
            throw v1_1;
        }
        while (v2_2.moveToNext()) {
            int v7_4;
            com.yunke.repository.db.table.TaskAddFriendModel v5_3 = new com.yunke.repository.db.table.TaskAddFriendModel();
            v5_3.setAddFriendId(v2_2.getInt(0));
            long v6_0 = 1;
            if (!v2_2.isNull(1)) {
                v7_4 = v2_2.getString(1);
            } else {
                v7_4 = 0;
            }
            int v7_6;
            v5_3.setTaskKey(v7_4);
            if (!v2_2.isNull(2)) {
                v7_6 = v2_2.getString(2);
            } else {
                v7_6 = 0;
            }
            int v7_8;
            v5_3.setFriendKey(v7_6);
            if (!v2_2.isNull(3)) {
                v7_8 = v2_2.getString(3);
            } else {
                v7_8 = 0;
            }
            int v7_10;
            v5_3.setSecurityFriendKey(v7_8);
            if (!v2_2.isNull(4)) {
                v7_10 = v2_2.getString(4);
            } else {
                v7_10 = 0;
            }
            int v7_12;
            v5_3.setFriendCompany(v7_10);
            if (!v2_2.isNull(5)) {
                v7_12 = v2_2.getString(5);
            } else {
                v7_12 = 0;
            }
            int v7_14;
            v5_3.setFriendPhone(v7_12);
            if (!v2_2.isNull(6)) {
                v7_14 = v2_2.getString(6);
            } else {
                v7_14 = 0;
            }
            int v7_16;
            v5_3.setMessage(v7_14);
            if (!v2_2.isNull(7)) {
                v7_16 = v2_2.getString(7);
            } else {
                v7_16 = 0;
            }
            int v7_18;
            v5_3.setRemark(v7_16);
            if (!v2_2.isNull(8)) {
                v7_18 = v2_2.getString(8);
            } else {
                v7_18 = 0;
            }
            int v7_20;
            v5_3.setLabel(v7_18);
            if (!v2_2.isNull(9)) {
                v7_20 = v2_2.getString(9);
            } else {
                v7_20 = 0;
            }
            int v7_0;
            v5_3.setDetail(v7_20);
            if (!v2_2.isNull(10)) {
                v7_0 = v2_2.getString(10);
            } else {
                v7_0 = 0;
            }
            v5_3.setStatus(v7_0);
            if (v2_2.getInt(11) == 0) {
                v6_0 = 0;
            } else {
            }
            v5_3.setPush_status(v6_0);
            v5_3.setCreateTime(v2_2.getLong(12));
            v5_3.setExecuteTime(v2_2.getLong(13));
            v4_1.add(v5_3);
        }
        v2_2.close();
        v0_1.release();
        return v4_1;
    }

    public long taskAddFriendQueryLastExecuteTime()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT executeTime FROM task_add_friend_table   ORDER BY executeTime DESC LIMIT 1 ", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            long v3_1;
            if (!v2_2.moveToFirst()) {
                v3_1 = 0;
            } else {
                v3_1 = v2_2.getLong(0);
            }
        } catch (Throwable v1_1) {
            v2_2.close();
            v0_1.release();
            throw v1_1;
        }
        v2_2.close();
        v0_1.release();
        return v3_1;
    }

    public long taskAddFriendQueryLastExecutionTime()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT executeTime FROM task_add_friend_table WHERE executeTime>0 ", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            long v3_1;
            if (!v2_2.moveToFirst()) {
                v3_1 = 0;
            } else {
                v3_1 = v2_2.getLong(0);
            }
        } catch (Throwable v1_1) {
            v2_2.close();
            v0_1.release();
            throw v1_1;
        }
        v2_2.close();
        v0_1.release();
        return v3_1;
    }

    public com.yunke.repository.db.table.TaskAddFriendModel taskAddFriendQueryNotPushTaskStatus()
    {
        int v1_0 = 0;
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT `task_add_friend_table`.`addFriendId` AS `addFriendId`, `task_add_friend_table`.`taskKey` AS `taskKey`, `task_add_friend_table`.`friendKey` AS `friendKey`, `task_add_friend_table`.`securityFriendKey` AS `securityFriendKey`, `task_add_friend_table`.`friendCompany` AS `friendCompany`, `task_add_friend_table`.`friendPhone` AS `friendPhone`, `task_add_friend_table`.`message` AS `message`, `task_add_friend_table`.`remark` AS `remark`, `task_add_friend_table`.`label` AS `label`, `task_add_friend_table`.`detail` AS `detail`, `task_add_friend_table`.`status` AS `status`, `task_add_friend_table`.`push_status` AS `push_status`, `task_add_friend_table`.`createTime` AS `createTime`, `task_add_friend_table`.`executeTime` AS `executeTime` FROM task_add_friend_table WHERE status !=\'0\' AND push_status==0 LIMIT 1 ", 0);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TaskAddFriendModel v3_0 = 0;
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_2.moveToFirst()) {
                int v6_1;
                com.yunke.repository.db.table.TaskAddFriendModel v4_2 = new com.yunke.repository.db.table.TaskAddFriendModel();
                v4_2.setAddFriendId(v2_2.getInt(0));
                if (!v2_2.isNull(1)) {
                    v6_1 = v2_2.getString(1);
                } else {
                    v6_1 = 0;
                }
                int v6_3;
                v4_2.setTaskKey(v6_1);
                if (!v2_2.isNull(2)) {
                    v6_3 = v2_2.getString(2);
                } else {
                    v6_3 = 0;
                }
                int v6_5;
                v4_2.setFriendKey(v6_3);
                if (!v2_2.isNull(3)) {
                    v6_5 = v2_2.getString(3);
                } else {
                    v6_5 = 0;
                }
                int v6_7;
                v4_2.setSecurityFriendKey(v6_5);
                if (!v2_2.isNull(4)) {
                    v6_7 = v2_2.getString(4);
                } else {
                    v6_7 = 0;
                }
                int v6_9;
                v4_2.setFriendCompany(v6_7);
                if (!v2_2.isNull(5)) {
                    v6_9 = v2_2.getString(5);
                } else {
                    v6_9 = 0;
                }
                int v6_11;
                v4_2.setFriendPhone(v6_9);
                if (!v2_2.isNull(6)) {
                    v6_11 = v2_2.getString(6);
                } else {
                    v6_11 = 0;
                }
                int v6_13;
                v4_2.setMessage(v6_11);
                if (!v2_2.isNull(7)) {
                    v6_13 = v2_2.getString(7);
                } else {
                    v6_13 = 0;
                }
                int v6_15;
                v4_2.setRemark(v6_13);
                if (!v2_2.isNull(8)) {
                    v6_15 = v2_2.getString(8);
                } else {
                    v6_15 = 0;
                }
                int v6_17;
                v4_2.setLabel(v6_15);
                if (!v2_2.isNull(9)) {
                    v6_17 = v2_2.getString(9);
                } else {
                    v6_17 = 0;
                }
                v4_2.setDetail(v6_17);
                if (!v2_2.isNull(10)) {
                    v3_0 = v2_2.getString(10);
                } else {
                }
                v4_2.setStatus(v3_0);
                if (v2_2.getInt(11) != 0) {
                    v1_0 = 1;
                }
                v4_2.setPush_status(v1_0);
                v4_2.setCreateTime(v2_2.getLong(12));
                v4_2.setExecuteTime(v2_2.getLong(13));
                v3_0 = v4_2;
            }
        } catch (int v1_1) {
            v2_2.close();
            v0_1.release();
            throw v1_1;
        }
        v2_2.close();
        v0_1.release();
        return v3_0;
    }

    public com.yunke.repository.db.model.TaskAddFriendCountModel taskAddFriendQueryTaskComplete(String p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire(" SELECT  (SELECT count(*) FROM task_add_friend_table WHERE taskKey=?)  as taskCount ,(SELECT count(*) FROM task_add_friend_table WHERE (taskKey=? AND push_status==1) ) as pushCount", 2);
        if (p6 != null) {
            v0_1.bindString(1, p6);
        } else {
            v0_1.bindNull(1);
        }
        if (p6 != null) {
            v0_1.bindString(2, p6);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.model.TaskAddFriendCountModel v3_0 = 0;
        android.database.Cursor v6_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v6_3.moveToFirst()) {
                v3_0 = new com.yunke.repository.db.model.TaskAddFriendCountModel();
                v3_0.setTaskCount(v6_3.getInt(0));
                v3_0.setPushCount(v6_3.getInt(1));
            }
        } catch (int v1_2) {
            v6_3.close();
            v0_1.release();
            throw v1_2;
        }
        v6_3.close();
        v0_1.release();
        return v3_0;
    }

    public java.util.List taskAddFriendQueryUnExecuted(int p21)
    {
        java.util.ArrayList v3_17 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM task_add_friend_table WHERE status =\'0\' ORDER BY addFriendId DESC LIMIT?", 1);
        v3_17.bindLong(1, ((long) p21));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_17, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "addFriendId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendKey");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "securityFriendKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendCompany");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendPhone");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "message");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "label");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "detail");
            int v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "status");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "push_status");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
            androidx.room.RoomSQLiteQuery v16 = v3_17;
            try {
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "executeTime");
                java.util.ArrayList v3_16 = new java.util.ArrayList(v6.getCount());
            } catch (Throwable v0_3) {
                v6.close();
                v16.release();
                throw v0_3;
            }
            while (v6.moveToNext()) {
                java.util.ArrayList v3_21;
                com.yunke.repository.db.table.TaskAddFriendModel v1_6 = new com.yunke.repository.db.table.TaskAddFriendModel();
                java.util.ArrayList v18 = v3_16;
                v1_6.setAddFriendId(v6.getInt(v0_4));
                if (!v6.isNull(v7_1)) {
                    v3_21 = v6.getString(v7_1);
                } else {
                    v3_21 = 0;
                }
                java.util.ArrayList v3_23;
                v1_6.setTaskKey(v3_21);
                if (!v6.isNull(v8_1)) {
                    v3_23 = v6.getString(v8_1);
                } else {
                    v3_23 = 0;
                }
                java.util.ArrayList v3_25;
                v1_6.setFriendKey(v3_23);
                if (!v6.isNull(v9_1)) {
                    v3_25 = v6.getString(v9_1);
                } else {
                    v3_25 = 0;
                }
                java.util.ArrayList v3_0;
                v1_6.setSecurityFriendKey(v3_25);
                if (!v6.isNull(v10_1)) {
                    v3_0 = v6.getString(v10_1);
                } else {
                    v3_0 = 0;
                }
                java.util.ArrayList v3_2;
                v1_6.setFriendCompany(v3_0);
                if (!v6.isNull(v11_1)) {
                    v3_2 = v6.getString(v11_1);
                } else {
                    v3_2 = 0;
                }
                java.util.ArrayList v3_4;
                v1_6.setFriendPhone(v3_2);
                if (!v6.isNull(v12_1)) {
                    v3_4 = v6.getString(v12_1);
                } else {
                    v3_4 = 0;
                }
                java.util.ArrayList v3_6;
                v1_6.setMessage(v3_4);
                if (!v6.isNull(v13_1)) {
                    v3_6 = v6.getString(v13_1);
                } else {
                    v3_6 = 0;
                }
                java.util.ArrayList v3_8;
                v1_6.setRemark(v3_6);
                if (!v6.isNull(v14_1)) {
                    v3_8 = v6.getString(v14_1);
                } else {
                    v3_8 = 0;
                }
                java.util.ArrayList v3_10;
                v1_6.setLabel(v3_8);
                if (!v6.isNull(v15_1)) {
                    v3_10 = v6.getString(v15_1);
                } else {
                    v3_10 = 0;
                }
                java.util.ArrayList v3_12;
                v1_6.setDetail(v3_10);
                if (!v6.isNull(v2_2)) {
                    v3_12 = v6.getString(v2_2);
                } else {
                    v3_12 = 0;
                }
                java.util.ArrayList v3_14;
                v1_6.setStatus(v3_12);
                if (v6.getInt(v4_1) == 0) {
                    v3_14 = 0;
                } else {
                    v3_14 = 1;
                }
                v1_6.setPush_status(v3_14);
                int v19 = v2_2;
                v1_6.setCreateTime(v6.getLong(v5_2));
                int v2_1 = v17_1;
                int v17_0 = v4_1;
                v1_6.setExecuteTime(v6.getLong(v2_1));
                v3_16 = v18;
                v3_16.add(v1_6);
                v4_1 = v17_0;
                v17_1 = v2_1;
                v2_2 = v19;
            }
            v6.close();
            v16.release();
            return v3_16;
        } catch (Throwable v0_3) {
            v16 = v3_17;
        }
    }

    public void taskAddFriendUpdateTaskPushStatus(com.yunke.repository.db.table.TaskAddFriendModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfTaskAddFriendModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public int taskAddFriendUpdateTaskStatus(int p3, String p4, long p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfTaskAddFriendUpdateTaskStatus.acquire();
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        v0_2.bindLong(2, p5);
        v0_2.bindLong(3, ((long) p3));
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfTaskAddFriendUpdateTaskStatus.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfTaskAddFriendUpdateTaskStatus.release(v0_2);
            throw v3_3;
        }
    }
}
