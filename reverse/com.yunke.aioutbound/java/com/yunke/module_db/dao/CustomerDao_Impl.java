package com.yunke.module_db.dao;
public final class CustomerDao_Impl implements com.yunke.module_db.dao.CustomerDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfCustomerDbBean;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete_1;

    public CustomerDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfCustomerDbBean = new com.yunke.module_db.dao.CustomerDao_Impl$1(this, p2);
        this.__preparedStmtOfDelete = new com.yunke.module_db.dao.CustomerDao_Impl$2(this, p2);
        this.__preparedStmtOfDelete_1 = new com.yunke.module_db.dao.CustomerDao_Impl$3(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void delete()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelete_1.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v3_1 = this.__preparedStmtOfDelete_1;
            v3_1.release(v0_2);
            return;
        } catch (Throwable v1_1) {
            v3_1.__db.endTransaction();
            v3_1.__preparedStmtOfDelete_1.release(v0_2);
            throw v1_1;
        }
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

    public long insert(com.yunke.module_db.bean.CustomerDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfCustomerDbBean.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public void insert(java.util.List p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfCustomerDbBean.insert(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }

    public java.util.List query(int p46, int p47)
    {
        java.util.ArrayList v1_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM customer  ORDER BY first_char ASC LIMIT ? , ?", 2);
        v1_2.bindLong(1, ((long) p46));
        v1_2.bindLong(2, ((long) p47));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_2, 0, 0);
        try {
            int v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "customer_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "customer_name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "group_id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "group_name");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "user_id");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "editor_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "create_time");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "update_time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "follow_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "last_action_time");
            androidx.room.RoomSQLiteQuery v16 = v1_2;
            try {
                Throwable v46_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "last_connect_time");
                int v47_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "version_time");
                int v17_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "first_char");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "wechat_id");
                int v19_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "task_id");
                int v20_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "plan_id");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "_id");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "remark");
                int v23_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "last_to_sea_time");
                java.util.ArrayList v1_1 = new java.util.ArrayList(v2_2.getCount());
            } catch (int v0_11) {
                v2_2.close();
                v16.release();
                throw v0_11;
            }
            while (v2_2.moveToNext()) {
                int v25_0;
                if (!v2_2.isNull(v0_4)) {
                    v25_0 = v2_2.getString(v0_4);
                } else {
                    v25_0 = 0;
                }
                String v26;
                if (!v2_2.isNull(v4_1)) {
                    v26 = v2_2.getString(v4_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v2_2.isNull(v5_1)) {
                    v27 = v2_2.getString(v5_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v2_2.isNull(v6_1)) {
                    v28 = v2_2.getString(v6_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v2_2.isNull(v7_1)) {
                    v29 = v2_2.getString(v7_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v2_2.isNull(v8_1)) {
                    v30 = v2_2.getString(v8_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v2_2.isNull(v9_1)) {
                    v31 = v2_2.getString(v9_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v2_2.isNull(v10_1)) {
                    v32 = v2_2.getString(v10_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v2_2.isNull(v11_1)) {
                    v33 = v2_2.getString(v11_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v2_2.isNull(v12_1)) {
                    v34 = v2_2.getString(v12_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v2_2.isNull(v13_1)) {
                    v35 = v2_2.getString(v13_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v2_2.isNull(v14_1)) {
                    v36 = v2_2.getString(v14_1);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v2_2.isNull(v15_1)) {
                    v37 = v2_2.getString(v15_1);
                } else {
                    v37 = 0;
                }
                int v3_29 = v23_5;
                int v0_3;
                Throwable v46_1;
                String v38_1;
                if (!v2_2.isNull(v3_29)) {
                    v0_3 = v46_2;
                    v46_1 = v0_4;
                    v38_1 = v2_2.getString(v3_29);
                } else {
                    v0_3 = v46_2;
                    v46_1 = v0_4;
                    v38_1 = 0;
                }
                String v39;
                if (!v2_2.isNull(v0_3)) {
                    v39 = v2_2.getString(v0_3);
                } else {
                    v39 = 0;
                }
                int v23_4 = v0_3;
                int v0_5 = v47_1;
                String v40;
                if (!v2_2.isNull(v0_5)) {
                    v40 = v2_2.getString(v0_5);
                } else {
                    v40 = 0;
                }
                v47_1 = v0_5;
                int v0_6 = v17_2;
                String v41;
                if (!v2_2.isNull(v0_6)) {
                    v41 = v2_2.getString(v0_6);
                } else {
                    v41 = 0;
                }
                v17_2 = v0_6;
                int v0_7 = v18_2;
                String v42;
                if (!v2_2.isNull(v0_7)) {
                    v42 = v2_2.getString(v0_7);
                } else {
                    v42 = 0;
                }
                v18_2 = v0_7;
                int v0_8 = v19_2;
                String v43;
                if (!v2_2.isNull(v0_8)) {
                    v43 = v2_2.getString(v0_8);
                } else {
                    v43 = 0;
                }
                v19_2 = v0_8;
                int v0_9 = v20_2;
                String v44;
                if (!v2_2.isNull(v0_9)) {
                    v44 = v2_2.getString(v0_9);
                } else {
                    v44 = 0;
                }
                int v5_3;
                v20_2 = v0_9;
                int v0_10 = new com.yunke.module_db.bean.CustomerDbBean(v25_0, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38_1, v39, v40, v41, v42, v43, v44);
                int v24_4 = v3_29;
                int v25_1 = v5_1;
                int v3_30 = v21_1;
                int v21_0 = v4_1;
                v0_10.setDbID(v2_2.getLong(v3_30));
                int v4_3 = v22;
                if (!v2_2.isNull(v4_3)) {
                    v5_3 = v2_2.getString(v4_3);
                } else {
                    v5_3 = 0;
                }
                v0_10.setRemark(v5_3);
                v1_1.add(v0_10);
                v0_4 = v46_1;
                v22 = v4_3;
                v4_1 = v21_0;
                v46_2 = v23_4;
                v23_5 = v24_4;
                v5_1 = v25_1;
                v21_1 = v3_30;
            }
            v2_2.close();
            v16.release();
            return v1_1;
        } catch (int v0_11) {
            v16 = v1_2;
        }
    }

    public java.util.List query(String p47)
    {
        java.util.ArrayList v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM customer  where cell_phone = ? LIMIT 1", 1);
        if (p47 != 0) {
            v2_1.bindString(1, p47);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            int v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "group_id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "group_name");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "user_id");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "editor_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "update_time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "follow_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "last_action_time");
            androidx.room.RoomSQLiteQuery v16 = v2_1;
            try {
                int v47_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "last_connect_time");
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "version_time");
                int v18_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "first_char");
                int v19_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "wechat_id");
                int v20_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_id");
                Throwable v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "plan_id");
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
                int v24_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "last_to_sea_time");
                java.util.ArrayList v2_19 = new java.util.ArrayList(v1_2.getCount());
            } catch (int v0_11) {
                v1_2.close();
                v16.release();
                throw v0_11;
            }
            while (v1_2.moveToNext()) {
                int v26_0;
                if (!v1_2.isNull(v0_3)) {
                    v26_0 = v1_2.getString(v0_3);
                } else {
                    v26_0 = 0;
                }
                String v27;
                if (!v1_2.isNull(v4_1)) {
                    v27 = v1_2.getString(v4_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v1_2.isNull(v5_1)) {
                    v28 = v1_2.getString(v5_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v1_2.isNull(v6_1)) {
                    v29 = v1_2.getString(v6_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v1_2.isNull(v7_1)) {
                    v30 = v1_2.getString(v7_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v1_2.isNull(v8_1)) {
                    v31 = v1_2.getString(v8_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v1_2.isNull(v9_1)) {
                    v32 = v1_2.getString(v9_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v1_2.isNull(v10_1)) {
                    v33 = v1_2.getString(v10_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v1_2.isNull(v11_1)) {
                    v34 = v1_2.getString(v11_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v1_2.isNull(v12_1)) {
                    v35 = v1_2.getString(v12_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v1_2.isNull(v13_1)) {
                    v36 = v1_2.getString(v13_1);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v1_2.isNull(v14_1)) {
                    v37 = v1_2.getString(v14_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v1_2.isNull(v15_1)) {
                    v38 = v1_2.getString(v15_1);
                } else {
                    v38 = 0;
                }
                int v3_27 = v24_15;
                String v39_1;
                int v47_1;
                int v0_4;
                if (!v1_2.isNull(v3_27)) {
                    v0_4 = v47_2;
                    v47_1 = v0_3;
                    v39_1 = v1_2.getString(v3_27);
                } else {
                    v0_4 = v47_2;
                    v47_1 = v0_3;
                    v39_1 = 0;
                }
                int v0_5;
                int v17_0;
                String v40_1;
                if (!v1_2.isNull(v0_4)) {
                    v17_0 = v0_4;
                    v0_5 = v17_1;
                    v40_1 = v1_2.getString(v0_4);
                } else {
                    v17_0 = v0_4;
                    v0_5 = v17_1;
                    v40_1 = 0;
                }
                int v18_0;
                String v41_1;
                int v0_6;
                if (!v1_2.isNull(v0_5)) {
                    v18_0 = v0_5;
                    v0_6 = v18_1;
                    v41_1 = v1_2.getString(v0_5);
                } else {
                    v18_0 = v0_5;
                    v0_6 = v18_1;
                    v41_1 = 0;
                }
                int v19_0;
                int v0_7;
                String v42_1;
                if (!v1_2.isNull(v0_6)) {
                    v19_0 = v0_6;
                    v0_7 = v19_1;
                    v42_1 = v1_2.getString(v0_6);
                } else {
                    v19_0 = v0_6;
                    v0_7 = v19_1;
                    v42_1 = 0;
                }
                int v0_8;
                String v43_1;
                int v20_0;
                if (!v1_2.isNull(v0_7)) {
                    v20_0 = v0_7;
                    v0_8 = v20_1;
                    v43_1 = v1_2.getString(v0_7);
                } else {
                    v20_0 = v0_7;
                    v0_8 = v20_1;
                    v43_1 = 0;
                }
                String v44_1;
                Throwable v21_0;
                int v0_9;
                if (!v1_2.isNull(v0_8)) {
                    v21_0 = v0_8;
                    v0_9 = v21_1;
                    v44_1 = v1_2.getString(v0_8);
                } else {
                    v21_0 = v0_8;
                    v0_9 = v21_1;
                    v44_1 = 0;
                }
                String v45;
                if (!v1_2.isNull(v0_9)) {
                    v45 = v1_2.getString(v0_9);
                } else {
                    v45 = 0;
                }
                int v5_3;
                int v24_14 = v0_9;
                int v0_10 = new com.yunke.module_db.bean.CustomerDbBean(v26_0, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39_1, v40_1, v41_1, v42_1, v43_1, v44_1, v45);
                int v25_2 = v3_27;
                int v26_1 = v5_1;
                int v3_28 = v22_1;
                int v22_0 = v4_1;
                v0_10.setDbID(v1_2.getLong(v3_28));
                int v4_3 = v23;
                if (!v1_2.isNull(v4_3)) {
                    v5_3 = v1_2.getString(v4_3);
                } else {
                    v5_3 = 0;
                }
                v0_10.setRemark(v5_3);
                v2_19.add(v0_10);
                v0_3 = v47_1;
                v23 = v4_3;
                v47_2 = v17_0;
                v17_1 = v18_0;
                v18_1 = v19_0;
                v19_1 = v20_0;
                v20_1 = v21_0;
                v4_1 = v22_0;
                v21_1 = v24_14;
                v24_15 = v25_2;
                v5_1 = v26_1;
                v22_1 = v3_28;
            }
            v1_2.close();
            v16.release();
            return v2_19;
        } catch (int v0_11) {
            v16 = v2_1;
        }
    }

    public java.util.List queryAll()
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM customer  ORDER BY version_time ASC", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "customer_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "customer_name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "group_id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "group_name");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "user_id");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "editor_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "create_time");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "update_time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "follow_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "last_action_time");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "last_connect_time");
                int v18_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "version_time");
                int v19_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "first_char");
                int v20_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "wechat_id");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "task_id");
                Throwable v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "plan_id");
                int v23_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "_id");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "remark");
                int v25_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "last_to_sea_time");
                java.util.ArrayList v1_19 = new java.util.ArrayList(v2_0.getCount());
            } catch (int v0_10) {
                v2_0.close();
                v16.release();
                throw v0_10;
            }
            while (v2_0.moveToNext()) {
                int v27_0;
                if (!v2_0.isNull(v0_2)) {
                    v27_0 = v2_0.getString(v0_2);
                } else {
                    v27_0 = 0;
                }
                String v28;
                if (!v2_0.isNull(v4_1)) {
                    v28 = v2_0.getString(v4_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v2_0.isNull(v5_1)) {
                    v29 = v2_0.getString(v5_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v2_0.isNull(v6_1)) {
                    v30 = v2_0.getString(v6_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v2_0.isNull(v7_1)) {
                    v31 = v2_0.getString(v7_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v2_0.isNull(v8_1)) {
                    v32 = v2_0.getString(v8_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v2_0.isNull(v9_1)) {
                    v33 = v2_0.getString(v9_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v2_0.isNull(v10_1)) {
                    v34 = v2_0.getString(v10_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v2_0.isNull(v11_1)) {
                    v35 = v2_0.getString(v11_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v2_0.isNull(v12_1)) {
                    v36 = v2_0.getString(v12_1);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v2_0.isNull(v13_1)) {
                    v37 = v2_0.getString(v13_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v2_0.isNull(v14_1)) {
                    v38 = v2_0.getString(v14_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v2_0.isNull(v15_1)) {
                    v39 = v2_0.getString(v15_1);
                } else {
                    v39 = 0;
                }
                int v3_26 = v25_15;
                int v17_0;
                int v0_3;
                String v40_1;
                if (!v2_0.isNull(v3_26)) {
                    v17_0 = v0_2;
                    v0_3 = v17_1;
                    v40_1 = v2_0.getString(v3_26);
                } else {
                    v17_0 = v0_2;
                    v0_3 = v17_1;
                    v40_1 = 0;
                }
                String v41_1;
                int v0_4;
                int v18_0;
                if (!v2_0.isNull(v0_3)) {
                    v18_0 = v0_3;
                    v0_4 = v18_1;
                    v41_1 = v2_0.getString(v0_3);
                } else {
                    v18_0 = v0_3;
                    v0_4 = v18_1;
                    v41_1 = 0;
                }
                int v0_5;
                int v19_0;
                String v42_1;
                if (!v2_0.isNull(v0_4)) {
                    v19_0 = v0_4;
                    v0_5 = v19_1;
                    v42_1 = v2_0.getString(v0_4);
                } else {
                    v19_0 = v0_4;
                    v0_5 = v19_1;
                    v42_1 = 0;
                }
                int v0_6;
                int v20_0;
                String v43_1;
                if (!v2_0.isNull(v0_5)) {
                    v20_0 = v0_5;
                    v0_6 = v20_1;
                    v43_1 = v2_0.getString(v0_5);
                } else {
                    v20_0 = v0_5;
                    v0_6 = v20_1;
                    v43_1 = 0;
                }
                int v0_7;
                String v44_1;
                int v21_0;
                if (!v2_0.isNull(v0_6)) {
                    v21_0 = v0_6;
                    v0_7 = v21_1;
                    v44_1 = v2_0.getString(v0_6);
                } else {
                    v21_0 = v0_6;
                    v0_7 = v21_1;
                    v44_1 = 0;
                }
                int v0_8;
                String v45_1;
                Throwable v22_0;
                if (!v2_0.isNull(v0_7)) {
                    v22_0 = v0_7;
                    v0_8 = v22_1;
                    v45_1 = v2_0.getString(v0_7);
                } else {
                    v22_0 = v0_7;
                    v0_8 = v22_1;
                    v45_1 = 0;
                }
                String v46;
                if (!v2_0.isNull(v0_8)) {
                    v46 = v2_0.getString(v0_8);
                } else {
                    v46 = 0;
                }
                int v5_3;
                int v25_14 = v0_8;
                int v0_9 = new com.yunke.module_db.bean.CustomerDbBean(v27_0, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40_1, v41_1, v42_1, v43_1, v44_1, v45_1, v46);
                int v26_2 = v3_26;
                int v27_1 = v5_1;
                int v3_27 = v23_1;
                int v23_0 = v4_1;
                v0_9.setDbID(v2_0.getLong(v3_27));
                int v4_3 = v24;
                if (!v2_0.isNull(v4_3)) {
                    v5_3 = v2_0.getString(v4_3);
                } else {
                    v5_3 = 0;
                }
                v0_9.setRemark(v5_3);
                v1_19.add(v0_9);
                v24 = v4_3;
                v0_2 = v17_0;
                v17_1 = v18_0;
                v18_1 = v19_0;
                v19_1 = v20_0;
                v20_1 = v21_0;
                v21_1 = v22_0;
                v4_1 = v23_0;
                v22_1 = v25_14;
                v25_15 = v26_2;
                v5_1 = v27_1;
                v23_1 = v3_27;
            }
            v2_0.close();
            v16.release();
            return v1_19;
        } catch (int v0_10) {
            v16 = v1_1;
        }
    }

    public java.util.List queryById(String p47)
    {
        java.util.ArrayList v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM customer  where customer_id = ? LIMIT 1", 1);
        if (p47 != 0) {
            v2_1.bindString(1, p47);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            int v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "group_id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "group_name");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "user_id");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "editor_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "update_time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "follow_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "last_action_time");
            androidx.room.RoomSQLiteQuery v16 = v2_1;
            try {
                int v47_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "last_connect_time");
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "version_time");
                int v18_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "first_char");
                int v19_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "wechat_id");
                int v20_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_id");
                Throwable v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "plan_id");
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
                int v24_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "last_to_sea_time");
                java.util.ArrayList v2_19 = new java.util.ArrayList(v1_2.getCount());
            } catch (int v0_11) {
                v1_2.close();
                v16.release();
                throw v0_11;
            }
            while (v1_2.moveToNext()) {
                int v26_0;
                if (!v1_2.isNull(v0_3)) {
                    v26_0 = v1_2.getString(v0_3);
                } else {
                    v26_0 = 0;
                }
                String v27;
                if (!v1_2.isNull(v4_1)) {
                    v27 = v1_2.getString(v4_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v1_2.isNull(v5_1)) {
                    v28 = v1_2.getString(v5_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v1_2.isNull(v6_1)) {
                    v29 = v1_2.getString(v6_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v1_2.isNull(v7_1)) {
                    v30 = v1_2.getString(v7_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v1_2.isNull(v8_1)) {
                    v31 = v1_2.getString(v8_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v1_2.isNull(v9_1)) {
                    v32 = v1_2.getString(v9_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v1_2.isNull(v10_1)) {
                    v33 = v1_2.getString(v10_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v1_2.isNull(v11_1)) {
                    v34 = v1_2.getString(v11_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v1_2.isNull(v12_1)) {
                    v35 = v1_2.getString(v12_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v1_2.isNull(v13_1)) {
                    v36 = v1_2.getString(v13_1);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v1_2.isNull(v14_1)) {
                    v37 = v1_2.getString(v14_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v1_2.isNull(v15_1)) {
                    v38 = v1_2.getString(v15_1);
                } else {
                    v38 = 0;
                }
                int v3_27 = v24_15;
                int v47_1;
                int v0_4;
                String v39_1;
                if (!v1_2.isNull(v3_27)) {
                    v0_4 = v47_2;
                    v47_1 = v0_3;
                    v39_1 = v1_2.getString(v3_27);
                } else {
                    v0_4 = v47_2;
                    v47_1 = v0_3;
                    v39_1 = 0;
                }
                String v40_1;
                int v0_5;
                int v17_0;
                if (!v1_2.isNull(v0_4)) {
                    v17_0 = v0_4;
                    v0_5 = v17_1;
                    v40_1 = v1_2.getString(v0_4);
                } else {
                    v17_0 = v0_4;
                    v0_5 = v17_1;
                    v40_1 = 0;
                }
                int v18_0;
                int v0_6;
                String v41_1;
                if (!v1_2.isNull(v0_5)) {
                    v18_0 = v0_5;
                    v0_6 = v18_1;
                    v41_1 = v1_2.getString(v0_5);
                } else {
                    v18_0 = v0_5;
                    v0_6 = v18_1;
                    v41_1 = 0;
                }
                int v19_0;
                String v42_1;
                int v0_7;
                if (!v1_2.isNull(v0_6)) {
                    v19_0 = v0_6;
                    v0_7 = v19_1;
                    v42_1 = v1_2.getString(v0_6);
                } else {
                    v19_0 = v0_6;
                    v0_7 = v19_1;
                    v42_1 = 0;
                }
                int v20_0;
                String v43_1;
                int v0_8;
                if (!v1_2.isNull(v0_7)) {
                    v20_0 = v0_7;
                    v0_8 = v20_1;
                    v43_1 = v1_2.getString(v0_7);
                } else {
                    v20_0 = v0_7;
                    v0_8 = v20_1;
                    v43_1 = 0;
                }
                int v0_9;
                Throwable v21_0;
                String v44_1;
                if (!v1_2.isNull(v0_8)) {
                    v21_0 = v0_8;
                    v0_9 = v21_1;
                    v44_1 = v1_2.getString(v0_8);
                } else {
                    v21_0 = v0_8;
                    v0_9 = v21_1;
                    v44_1 = 0;
                }
                String v45;
                if (!v1_2.isNull(v0_9)) {
                    v45 = v1_2.getString(v0_9);
                } else {
                    v45 = 0;
                }
                int v5_3;
                int v24_14 = v0_9;
                int v0_10 = new com.yunke.module_db.bean.CustomerDbBean(v26_0, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39_1, v40_1, v41_1, v42_1, v43_1, v44_1, v45);
                int v25_2 = v3_27;
                int v26_1 = v5_1;
                int v3_28 = v22_1;
                int v22_0 = v4_1;
                v0_10.setDbID(v1_2.getLong(v3_28));
                int v4_3 = v23;
                if (!v1_2.isNull(v4_3)) {
                    v5_3 = v1_2.getString(v4_3);
                } else {
                    v5_3 = 0;
                }
                v0_10.setRemark(v5_3);
                v2_19.add(v0_10);
                v0_3 = v47_1;
                v23 = v4_3;
                v47_2 = v17_0;
                v17_1 = v18_0;
                v18_1 = v19_0;
                v19_1 = v20_0;
                v20_1 = v21_0;
                v4_1 = v22_0;
                v21_1 = v24_14;
                v24_15 = v25_2;
                v5_1 = v26_1;
                v22_1 = v3_28;
            }
            v1_2.close();
            v16.release();
            return v2_19;
        } catch (int v0_11) {
            v16 = v2_1;
        }
    }

    public java.util.List queryFormEditorID(String p45, int p46, int p47)
    {
        java.util.ArrayList v2_3 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM customer where editor_id  LIKE \'%\' || ? || \'%\'  ORDER BY first_char ASC LIMIT ? , ?", 3);
        if (p45 != null) {
            v2_3.bindString(1, p45);
        } else {
            v2_3.bindNull(1);
        }
        v2_3.bindLong(2, ((long) p46));
        v2_3.bindLong(3, ((long) p47));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_5 = androidx.room.util.DBUtil.query(this.__db, v2_3, 0, 0);
        try {
            int v0_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "customer_id");
            int v4_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "customer_name");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "group_id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "group_name");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "user_id");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "editor_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "create_time");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "update_time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "follow_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "last_action_time");
            androidx.room.RoomSQLiteQuery v16 = v2_3;
            try {
                Throwable v45_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "last_connect_time");
                int v46_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "version_time");
                int v47_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "first_char");
                int v17_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "wechat_id");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "task_id");
                int v19_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "plan_id");
                int v20_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "_id");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "remark");
                int v22_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "last_to_sea_time");
                java.util.ArrayList v2_1 = new java.util.ArrayList(v1_5.getCount());
            } catch (int v0_11) {
                v1_5.close();
                v16.release();
                throw v0_11;
            }
            while (v1_5.moveToNext()) {
                int v24_0;
                if (!v1_5.isNull(v0_8)) {
                    v24_0 = v1_5.getString(v0_8);
                } else {
                    v24_0 = 0;
                }
                String v25;
                if (!v1_5.isNull(v4_6)) {
                    v25 = v1_5.getString(v4_6);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v1_5.isNull(v5_2)) {
                    v26 = v1_5.getString(v5_2);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v1_5.isNull(v6_1)) {
                    v27 = v1_5.getString(v6_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v1_5.isNull(v7_1)) {
                    v28 = v1_5.getString(v7_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v1_5.isNull(v8_1)) {
                    v29 = v1_5.getString(v8_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v1_5.isNull(v9_1)) {
                    v30 = v1_5.getString(v9_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v1_5.isNull(v10_1)) {
                    v31 = v1_5.getString(v10_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v1_5.isNull(v11_1)) {
                    v32 = v1_5.getString(v11_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v1_5.isNull(v12_1)) {
                    v33 = v1_5.getString(v12_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v1_5.isNull(v13_1)) {
                    v34 = v1_5.getString(v13_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v1_5.isNull(v14_1)) {
                    v35 = v1_5.getString(v14_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v1_5.isNull(v15_1)) {
                    v36 = v1_5.getString(v15_1);
                } else {
                    v36 = 0;
                }
                int v3_28 = v22_0;
                Throwable v45_1;
                int v0_2;
                String v37_1;
                if (!v1_5.isNull(v3_28)) {
                    v0_2 = v45_2;
                    v45_1 = v0_8;
                    v37_1 = v1_5.getString(v3_28);
                } else {
                    v0_2 = v45_2;
                    v45_1 = v0_8;
                    v37_1 = 0;
                }
                String v38;
                if (!v1_5.isNull(v0_2)) {
                    v38 = v1_5.getString(v0_2);
                } else {
                    v38 = 0;
                }
                int v22_5 = v0_2;
                int v0_3 = v46_1;
                String v39;
                if (!v1_5.isNull(v0_3)) {
                    v39 = v1_5.getString(v0_3);
                } else {
                    v39 = 0;
                }
                v46_1 = v0_3;
                int v0_4 = v47_1;
                String v40;
                if (!v1_5.isNull(v0_4)) {
                    v40 = v1_5.getString(v0_4);
                } else {
                    v40 = 0;
                }
                v47_1 = v0_4;
                int v0_6 = v17_2;
                String v41;
                if (!v1_5.isNull(v0_6)) {
                    v41 = v1_5.getString(v0_6);
                } else {
                    v41 = 0;
                }
                v17_2 = v0_6;
                int v0_7 = v18_2;
                String v42;
                if (!v1_5.isNull(v0_7)) {
                    v42 = v1_5.getString(v0_7);
                } else {
                    v42 = 0;
                }
                v18_2 = v0_7;
                int v0_9 = v19_2;
                String v43;
                if (!v1_5.isNull(v0_9)) {
                    v43 = v1_5.getString(v0_9);
                } else {
                    v43 = 0;
                }
                int v5_1;
                v19_2 = v0_9;
                int v0_10 = new com.yunke.module_db.bean.CustomerDbBean(v24_0, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37_1, v38, v39, v40, v41, v42, v43);
                int v23_6 = v3_28;
                int v24_1 = v5_2;
                int v3_30 = v20_1;
                int v20_0 = v4_6;
                v0_10.setDbID(v1_5.getLong(v3_30));
                int v4_5 = v21;
                if (!v1_5.isNull(v4_5)) {
                    v5_1 = v1_5.getString(v4_5);
                } else {
                    v5_1 = 0;
                }
                v0_10.setRemark(v5_1);
                v2_1.add(v0_10);
                v0_8 = v45_1;
                v21 = v4_5;
                v4_6 = v20_0;
                v45_2 = v22_5;
                v22_0 = v23_6;
                v5_2 = v24_1;
                v20_1 = v3_30;
            }
            v1_5.close();
            v16.release();
            return v2_1;
        } catch (int v0_11) {
            v16 = v2_3;
        }
    }

    public java.util.List queryFormEditorID(String p44, int p45, int p46, String p47)
    {
        java.util.ArrayList v3_10 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM customer where editor_id  LIKE \'%\' || ? || \'%\' AND (cell_phone LIKE \'%\' || ? || \'%\' or customer_name LIKE \'%\' || ? || \'%\' or company LIKE \'%\' || ? || \'%\')   ORDER BY first_char ASC LIMIT ? , ?", 6);
        if (p44 != null) {
            v3_10.bindString(1, p44);
        } else {
            v3_10.bindNull(1);
        }
        if (p47 != 0) {
            v3_10.bindString(2, p47);
        } else {
            v3_10.bindNull(2);
        }
        if (p47 != 0) {
            v3_10.bindString(3, p47);
        } else {
            v3_10.bindNull(3);
        }
        if (p47 != 0) {
            v3_10.bindString(4, p47);
        } else {
            v3_10.bindNull(4);
        }
        v3_10.bindLong(5, ((long) p45));
        v3_10.bindLong(6, ((long) p46));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_9 = androidx.room.util.DBUtil.query(this.__db, v3_10, 0, 0);
        try {
            int v0_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "customer_id");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "customer_name");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "group_id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "group_name");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "user_id");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "editor_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "create_time");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "update_time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "follow_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "last_action_time");
            androidx.room.RoomSQLiteQuery v16 = v3_10;
            try {
                Throwable v44_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "last_connect_time");
                int v45_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "version_time");
                int v46_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "first_char");
                int v47_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "wechat_id");
                int v17_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "task_id");
                int v18_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "plan_id");
                int v19_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "_id");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "remark");
                int v21_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "last_to_sea_time");
                java.util.ArrayList v3_8 = new java.util.ArrayList(v1_9.getCount());
            } catch (int v0_8) {
                v1_9.close();
                v16.release();
                throw v0_8;
            }
            while (v1_9.moveToNext()) {
                int v23_0;
                if (!v1_9.isNull(v0_9)) {
                    v23_0 = v1_9.getString(v0_9);
                } else {
                    v23_0 = 0;
                }
                String v24;
                if (!v1_9.isNull(v4_2)) {
                    v24 = v1_9.getString(v4_2);
                } else {
                    v24 = 0;
                }
                String v25;
                if (!v1_9.isNull(v5_3)) {
                    v25 = v1_9.getString(v5_3);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v1_9.isNull(v6_1)) {
                    v26 = v1_9.getString(v6_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v1_9.isNull(v7_1)) {
                    v27 = v1_9.getString(v7_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v1_9.isNull(v8_1)) {
                    v28 = v1_9.getString(v8_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v1_9.isNull(v9_1)) {
                    v29 = v1_9.getString(v9_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v1_9.isNull(v10_1)) {
                    v30 = v1_9.getString(v10_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v1_9.isNull(v11_1)) {
                    v31 = v1_9.getString(v11_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v1_9.isNull(v12_1)) {
                    v32 = v1_9.getString(v12_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v1_9.isNull(v13_1)) {
                    v33 = v1_9.getString(v13_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v1_9.isNull(v14_1)) {
                    v34 = v1_9.getString(v14_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v1_9.isNull(v15_1)) {
                    v35 = v1_9.getString(v15_1);
                } else {
                    v35 = 0;
                }
                int v2_29 = v21_0;
                Throwable v44_1;
                String v36_1;
                int v0_1;
                if (!v1_9.isNull(v2_29)) {
                    v0_1 = v44_2;
                    v44_1 = v0_9;
                    v36_1 = v1_9.getString(v2_29);
                } else {
                    v0_1 = v44_2;
                    v44_1 = v0_9;
                    v36_1 = 0;
                }
                String v37;
                if (!v1_9.isNull(v0_1)) {
                    v37 = v1_9.getString(v0_1);
                } else {
                    v37 = 0;
                }
                int v21_5 = v0_1;
                int v0_2 = v45_1;
                String v38;
                if (!v1_9.isNull(v0_2)) {
                    v38 = v1_9.getString(v0_2);
                } else {
                    v38 = 0;
                }
                v45_1 = v0_2;
                int v0_3 = v46_1;
                String v39;
                if (!v1_9.isNull(v0_3)) {
                    v39 = v1_9.getString(v0_3);
                } else {
                    v39 = 0;
                }
                v46_1 = v0_3;
                int v0_4 = v47_1;
                String v40;
                if (!v1_9.isNull(v0_4)) {
                    v40 = v1_9.getString(v0_4);
                } else {
                    v40 = 0;
                }
                v47_1 = v0_4;
                int v0_5 = v17_0;
                String v41;
                if (!v1_9.isNull(v0_5)) {
                    v41 = v1_9.getString(v0_5);
                } else {
                    v41 = 0;
                }
                v17_0 = v0_5;
                int v0_6 = v18_0;
                String v42;
                if (!v1_9.isNull(v0_6)) {
                    v42 = v1_9.getString(v0_6);
                } else {
                    v42 = 0;
                }
                int v5_2;
                v18_0 = v0_6;
                int v0_7 = new com.yunke.module_db.bean.CustomerDbBean(v23_0, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36_1, v37, v38, v39, v40, v41, v42);
                int v22_8 = v2_29;
                int v23_1 = v5_3;
                int v2_31 = v19_0;
                int v19_1 = v4_2;
                v0_7.setDbID(v1_9.getLong(v2_31));
                int v4_1 = v20;
                if (!v1_9.isNull(v4_1)) {
                    v5_2 = v1_9.getString(v4_1);
                } else {
                    v5_2 = 0;
                }
                v0_7.setRemark(v5_2);
                v3_8.add(v0_7);
                v0_9 = v44_1;
                v20 = v4_1;
                v4_2 = v19_1;
                v44_2 = v21_5;
                v21_0 = v22_8;
                v5_3 = v23_1;
                v19_0 = v2_31;
            }
            v1_9.close();
            v16.release();
            return v3_8;
        } catch (int v0_8) {
            v16 = v3_10;
        }
    }

    public java.util.List queryFormUserId(String p45, int p46, int p47)
    {
        java.util.ArrayList v2_3 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM customer where user_id = ? ORDER BY first_char ASC LIMIT ? , ?", 3);
        if (p45 != null) {
            v2_3.bindString(1, p45);
        } else {
            v2_3.bindNull(1);
        }
        v2_3.bindLong(2, ((long) p46));
        v2_3.bindLong(3, ((long) p47));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_5 = androidx.room.util.DBUtil.query(this.__db, v2_3, 0, 0);
        try {
            int v0_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "customer_id");
            int v4_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "customer_name");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "group_id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "group_name");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "user_id");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "editor_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "create_time");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "update_time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "follow_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "last_action_time");
            androidx.room.RoomSQLiteQuery v16 = v2_3;
            try {
                Throwable v45_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "last_connect_time");
                int v46_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "version_time");
                int v47_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "first_char");
                int v17_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "wechat_id");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "task_id");
                int v19_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "plan_id");
                int v20_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "_id");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "remark");
                int v22_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_5, "last_to_sea_time");
                java.util.ArrayList v2_1 = new java.util.ArrayList(v1_5.getCount());
            } catch (int v0_11) {
                v1_5.close();
                v16.release();
                throw v0_11;
            }
            while (v1_5.moveToNext()) {
                int v24_0;
                if (!v1_5.isNull(v0_8)) {
                    v24_0 = v1_5.getString(v0_8);
                } else {
                    v24_0 = 0;
                }
                String v25;
                if (!v1_5.isNull(v4_6)) {
                    v25 = v1_5.getString(v4_6);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v1_5.isNull(v5_2)) {
                    v26 = v1_5.getString(v5_2);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v1_5.isNull(v6_1)) {
                    v27 = v1_5.getString(v6_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v1_5.isNull(v7_1)) {
                    v28 = v1_5.getString(v7_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v1_5.isNull(v8_1)) {
                    v29 = v1_5.getString(v8_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v1_5.isNull(v9_1)) {
                    v30 = v1_5.getString(v9_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v1_5.isNull(v10_1)) {
                    v31 = v1_5.getString(v10_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v1_5.isNull(v11_1)) {
                    v32 = v1_5.getString(v11_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v1_5.isNull(v12_1)) {
                    v33 = v1_5.getString(v12_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v1_5.isNull(v13_1)) {
                    v34 = v1_5.getString(v13_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v1_5.isNull(v14_1)) {
                    v35 = v1_5.getString(v14_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v1_5.isNull(v15_1)) {
                    v36 = v1_5.getString(v15_1);
                } else {
                    v36 = 0;
                }
                int v3_28 = v22_0;
                Throwable v45_1;
                int v0_2;
                String v37_1;
                if (!v1_5.isNull(v3_28)) {
                    v0_2 = v45_2;
                    v45_1 = v0_8;
                    v37_1 = v1_5.getString(v3_28);
                } else {
                    v0_2 = v45_2;
                    v45_1 = v0_8;
                    v37_1 = 0;
                }
                String v38;
                if (!v1_5.isNull(v0_2)) {
                    v38 = v1_5.getString(v0_2);
                } else {
                    v38 = 0;
                }
                int v22_5 = v0_2;
                int v0_3 = v46_1;
                String v39;
                if (!v1_5.isNull(v0_3)) {
                    v39 = v1_5.getString(v0_3);
                } else {
                    v39 = 0;
                }
                v46_1 = v0_3;
                int v0_4 = v47_1;
                String v40;
                if (!v1_5.isNull(v0_4)) {
                    v40 = v1_5.getString(v0_4);
                } else {
                    v40 = 0;
                }
                v47_1 = v0_4;
                int v0_6 = v17_2;
                String v41;
                if (!v1_5.isNull(v0_6)) {
                    v41 = v1_5.getString(v0_6);
                } else {
                    v41 = 0;
                }
                v17_2 = v0_6;
                int v0_7 = v18_2;
                String v42;
                if (!v1_5.isNull(v0_7)) {
                    v42 = v1_5.getString(v0_7);
                } else {
                    v42 = 0;
                }
                v18_2 = v0_7;
                int v0_9 = v19_2;
                String v43;
                if (!v1_5.isNull(v0_9)) {
                    v43 = v1_5.getString(v0_9);
                } else {
                    v43 = 0;
                }
                int v5_1;
                v19_2 = v0_9;
                int v0_10 = new com.yunke.module_db.bean.CustomerDbBean(v24_0, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37_1, v38, v39, v40, v41, v42, v43);
                int v23_6 = v3_28;
                int v24_1 = v5_2;
                int v3_30 = v20_1;
                int v20_0 = v4_6;
                v0_10.setDbID(v1_5.getLong(v3_30));
                int v4_5 = v21;
                if (!v1_5.isNull(v4_5)) {
                    v5_1 = v1_5.getString(v4_5);
                } else {
                    v5_1 = 0;
                }
                v0_10.setRemark(v5_1);
                v2_1.add(v0_10);
                v0_8 = v45_1;
                v21 = v4_5;
                v4_6 = v20_0;
                v45_2 = v22_5;
                v22_0 = v23_6;
                v5_2 = v24_1;
                v20_1 = v3_30;
            }
            v1_5.close();
            v16.release();
            return v2_1;
        } catch (int v0_11) {
            v16 = v2_3;
        }
    }

    public java.util.List queryFormUserId(String p44, int p45, int p46, String p47)
    {
        java.util.ArrayList v3_10 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM customer where user_id = ? AND (cell_phone LIKE \'%\' || ? || \'%\' or customer_name LIKE \'%\' || ? || \'%\' or company LIKE \'%\' || ? || \'%\')   ORDER BY first_char ASC LIMIT ? , ?", 6);
        if (p44 != null) {
            v3_10.bindString(1, p44);
        } else {
            v3_10.bindNull(1);
        }
        if (p47 != 0) {
            v3_10.bindString(2, p47);
        } else {
            v3_10.bindNull(2);
        }
        if (p47 != 0) {
            v3_10.bindString(3, p47);
        } else {
            v3_10.bindNull(3);
        }
        if (p47 != 0) {
            v3_10.bindString(4, p47);
        } else {
            v3_10.bindNull(4);
        }
        v3_10.bindLong(5, ((long) p45));
        v3_10.bindLong(6, ((long) p46));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_9 = androidx.room.util.DBUtil.query(this.__db, v3_10, 0, 0);
        try {
            int v0_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "customer_id");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "customer_name");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "group_id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "group_name");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "user_id");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "editor_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "create_time");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "update_time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "follow_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "last_action_time");
            androidx.room.RoomSQLiteQuery v16 = v3_10;
            try {
                Throwable v44_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "last_connect_time");
                int v45_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "version_time");
                int v46_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "first_char");
                int v47_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "wechat_id");
                int v17_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "task_id");
                int v18_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "plan_id");
                int v19_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "_id");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "remark");
                int v21_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_9, "last_to_sea_time");
                java.util.ArrayList v3_8 = new java.util.ArrayList(v1_9.getCount());
            } catch (int v0_8) {
                v1_9.close();
                v16.release();
                throw v0_8;
            }
            while (v1_9.moveToNext()) {
                int v23_0;
                if (!v1_9.isNull(v0_9)) {
                    v23_0 = v1_9.getString(v0_9);
                } else {
                    v23_0 = 0;
                }
                String v24;
                if (!v1_9.isNull(v4_2)) {
                    v24 = v1_9.getString(v4_2);
                } else {
                    v24 = 0;
                }
                String v25;
                if (!v1_9.isNull(v5_3)) {
                    v25 = v1_9.getString(v5_3);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v1_9.isNull(v6_1)) {
                    v26 = v1_9.getString(v6_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v1_9.isNull(v7_1)) {
                    v27 = v1_9.getString(v7_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v1_9.isNull(v8_1)) {
                    v28 = v1_9.getString(v8_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v1_9.isNull(v9_1)) {
                    v29 = v1_9.getString(v9_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v1_9.isNull(v10_1)) {
                    v30 = v1_9.getString(v10_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v1_9.isNull(v11_1)) {
                    v31 = v1_9.getString(v11_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v1_9.isNull(v12_1)) {
                    v32 = v1_9.getString(v12_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v1_9.isNull(v13_1)) {
                    v33 = v1_9.getString(v13_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v1_9.isNull(v14_1)) {
                    v34 = v1_9.getString(v14_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v1_9.isNull(v15_1)) {
                    v35 = v1_9.getString(v15_1);
                } else {
                    v35 = 0;
                }
                int v2_29 = v21_0;
                Throwable v44_1;
                int v0_1;
                String v36_1;
                if (!v1_9.isNull(v2_29)) {
                    v0_1 = v44_2;
                    v44_1 = v0_9;
                    v36_1 = v1_9.getString(v2_29);
                } else {
                    v0_1 = v44_2;
                    v44_1 = v0_9;
                    v36_1 = 0;
                }
                String v37;
                if (!v1_9.isNull(v0_1)) {
                    v37 = v1_9.getString(v0_1);
                } else {
                    v37 = 0;
                }
                int v21_5 = v0_1;
                int v0_2 = v45_1;
                String v38;
                if (!v1_9.isNull(v0_2)) {
                    v38 = v1_9.getString(v0_2);
                } else {
                    v38 = 0;
                }
                v45_1 = v0_2;
                int v0_3 = v46_1;
                String v39;
                if (!v1_9.isNull(v0_3)) {
                    v39 = v1_9.getString(v0_3);
                } else {
                    v39 = 0;
                }
                v46_1 = v0_3;
                int v0_4 = v47_1;
                String v40;
                if (!v1_9.isNull(v0_4)) {
                    v40 = v1_9.getString(v0_4);
                } else {
                    v40 = 0;
                }
                v47_1 = v0_4;
                int v0_5 = v17_0;
                String v41;
                if (!v1_9.isNull(v0_5)) {
                    v41 = v1_9.getString(v0_5);
                } else {
                    v41 = 0;
                }
                v17_0 = v0_5;
                int v0_6 = v18_0;
                String v42;
                if (!v1_9.isNull(v0_6)) {
                    v42 = v1_9.getString(v0_6);
                } else {
                    v42 = 0;
                }
                int v5_2;
                v18_0 = v0_6;
                int v0_7 = new com.yunke.module_db.bean.CustomerDbBean(v23_0, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36_1, v37, v38, v39, v40, v41, v42);
                int v22_8 = v2_29;
                int v23_1 = v5_3;
                int v2_31 = v19_0;
                int v19_1 = v4_2;
                v0_7.setDbID(v1_9.getLong(v2_31));
                int v4_1 = v20;
                if (!v1_9.isNull(v4_1)) {
                    v5_2 = v1_9.getString(v4_1);
                } else {
                    v5_2 = 0;
                }
                v0_7.setRemark(v5_2);
                v3_8.add(v0_7);
                v0_9 = v44_1;
                v20 = v4_1;
                v4_2 = v19_1;
                v44_2 = v21_5;
                v21_0 = v22_8;
                v5_3 = v23_1;
                v19_0 = v2_31;
            }
            v1_9.close();
            v16.release();
            return v3_8;
        } catch (int v0_8) {
            v16 = v3_10;
        }
    }

    public java.util.List queryTimeDesc(int p46, int p47)
    {
        java.util.ArrayList v1_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM customer  ORDER BY create_time  desc LIMIT ? , ?", 2);
        v1_2.bindLong(1, ((long) p46));
        v1_2.bindLong(2, ((long) p47));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_2, 0, 0);
        try {
            int v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "customer_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "customer_name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "company");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "position");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "cell_phone");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "group_id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "group_name");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "user_id");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "editor_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "create_time");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "update_time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "follow_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "last_action_time");
            androidx.room.RoomSQLiteQuery v16 = v1_2;
            try {
                Throwable v46_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "last_connect_time");
                int v47_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "version_time");
                int v17_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "first_char");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "wechat_id");
                int v19_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "task_id");
                int v20_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "plan_id");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "_id");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "remark");
                int v23_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "last_to_sea_time");
                java.util.ArrayList v1_1 = new java.util.ArrayList(v2_2.getCount());
            } catch (int v0_11) {
                v2_2.close();
                v16.release();
                throw v0_11;
            }
            while (v2_2.moveToNext()) {
                int v25_0;
                if (!v2_2.isNull(v0_4)) {
                    v25_0 = v2_2.getString(v0_4);
                } else {
                    v25_0 = 0;
                }
                String v26;
                if (!v2_2.isNull(v4_1)) {
                    v26 = v2_2.getString(v4_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v2_2.isNull(v5_1)) {
                    v27 = v2_2.getString(v5_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v2_2.isNull(v6_1)) {
                    v28 = v2_2.getString(v6_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v2_2.isNull(v7_1)) {
                    v29 = v2_2.getString(v7_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v2_2.isNull(v8_1)) {
                    v30 = v2_2.getString(v8_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v2_2.isNull(v9_1)) {
                    v31 = v2_2.getString(v9_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v2_2.isNull(v10_1)) {
                    v32 = v2_2.getString(v10_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v2_2.isNull(v11_1)) {
                    v33 = v2_2.getString(v11_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v2_2.isNull(v12_1)) {
                    v34 = v2_2.getString(v12_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v2_2.isNull(v13_1)) {
                    v35 = v2_2.getString(v13_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v2_2.isNull(v14_1)) {
                    v36 = v2_2.getString(v14_1);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v2_2.isNull(v15_1)) {
                    v37 = v2_2.getString(v15_1);
                } else {
                    v37 = 0;
                }
                int v3_29 = v23_5;
                Throwable v46_1;
                String v38_1;
                int v0_3;
                if (!v2_2.isNull(v3_29)) {
                    v0_3 = v46_2;
                    v46_1 = v0_4;
                    v38_1 = v2_2.getString(v3_29);
                } else {
                    v0_3 = v46_2;
                    v46_1 = v0_4;
                    v38_1 = 0;
                }
                String v39;
                if (!v2_2.isNull(v0_3)) {
                    v39 = v2_2.getString(v0_3);
                } else {
                    v39 = 0;
                }
                int v23_4 = v0_3;
                int v0_5 = v47_1;
                String v40;
                if (!v2_2.isNull(v0_5)) {
                    v40 = v2_2.getString(v0_5);
                } else {
                    v40 = 0;
                }
                v47_1 = v0_5;
                int v0_6 = v17_2;
                String v41;
                if (!v2_2.isNull(v0_6)) {
                    v41 = v2_2.getString(v0_6);
                } else {
                    v41 = 0;
                }
                v17_2 = v0_6;
                int v0_7 = v18_2;
                String v42;
                if (!v2_2.isNull(v0_7)) {
                    v42 = v2_2.getString(v0_7);
                } else {
                    v42 = 0;
                }
                v18_2 = v0_7;
                int v0_8 = v19_2;
                String v43;
                if (!v2_2.isNull(v0_8)) {
                    v43 = v2_2.getString(v0_8);
                } else {
                    v43 = 0;
                }
                v19_2 = v0_8;
                int v0_9 = v20_2;
                String v44;
                if (!v2_2.isNull(v0_9)) {
                    v44 = v2_2.getString(v0_9);
                } else {
                    v44 = 0;
                }
                int v5_3;
                v20_2 = v0_9;
                int v0_10 = new com.yunke.module_db.bean.CustomerDbBean(v25_0, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38_1, v39, v40, v41, v42, v43, v44);
                int v24_4 = v3_29;
                int v25_1 = v5_1;
                int v3_30 = v21_1;
                int v21_0 = v4_1;
                v0_10.setDbID(v2_2.getLong(v3_30));
                int v4_3 = v22;
                if (!v2_2.isNull(v4_3)) {
                    v5_3 = v2_2.getString(v4_3);
                } else {
                    v5_3 = 0;
                }
                v0_10.setRemark(v5_3);
                v1_1.add(v0_10);
                v0_4 = v46_1;
                v22 = v4_3;
                v4_1 = v21_0;
                v46_2 = v23_4;
                v23_5 = v24_4;
                v5_1 = v25_1;
                v21_1 = v3_30;
            }
            v2_2.close();
            v16.release();
            return v1_1;
        } catch (int v0_11) {
            v16 = v1_2;
        }
    }
}
