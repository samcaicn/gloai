package com.yunke.module_db.dao;
public final class CallConfigDao_Impl implements com.yunke.module_db.dao.CallConfigDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfCallConfigDbBean;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateEndTime;

    public CallConfigDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfCallConfigDbBean = new com.yunke.module_db.dao.CallConfigDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdateEndTime = new com.yunke.module_db.dao.CallConfigDao_Impl$2(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long insert(com.yunke.module_db.bean.CallConfigDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfCallConfigDbBean.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public com.yunke.module_db.bean.CallConfigDbBean query(long p14)
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_config where _id = ? ", 1);
        v2.bindLong(1, p14);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.module_db.bean.CallConfigDbBean v15 = 0;
        android.database.Cursor v13_1 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            long v14_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "setting_config");
            long v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "call_type");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "setting_config_new");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "create_time");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "_id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "remark");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "end_time");
        } catch (long v0_4) {
            long v14_8 = v0_4;
            v13_1.close();
            v2.release();
            throw v14_8;
        }
        if (v13_1.moveToFirst()) {
            String v8;
            if (!v13_1.isNull(v14_2)) {
                v8 = v13_1.getString(v14_2);
            } else {
                v8 = 0;
            }
            String v10;
            int v9 = v13_1.getInt(v0_2);
            if (!v13_1.isNull(v1_2)) {
                v10 = v13_1.getString(v1_2);
            } else {
                v10 = 0;
            }
            com.yunke.module_db.bean.CallConfigDbBean v7_3 = new com.yunke.module_db.bean.CallConfigDbBean(v8, v9, v10, v13_1.getLong(v3_1));
            v7_3.setId(v13_1.getLong(v4_1));
            if (!v13_1.isNull(v5_1)) {
                v15 = v13_1.getString(v5_1);
            } else {
            }
            v7_3.setRemark(v15);
            v7_3.setEndTime(v13_1.getLong(v6_1));
            v15 = v7_3;
        }
        v13_1.close();
        v2.release();
        return v15;
    }

    public java.util.List query()
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_config order by create_time desc   LIMIT 20", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "setting_config");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "call_type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "setting_config_new");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "create_time");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "_id");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "remark");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "end_time");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_0.getCount());
        } catch (Throwable v0_4) {
            v2_0.close();
            v1_1.release();
            throw v0_4;
        }
        while (v2_0.moveToNext()) {
            long v13_0;
            if (!v2_0.isNull(v0_2)) {
                v13_0 = v2_0.getString(v0_2);
            } else {
                v13_0 = 0;
            }
            String v15;
            int v14 = v2_0.getInt(v4_1);
            if (!v2_0.isNull(v5_1)) {
                v15 = v2_0.getString(v5_1);
            } else {
                v15 = 0;
            }
            String v11_7;
            com.yunke.module_db.bean.CallConfigDbBean v12_1 = new com.yunke.module_db.bean.CallConfigDbBean(v13_0, v14, v15, v2_0.getLong(v6_1));
            v12_1.setId(v2_0.getLong(v7_1));
            if (!v2_0.isNull(v8_1)) {
                v11_7 = v2_0.getString(v8_1);
            } else {
                v11_7 = 0;
            }
            v12_1.setRemark(v11_7);
            v12_1.setEndTime(v2_0.getLong(v9_1));
            v10_1.add(v12_1);
        }
        v2_0.close();
        v1_1.release();
        return v10_1;
    }

    public com.yunke.module_db.bean.CallConfigDbBean queryByTime(long p14)
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_config WHERE create_time <= ? AND (end_time >= ? OR end_time = 0) order by create_time desc LIMIT 1", 2);
        v2.bindLong(1, p14);
        v2.bindLong(2, p14);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.module_db.bean.CallConfigDbBean v15 = 0;
        android.database.Cursor v13_1 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            long v14_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "setting_config");
            long v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "call_type");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "setting_config_new");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "create_time");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "_id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "remark");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "end_time");
        } catch (long v0_5) {
            long v14_8 = v0_5;
            v13_1.close();
            v2.release();
            throw v14_8;
        }
        if (v13_1.moveToFirst()) {
            String v8;
            if (!v13_1.isNull(v14_3)) {
                v8 = v13_1.getString(v14_3);
            } else {
                v8 = 0;
            }
            String v10;
            int v9 = v13_1.getInt(v0_2);
            if (!v13_1.isNull(v1_2)) {
                v10 = v13_1.getString(v1_2);
            } else {
                v10 = 0;
            }
            com.yunke.module_db.bean.CallConfigDbBean v7_3 = new com.yunke.module_db.bean.CallConfigDbBean(v8, v9, v10, v13_1.getLong(v3_1));
            v7_3.setId(v13_1.getLong(v4_1));
            if (!v13_1.isNull(v5_1)) {
                v15 = v13_1.getString(v5_1);
            } else {
            }
            v7_3.setRemark(v15);
            v7_3.setEndTime(v13_1.getLong(v6_1));
            v15 = v7_3;
        }
        v13_1.close();
        v2.release();
        return v15;
    }

    public com.yunke.module_db.bean.CallConfigDbBean queryByTime(long p13, int p15)
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_config WHERE call_type == ? AND create_time <= ? AND (end_time >= ? OR end_time = 0) order by create_time desc LIMIT 1", 3);
        v2.bindLong(1, ((long) p15));
        v2.bindLong(2, p13);
        v2.bindLong(3, p13);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.module_db.bean.CallConfigDbBean v14 = 0;
        android.database.Cursor v12_2 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            long v13_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v12_2, "setting_config");
            int v15_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v12_2, "call_type");
            long v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v12_2, "setting_config_new");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v12_2, "create_time");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v12_2, "_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v12_2, "remark");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v12_2, "end_time");
        } catch (long v0_5) {
            long v13_9 = v0_5;
            v12_2.close();
            v2.release();
            throw v13_9;
        }
        if (v12_2.moveToFirst()) {
            String v7;
            if (!v12_2.isNull(v13_4)) {
                v7 = v12_2.getString(v13_4);
            } else {
                v7 = 0;
            }
            String v9;
            int v8 = v12_2.getInt(v15_2);
            if (!v12_2.isNull(v0_2)) {
                v9 = v12_2.getString(v0_2);
            } else {
                v9 = 0;
            }
            com.yunke.module_db.bean.CallConfigDbBean v6_3 = new com.yunke.module_db.bean.CallConfigDbBean(v7, v8, v9, v12_2.getLong(v1_2));
            v6_3.setId(v12_2.getLong(v3_1));
            if (!v12_2.isNull(v4_1)) {
                v14 = v12_2.getString(v4_1);
            } else {
            }
            v6_3.setRemark(v14);
            v6_3.setEndTime(v12_2.getLong(v5_1));
            v14 = v6_3;
        }
        v12_2.close();
        v2.release();
        return v14;
    }

    public com.yunke.module_db.bean.CallConfigDbBean queryLatest()
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_config order by create_time desc LIMIT 1", 0);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.module_db.bean.CallConfigDbBean v0_2 = 0;
        android.database.Cursor v15_2 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            boolean v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v15_2, "setting_config");
            long v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v15_2, "call_type");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v15_2, "setting_config_new");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v15_2, "create_time");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v15_2, "_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v15_2, "remark");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v15_2, "end_time");
        } catch (com.yunke.module_db.bean.CallConfigDbBean v0_3) {
            v15_2.close();
            v2.release();
            throw v0_3;
        }
        if (v15_2.moveToFirst()) {
            String v10;
            if (!v15_2.isNull(v1_2)) {
                v10 = v15_2.getString(v1_2);
            } else {
                v10 = 0;
            }
            String v12;
            int v11 = v15_2.getInt(v3_1);
            if (!v15_2.isNull(v4_1)) {
                v12 = v15_2.getString(v4_1);
            } else {
                v12 = 0;
            }
            com.yunke.module_db.bean.CallConfigDbBean v9_3 = new com.yunke.module_db.bean.CallConfigDbBean(v10, v11, v12, v15_2.getLong(v5_1));
            v9_3.setId(v15_2.getLong(v6_1));
            if (!v15_2.isNull(v7_1)) {
                v0_2 = v15_2.getString(v7_1);
            } else {
            }
            v9_3.setRemark(v0_2);
            v9_3.setEndTime(v15_2.getLong(v8_1));
            v0_2 = v9_3;
        }
        v15_2.close();
        v2.release();
        return v0_2;
    }

    public void updateEndTime(long p3, long p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateEndTime.acquire();
        v0_2.bindLong(1, p5);
        v0_2.bindLong(2, p3);
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdateEndTime;
            v2_1.release(v0_2);
            return;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdateEndTime.release(v0_2);
            throw v3_3;
        }
    }
}
