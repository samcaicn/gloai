package com.yunke.repository.db.dao;
public final class TaskWindowsDao_Impl implements com.yunke.repository.db.dao.TaskWindowsDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfTaskWindowsModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAllTask;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteTask;

    public TaskWindowsDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfTaskWindowsModel = new com.yunke.repository.db.dao.TaskWindowsDao_Impl$1(this, p2);
        this.__preparedStmtOfDeleteTask = new com.yunke.repository.db.dao.TaskWindowsDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteAllTask = new com.yunke.repository.db.dao.TaskWindowsDao_Impl$3(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public int deleteAllTask(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteAllTask.acquire();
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
            this.__preparedStmtOfDeleteAllTask.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAllTask.release(v0_2);
            throw v3_2;
        }
    }

    public int deleteTask(String p3, String p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteTask.acquire();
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
            this.__preparedStmtOfDeleteTask.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteTask.release(v0_2);
            throw v3_3;
        }
    }

    public com.yunke.repository.db.table.TaskWindowsModel getLatestGlobalTaskAcrossPlatforms(String p14, java.util.List p15)
    {
        com.yunke.repository.db.table.TaskWindowsModel v0_0 = androidx.room.util.StringUtil.newStringBuilder();
        v0_0.append("SELECT * FROM task_windows_table WHERE userId = ");
        v0_0.append("?");
        v0_0.append(" AND taskTypeQ IN (");
        androidx.room.RoomSQLiteQuery v1_5 = p15.size();
        androidx.room.util.StringUtil.appendPlaceholders(v0_0, v1_5);
        v0_0.append(") ORDER BY createTime DESC LIMIT 1");
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire(v0_0.toString(), (v1_5 + 1));
        if (p14 != null) {
            v1_1.bindString(1, p14);
        } else {
            v1_1.bindNull(1);
        }
        android.database.Cursor v14_1 = p15.iterator();
        boolean v15_1 = 2;
        while (v14_1.hasNext()) {
            com.yunke.repository.db.table.TaskWindowsModel v0_6 = ((String) v14_1.next());
            if (v0_6 != null) {
                v1_1.bindString(v15_1, v0_6);
            } else {
                v1_1.bindNull(v15_1);
            }
            v15_1++;
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TaskWindowsModel v0_3 = 0;
        android.database.Cursor v14_4 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            boolean v15_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_4, "userId");
            int v2_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_4, "taskKey");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_4, "taskEntityJson");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_4, "createTime");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_4, "taskTypeQ");
        } catch (com.yunke.repository.db.table.TaskWindowsModel v0_4) {
            boolean v15_11 = v0_4;
            v14_4.close();
            v1_1.release();
            throw v15_11;
        }
        if (v14_4.moveToFirst()) {
            String v7;
            if (!v14_4.isNull(v15_4)) {
                v7 = v14_4.getString(v15_4);
            } else {
                v7 = 0;
            }
            String v8;
            if (!v14_4.isNull(v2_3)) {
                v8 = v14_4.getString(v2_3);
            } else {
                v8 = 0;
            }
            String v9;
            if (!v14_4.isNull(v3_1)) {
                v9 = v14_4.getString(v3_1);
            } else {
                v9 = 0;
            }
            long v10 = v14_4.getLong(v4_1);
            if (!v14_4.isNull(v5_1)) {
                v0_3 = v14_4.getString(v5_1);
            }
            v0_3 = new com.yunke.repository.db.table.TaskWindowsModel(v7, v8, v9, v10, v0_3);
        }
        v14_4.close();
        v1_1.release();
        return v0_3;
    }

    public java.util.List getLatestGlobalTasksAcrossPlatforms(String p19, java.util.List p20)
    {
        androidx.room.RoomSQLiteQuery v2_2 = androidx.room.util.StringUtil.newStringBuilder();
        v2_2.append("SELECT * FROM task_windows_table WHERE userId = ");
        v2_2.append("?");
        v2_2.append(" AND taskTypeQ IN (");
        int v3_1 = p20.size();
        androidx.room.util.StringUtil.appendPlaceholders(v2_2, v3_1);
        v2_2.append(") ORDER BY createTime DESC");
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire(v2_2.toString(), (v3_1 + 1));
        if (p19 != null) {
            v2_1.bindString(1, p19);
        } else {
            v2_1.bindNull(1);
        }
        Throwable v0_1 = p20.iterator();
        int v3_0 = 2;
        while (v0_1.hasNext()) {
            int v4_1 = ((String) v0_1.next());
            if (v4_1 != 0) {
                v2_1.bindString(v3_0, v4_1);
            } else {
                v2_1.bindNull(v3_0);
            }
            v3_0++;
        }
        this.__db.assertNotSuspendingTransaction();
        int v3_4 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_4, "userId");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_4, "taskKey");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_4, "taskEntityJson");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_4, "createTime");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_4, "taskTypeQ");
            java.util.ArrayList v9_1 = new java.util.ArrayList(v3_4.getCount());
        } catch (Throwable v0_6) {
            v3_4.close();
            v2_1.release();
            throw v0_6;
        }
        while (v3_4.moveToNext()) {
            String v12;
            if (!v3_4.isNull(v0_5)) {
                v12 = v3_4.getString(v0_5);
            } else {
                v12 = 0;
            }
            String v13;
            if (!v3_4.isNull(v5_1)) {
                v13 = v3_4.getString(v5_1);
            } else {
                v13 = 0;
            }
            String v14;
            if (!v3_4.isNull(v6_1)) {
                v14 = v3_4.getString(v6_1);
            } else {
                v14 = 0;
            }
            String v17;
            long v15 = v3_4.getLong(v7_1);
            if (!v3_4.isNull(v8_1)) {
                v17 = v3_4.getString(v8_1);
            } else {
                v17 = 0;
            }
            v9_1.add(new com.yunke.repository.db.table.TaskWindowsModel(v12, v13, v14, v15, v17));
        }
        v3_4.close();
        v2_1.release();
        return v9_1;
    }

    public com.yunke.repository.db.table.TaskWindowsModel getLatestTask(String p15)
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM task_windows_table WHERE userId = ? AND taskTypeQ = \'1\' ORDER BY createTime DESC LIMIT 1", 1);
        if (p15 != null) {
            v2.bindString(1, p15);
        } else {
            v2.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TaskWindowsModel v1_1 = 0;
        android.database.Cursor v15_1 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            boolean v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v15_1, "userId");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v15_1, "taskKey");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v15_1, "taskEntityJson");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v15_1, "createTime");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v15_1, "taskTypeQ");
        } catch (boolean v0_10) {
            v15_1.close();
            v2.release();
            throw v0_10;
        }
        if (v15_1.moveToFirst()) {
            String v8;
            if (!v15_1.isNull(v0_3)) {
                v8 = v15_1.getString(v0_3);
            } else {
                v8 = 0;
            }
            String v9;
            if (!v15_1.isNull(v3_1)) {
                v9 = v15_1.getString(v3_1);
            } else {
                v9 = 0;
            }
            String v10;
            if (!v15_1.isNull(v4_1)) {
                v10 = v15_1.getString(v4_1);
            } else {
                v10 = 0;
            }
            long v11 = v15_1.getLong(v5_1);
            if (!v15_1.isNull(v6_1)) {
                v1_1 = v15_1.getString(v6_1);
            }
            v1_1 = new com.yunke.repository.db.table.TaskWindowsModel(v8, v9, v10, v11, v1_1);
        }
        v15_1.close();
        v2.release();
        return v1_1;
    }

    public com.yunke.repository.db.table.TaskWindowsModel getLatestTaskByPlatform(String p14, String p15)
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM task_windows_table WHERE userId = ? AND taskTypeQ = ? ORDER BY createTime DESC LIMIT 1", 2);
        if (p14 != null) {
            v2.bindString(1, p14);
        } else {
            v2.bindNull(1);
        }
        if (p15) {
            v2.bindString(2, p15);
        } else {
            v2.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TaskWindowsModel v0_1 = 0;
        android.database.Cursor v14_3 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            boolean v15_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "userId");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "taskKey");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "taskEntityJson");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "createTime");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "taskTypeQ");
        } catch (com.yunke.repository.db.table.TaskWindowsModel v0_3) {
            boolean v15_10 = v0_3;
            v14_3.close();
            v2.release();
            throw v15_10;
        }
        if (v14_3.moveToFirst()) {
            String v7;
            if (!v14_3.isNull(v15_3)) {
                v7 = v14_3.getString(v15_3);
            } else {
                v7 = 0;
            }
            String v8;
            if (!v14_3.isNull(v1_2)) {
                v8 = v14_3.getString(v1_2);
            } else {
                v8 = 0;
            }
            String v9;
            if (!v14_3.isNull(v3_1)) {
                v9 = v14_3.getString(v3_1);
            } else {
                v9 = 0;
            }
            long v10 = v14_3.getLong(v4_1);
            if (!v14_3.isNull(v5_1)) {
                v0_1 = v14_3.getString(v5_1);
            }
            v0_1 = new com.yunke.repository.db.table.TaskWindowsModel(v7, v8, v9, v10, v0_1);
        }
        v14_3.close();
        v2.release();
        return v0_1;
    }

    public long insertIgnore(com.yunke.repository.db.table.TaskWindowsModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfTaskWindowsModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }
}
