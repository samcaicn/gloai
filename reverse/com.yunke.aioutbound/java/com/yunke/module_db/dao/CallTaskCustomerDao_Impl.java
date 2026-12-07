package com.yunke.module_db.dao;
public final class CallTaskCustomerDao_Impl implements com.yunke.module_db.dao.CallTaskCustomerDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfCallTaskCustomerDbBean;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateRemark;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateTaskId;

    public CallTaskCustomerDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfCallTaskCustomerDbBean = new com.yunke.module_db.dao.CallTaskCustomerDao_Impl$1(this, p2);
        this.__preparedStmtOfDelete = new com.yunke.module_db.dao.CallTaskCustomerDao_Impl$2(this, p2);
        this.__preparedStmtOfUpdateRemark = new com.yunke.module_db.dao.CallTaskCustomerDao_Impl$3(this, p2);
        this.__preparedStmtOfUpdateTaskId = new com.yunke.module_db.dao.CallTaskCustomerDao_Impl$4(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void delete(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelete.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfDelete;
            v2_1.release(v0_2);
            return;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfDelete.release(v0_2);
            throw v3_3;
        }
    }

    public long insert(com.yunke.module_db.bean.CallTaskCustomerDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfCallTaskCustomerDbBean.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public java.util.List query()
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_task_customer", 0);
        this.__db.assertNotSuspendingTransaction();
        int v3_9 = 0;
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "customer_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "customer_name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "remark");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "initiate_remark");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "receive_remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "additional_notes");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "task_id");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v2_0.getCount());
        } catch (Throwable v0_3) {
            v2_0.close();
            v1_1.release();
            throw v0_3;
        }
        while (v2_0.moveToNext()) {
            String v17;
            if (!v2_0.isNull(v0_2)) {
                v17 = v2_0.getString(v0_2);
            } else {
                v17 = v3_9;
            }
            String v18;
            if (!v2_0.isNull(v4_0)) {
                v18 = v2_0.getString(v4_0);
            } else {
                v18 = v3_9;
            }
            String v19;
            if (!v2_0.isNull(v5_1)) {
                v19 = v2_0.getString(v5_1);
            } else {
                v19 = v3_9;
            }
            String v20;
            if (!v2_0.isNull(v6_1)) {
                v20 = v2_0.getString(v6_1);
            } else {
                v20 = v3_9;
            }
            String v21;
            if (!v2_0.isNull(v7_1)) {
                v21 = v2_0.getString(v7_1);
            } else {
                v21 = v3_9;
            }
            String v22;
            if (!v2_0.isNull(v8_1)) {
                v22 = v2_0.getString(v8_1);
            } else {
                v22 = v3_9;
            }
            int v3_2;
            com.yunke.module_db.bean.CallTaskCustomerDbBean v15_14 = new com.yunke.module_db.bean.CallTaskCustomerDbBean(v17, v18, v19, v20, v21, v22);
            int v16_2 = v4_0;
            v15_14.setDbID(v2_0.getLong(v9_1));
            if (!v2_0.isNull(v10_1)) {
                v3_2 = v2_0.getString(v10_1);
            } else {
                v3_2 = 0;
            }
            int v3_4;
            v15_14.setInitiateRemark(v3_2);
            if (!v2_0.isNull(v11_1)) {
                v3_4 = v2_0.getString(v11_1);
            } else {
                v3_4 = 0;
            }
            int v3_6;
            v15_14.setReceiveRemark(v3_4);
            if (!v2_0.isNull(v12_1)) {
                v3_6 = v2_0.getString(v12_1);
            } else {
                v3_6 = 0;
            }
            int v3_8;
            v15_14.setAdditionalNotes(v3_6);
            if (!v2_0.isNull(v13_1)) {
                v3_8 = v2_0.getString(v13_1);
            } else {
                v3_8 = 0;
            }
            v15_14.setTaskId(v3_8);
            v14_1.add(v15_14);
            v4_0 = v16_2;
            v3_9 = 0;
        }
        v2_0.close();
        v1_1.release();
        return v14_1;
    }

    public java.util.List query(String p24)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_task_customer  where cell_phone = ?", 1);
        if (p24 != 0) {
            v2_1.bindString(1, p24);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        int v3_7 = 0;
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "initiate_remark");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "receive_remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "additional_notes");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_id");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v1_2.getCount());
        } catch (Throwable v0_2) {
            v1_2.close();
            v2_1.release();
            throw v0_2;
        }
        while (v1_2.moveToNext()) {
            String v17;
            if (!v1_2.isNull(v0_4)) {
                v17 = v1_2.getString(v0_4);
            } else {
                v17 = v3_7;
            }
            String v18;
            if (!v1_2.isNull(v4_0)) {
                v18 = v1_2.getString(v4_0);
            } else {
                v18 = v3_7;
            }
            String v19;
            if (!v1_2.isNull(v5_1)) {
                v19 = v1_2.getString(v5_1);
            } else {
                v19 = v3_7;
            }
            String v20;
            if (!v1_2.isNull(v6_1)) {
                v20 = v1_2.getString(v6_1);
            } else {
                v20 = v3_7;
            }
            String v21;
            if (!v1_2.isNull(v7_1)) {
                v21 = v1_2.getString(v7_1);
            } else {
                v21 = v3_7;
            }
            String v22;
            if (!v1_2.isNull(v8_1)) {
                v22 = v1_2.getString(v8_1);
            } else {
                v22 = v3_7;
            }
            int v3_2;
            com.yunke.module_db.bean.CallTaskCustomerDbBean v15_0 = new com.yunke.module_db.bean.CallTaskCustomerDbBean(v17, v18, v19, v20, v21, v22);
            int v24_1 = v4_0;
            v15_0.setDbID(v1_2.getLong(v9_1));
            if (!v1_2.isNull(v10_1)) {
                v3_2 = v1_2.getString(v10_1);
            } else {
                v3_2 = 0;
            }
            int v3_4;
            v15_0.setInitiateRemark(v3_2);
            if (!v1_2.isNull(v11_1)) {
                v3_4 = v1_2.getString(v11_1);
            } else {
                v3_4 = 0;
            }
            int v3_6;
            v15_0.setReceiveRemark(v3_4);
            if (!v1_2.isNull(v12_1)) {
                v3_6 = v1_2.getString(v12_1);
            } else {
                v3_6 = 0;
            }
            int v3_9;
            v15_0.setAdditionalNotes(v3_6);
            if (!v1_2.isNull(v13_1)) {
                v3_9 = v1_2.getString(v13_1);
            } else {
                v3_9 = 0;
            }
            v15_0.setTaskId(v3_9);
            v14_1.add(v15_0);
            v4_0 = v24_1;
            v3_7 = 0;
        }
        v1_2.close();
        v2_1.release();
        return v14_1;
    }

    public java.util.List query(String p24, String p25)
    {
        androidx.room.RoomSQLiteQuery v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_task_customer  where cell_phone = ?  AND task_id=? LIMIT 1", 2);
        if (p24 != null) {
            v3_0.bindString(1, p24);
        } else {
            v3_0.bindNull(1);
        }
        if (p25 != null) {
            v3_0.bindString(2, p25);
        } else {
            v3_0.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        int v2_9 = 0;
        android.database.Cursor v1_3 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "customer_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "customer_name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "remark");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "initiate_remark");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "receive_remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "additional_notes");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "task_id");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v1_3.getCount());
        } catch (Throwable v0_1) {
            androidx.room.RoomSQLiteQuery v16_0 = v3_0;
            v1_3.close();
            v16_0.release();
            throw v0_1;
        }
        while (v1_3.moveToNext()) {
            String v17;
            if (!v1_3.isNull(v0_4)) {
                v17 = v1_3.getString(v0_4);
            } else {
                v17 = v2_9;
            }
            String v18;
            if (!v1_3.isNull(v4_1)) {
                v18 = v1_3.getString(v4_1);
            } else {
                v18 = v2_9;
            }
            String v19;
            if (!v1_3.isNull(v5_1)) {
                v19 = v1_3.getString(v5_1);
            } else {
                v19 = v2_9;
            }
            String v20;
            if (!v1_3.isNull(v6_1)) {
                v20 = v1_3.getString(v6_1);
            } else {
                v20 = v2_9;
            }
            String v21;
            if (!v1_3.isNull(v7_1)) {
                v21 = v1_3.getString(v7_1);
            } else {
                v21 = v2_9;
            }
            String v22;
            if (!v1_3.isNull(v8_1)) {
                v22 = v1_3.getString(v8_1);
            } else {
                v22 = v2_9;
            }
            com.yunke.module_db.bean.CallTaskCustomerDbBean v15_2 = new com.yunke.module_db.bean.CallTaskCustomerDbBean(v17, v18, v19, v20, v21, v22);
            v16_0 = v3_0;
            try {
                int v2_2;
                v15_2.setDbID(v1_3.getLong(v9_1));
            } catch (Throwable v0_1) {
            }
            if (!v1_3.isNull(v10_1)) {
                v2_2 = v1_3.getString(v10_1);
            } else {
                v2_2 = 0;
            }
            int v2_4;
            v15_2.setInitiateRemark(v2_2);
            if (!v1_3.isNull(v11_1)) {
                v2_4 = v1_3.getString(v11_1);
            } else {
                v2_4 = 0;
            }
            int v2_6;
            v15_2.setReceiveRemark(v2_4);
            if (!v1_3.isNull(v12_1)) {
                v2_6 = v1_3.getString(v12_1);
            } else {
                v2_6 = 0;
            }
            int v2_8;
            v15_2.setAdditionalNotes(v2_6);
            if (!v1_3.isNull(v13_1)) {
                v2_8 = v1_3.getString(v13_1);
            } else {
                v2_8 = 0;
            }
            v15_2.setTaskId(v2_8);
            v14_1.add(v15_2);
            v3_0 = v16_0;
            v2_9 = 0;
        }
        androidx.room.RoomSQLiteQuery v16_3 = v3_0;
        v1_3.close();
        v16_3.release();
        return v14_1;
    }

    public java.util.List queryByTask(String p24)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_task_customer  where task_id = ?", 1);
        if (p24 != 0) {
            v2_1.bindString(1, p24);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        int v3_7 = 0;
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "initiate_remark");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "receive_remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "additional_notes");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_id");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v1_2.getCount());
        } catch (Throwable v0_2) {
            v1_2.close();
            v2_1.release();
            throw v0_2;
        }
        while (v1_2.moveToNext()) {
            String v17;
            if (!v1_2.isNull(v0_4)) {
                v17 = v1_2.getString(v0_4);
            } else {
                v17 = v3_7;
            }
            String v18;
            if (!v1_2.isNull(v4_0)) {
                v18 = v1_2.getString(v4_0);
            } else {
                v18 = v3_7;
            }
            String v19;
            if (!v1_2.isNull(v5_1)) {
                v19 = v1_2.getString(v5_1);
            } else {
                v19 = v3_7;
            }
            String v20;
            if (!v1_2.isNull(v6_1)) {
                v20 = v1_2.getString(v6_1);
            } else {
                v20 = v3_7;
            }
            String v21;
            if (!v1_2.isNull(v7_1)) {
                v21 = v1_2.getString(v7_1);
            } else {
                v21 = v3_7;
            }
            String v22;
            if (!v1_2.isNull(v8_1)) {
                v22 = v1_2.getString(v8_1);
            } else {
                v22 = v3_7;
            }
            int v3_2;
            com.yunke.module_db.bean.CallTaskCustomerDbBean v15_0 = new com.yunke.module_db.bean.CallTaskCustomerDbBean(v17, v18, v19, v20, v21, v22);
            int v24_1 = v4_0;
            v15_0.setDbID(v1_2.getLong(v9_1));
            if (!v1_2.isNull(v10_1)) {
                v3_2 = v1_2.getString(v10_1);
            } else {
                v3_2 = 0;
            }
            int v3_4;
            v15_0.setInitiateRemark(v3_2);
            if (!v1_2.isNull(v11_1)) {
                v3_4 = v1_2.getString(v11_1);
            } else {
                v3_4 = 0;
            }
            int v3_6;
            v15_0.setReceiveRemark(v3_4);
            if (!v1_2.isNull(v12_1)) {
                v3_6 = v1_2.getString(v12_1);
            } else {
                v3_6 = 0;
            }
            int v3_9;
            v15_0.setAdditionalNotes(v3_6);
            if (!v1_2.isNull(v13_1)) {
                v3_9 = v1_2.getString(v13_1);
            } else {
                v3_9 = 0;
            }
            v15_0.setTaskId(v3_9);
            v14_1.add(v15_0);
            v4_0 = v24_1;
            v3_7 = 0;
        }
        v1_2.close();
        v2_1.release();
        return v14_1;
    }

    public int updateRemark(long p3, String p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateRemark.acquire();
        if (p5 != 0) {
            v0_2.bindString(1, p5);
        } else {
            v0_2.bindNull(1);
        }
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        v0_2.bindLong(3, p3);
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdateRemark;
            v2_1.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdateRemark.release(v0_2);
            throw v3_3;
        }
    }

    public int updateTaskId(String p3, String p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateTaskId.acquire();
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        if (p3 != null) {
            v0_2.bindString(2, p3);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdateTaskId;
            v2_1.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdateTaskId.release(v0_2);
            throw v3_3;
        }
    }
}
