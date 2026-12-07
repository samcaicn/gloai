package com.yunke.module_db.dao;
public final class WxQueueItemDao_Impl implements com.yunke.module_db.dao.WxQueueItemDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfWxQueueItemDbBean;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByTask;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteCompleted;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfResetStuckByTask;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateStatus;

    public WxQueueItemDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfWxQueueItemDbBean = new com.yunke.module_db.dao.WxQueueItemDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdateStatus = new com.yunke.module_db.dao.WxQueueItemDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteByTask = new com.yunke.module_db.dao.WxQueueItemDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteCompleted = new com.yunke.module_db.dao.WxQueueItemDao_Impl$4(this, p2);
        this.__preparedStmtOfResetStuckByTask = new com.yunke.module_db.dao.WxQueueItemDao_Impl$5(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public int countPendingByTask(String p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM wx_queue_item WHERE task_id = ? AND status = 0", 1);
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

    public int deleteByTask(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteByTask.acquire();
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
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfDeleteByTask;
            v2_1.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfDeleteByTask.release(v0_2);
            throw v3_2;
        }
    }

    public int deleteCompleted()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteCompleted.acquire();
        this.__db.beginTransaction();
        try {
            Throwable v1_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v3_1 = this.__preparedStmtOfDeleteCompleted;
            v3_1.release(v0_2);
            return v1_2;
        } catch (Throwable v1_0) {
            v3_1.__db.endTransaction();
            v3_1.__preparedStmtOfDeleteCompleted.release(v0_2);
            throw v1_0;
        }
    }

    public long insert(com.yunke.module_db.bean.WxQueueItemDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfWxQueueItemDbBean.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public java.util.List queryByTask(String p33)
    {
        java.util.ArrayList v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM wx_queue_item WHERE task_id = ? ORDER BY create_time ASC", 1);
        if (p33 != 0) {
            v2_1.bindString(1, p33);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_sub_id");
            int v5_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_name");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "wechat_number");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "action_type");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "group_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "script_id_list_json");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_action_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "status");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "execute_type");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
            androidx.room.RoomSQLiteQuery v16 = v2_1;
            try {
                int v33_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
                java.util.ArrayList v2_3 = new java.util.ArrayList(v1_2.getCount());
            } catch (Throwable v0_2) {
                v1_2.close();
                v16.release();
                throw v0_2;
            }
            while (v1_2.moveToNext()) {
                int v18_1;
                if (!v1_2.isNull(v0_5)) {
                    v18_1 = v1_2.getString(v0_5);
                } else {
                    v18_1 = 0;
                }
                String v19;
                if (!v1_2.isNull(v4_1)) {
                    v19 = v1_2.getString(v4_1);
                } else {
                    v19 = 0;
                }
                String v20;
                if (!v1_2.isNull(v5_0)) {
                    v20 = v1_2.getString(v5_0);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v1_2.isNull(v6_1)) {
                    v21 = v1_2.getString(v6_1);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v1_2.isNull(v7_1)) {
                    v22 = v1_2.getString(v7_1);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v1_2.isNull(v8_1)) {
                    v23 = v1_2.getString(v8_1);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v1_2.isNull(v9_1)) {
                    v24 = v1_2.getString(v9_1);
                } else {
                    v24 = 0;
                }
                String v25;
                if (!v1_2.isNull(v10_1)) {
                    v25 = v1_2.getString(v10_1);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v1_2.isNull(v11_1)) {
                    v26 = v1_2.getString(v11_1);
                } else {
                    v26 = 0;
                }
                String v31;
                long v27 = v1_2.getLong(v12_1);
                int v29 = v1_2.getInt(v13_1);
                int v30 = v1_2.getInt(v14_1);
                if (!v1_2.isNull(v15_1)) {
                    v31 = v1_2.getString(v15_1);
                } else {
                    v31 = 0;
                }
                com.yunke.module_db.bean.WxQueueItemDbBean v3_13 = new com.yunke.module_db.bean.WxQueueItemDbBean(v18_1, v19, v20, v21, v22, v23, v24, v25, v26, v27, v29, v30, v31);
                Throwable v17_2 = v0_5;
                int v18_0 = v5_0;
                Throwable v0_3 = v33_2;
                int v33_1 = v4_1;
                v3_13.setId(v1_2.getLong(v0_3));
                v2_3.add(v3_13);
                v4_1 = v33_1;
                v33_2 = v0_3;
                v0_5 = v17_2;
                v5_0 = v18_0;
            }
            v1_2.close();
            v16.release();
            return v2_3;
        } catch (Throwable v0_2) {
            v16 = v2_1;
        }
    }

    public java.util.List queryPendingByTask(String p33)
    {
        java.util.ArrayList v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM wx_queue_item WHERE task_id = ? AND status = 0 ORDER BY create_time ASC", 1);
        if (p33 != 0) {
            v2_1.bindString(1, p33);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_sub_id");
            int v5_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_name");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "wechat_number");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "action_type");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "group_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "script_id_list_json");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_action_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "status");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "execute_type");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
            androidx.room.RoomSQLiteQuery v16 = v2_1;
            try {
                int v33_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
                java.util.ArrayList v2_3 = new java.util.ArrayList(v1_2.getCount());
            } catch (Throwable v0_2) {
                v1_2.close();
                v16.release();
                throw v0_2;
            }
            while (v1_2.moveToNext()) {
                int v18_1;
                if (!v1_2.isNull(v0_5)) {
                    v18_1 = v1_2.getString(v0_5);
                } else {
                    v18_1 = 0;
                }
                String v19;
                if (!v1_2.isNull(v4_1)) {
                    v19 = v1_2.getString(v4_1);
                } else {
                    v19 = 0;
                }
                String v20;
                if (!v1_2.isNull(v5_0)) {
                    v20 = v1_2.getString(v5_0);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v1_2.isNull(v6_1)) {
                    v21 = v1_2.getString(v6_1);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v1_2.isNull(v7_1)) {
                    v22 = v1_2.getString(v7_1);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v1_2.isNull(v8_1)) {
                    v23 = v1_2.getString(v8_1);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v1_2.isNull(v9_1)) {
                    v24 = v1_2.getString(v9_1);
                } else {
                    v24 = 0;
                }
                String v25;
                if (!v1_2.isNull(v10_1)) {
                    v25 = v1_2.getString(v10_1);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v1_2.isNull(v11_1)) {
                    v26 = v1_2.getString(v11_1);
                } else {
                    v26 = 0;
                }
                String v31;
                long v27 = v1_2.getLong(v12_1);
                int v29 = v1_2.getInt(v13_1);
                int v30 = v1_2.getInt(v14_1);
                if (!v1_2.isNull(v15_1)) {
                    v31 = v1_2.getString(v15_1);
                } else {
                    v31 = 0;
                }
                com.yunke.module_db.bean.WxQueueItemDbBean v3_13 = new com.yunke.module_db.bean.WxQueueItemDbBean(v18_1, v19, v20, v21, v22, v23, v24, v25, v26, v27, v29, v30, v31);
                Throwable v17_2 = v0_5;
                int v18_0 = v5_0;
                Throwable v0_3 = v33_2;
                int v33_1 = v4_1;
                v3_13.setId(v1_2.getLong(v0_3));
                v2_3.add(v3_13);
                v4_1 = v33_1;
                v33_2 = v0_3;
                v0_5 = v17_2;
                v5_0 = v18_0;
            }
            v1_2.close();
            v16.release();
            return v2_3;
        } catch (Throwable v0_2) {
            v16 = v2_1;
        }
    }

    public int resetStuckByTask(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfResetStuckByTask.acquire();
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
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfResetStuckByTask;
            v2_1.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfResetStuckByTask.release(v0_2);
            throw v3_2;
        }
    }

    public int updateStatus(long p5, int p7, int p8)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateStatus.acquire();
        v0_2.bindLong(1, ((long) p7));
        v0_2.bindLong(2, ((long) p8));
        v0_2.bindLong(3, p5);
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
