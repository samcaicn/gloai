package com.yunke.module_db.dao;
public final class PromptDao_Impl implements com.yunke.module_db.dao.PromptDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfPromptDbBean;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdate;

    public PromptDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfPromptDbBean = new com.yunke.module_db.dao.PromptDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdate = new com.yunke.module_db.dao.PromptDao_Impl$2(this, p2);
        this.__preparedStmtOfDelete = new com.yunke.module_db.dao.PromptDao_Impl$3(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void delete(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelete.acquire();
        v0_2.bindLong(1, p3);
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

    public long insert(com.yunke.module_db.bean.PromptDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfPromptDbBean.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public com.yunke.module_db.bean.PromptDbBean query(long p9)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM prompt where _id = ? ", 1);
        v0_1.bindLong(1, p9);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.module_db.bean.PromptDbBean v10 = 0;
        android.database.Cursor v8_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            int v9_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_1, "name");
            String v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_1, "content");
            com.yunke.module_db.bean.PromptDbBean v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_1, "create_time");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_1, "_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_1, "remark");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_1, "data_source");
        } catch (int v9_6) {
            v8_1.close();
            v0_1.release();
            throw v9_6;
        }
        if (v8_1.moveToFirst()) {
            int v9_3;
            if (!v8_1.isNull(v9_2)) {
                v9_3 = v8_1.getString(v9_2);
            } else {
                v9_3 = 0;
            }
            String v1_3;
            if (!v8_1.isNull(v1_2)) {
                v1_3 = v8_1.getString(v1_2);
            } else {
                v1_3 = 0;
            }
            com.yunke.module_db.bean.PromptDbBean v2_3 = new com.yunke.module_db.bean.PromptDbBean(v9_3, v1_3, v8_1.getLong(v2_1));
            v2_3.setId(v8_1.getLong(v3_1));
            if (!v8_1.isNull(v4_1)) {
                v10 = v8_1.getString(v4_1);
            } else {
            }
            v2_3.setRemark(v10);
            v2_3.setDataSource(v8_1.getInt(v5_1));
            v10 = v2_3;
        }
        v8_1.close();
        v0_1.release();
        return v10;
    }

    public java.util.List query()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM prompt order by create_time desc ", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v14_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            Throwable v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_2, "name");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_2, "content");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_2, "create_time");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_2, "_id");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_2, "remark");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_2, "data_source");
            java.util.ArrayList v8_1 = new java.util.ArrayList(v14_2.getCount());
        } catch (Throwable v1_3) {
            v14_2.close();
            v0_1.release();
            throw v1_3;
        }
        while (v14_2.moveToNext()) {
            int v9_3;
            if (!v14_2.isNull(v1_2)) {
                v9_3 = v14_2.getString(v1_2);
            } else {
                v9_3 = 0;
            }
            String v10_1;
            if (!v14_2.isNull(v3_1)) {
                v10_1 = v14_2.getString(v3_1);
            } else {
                v10_1 = 0;
            }
            int v9_6;
            com.yunke.module_db.bean.PromptDbBean v13_1 = new com.yunke.module_db.bean.PromptDbBean(v9_3, v10_1, v14_2.getLong(v4_1));
            v13_1.setId(v14_2.getLong(v5_1));
            if (!v14_2.isNull(v6_1)) {
                v9_6 = v14_2.getString(v6_1);
            } else {
                v9_6 = 0;
            }
            v13_1.setRemark(v9_6);
            v13_1.setDataSource(v14_2.getInt(v7_1));
            v8_1.add(v13_1);
        }
        v14_2.close();
        v0_1.release();
        return v8_1;
    }

    public java.util.List query(int p14)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM prompt where data_source = ? ", 1);
        v0_1.bindLong(1, ((long) p14));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v13_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            Throwable v14_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "name");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "content");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "create_time");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "_id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "remark");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "data_source");
            java.util.ArrayList v7_1 = new java.util.ArrayList(v13_1.getCount());
        } catch (Throwable v14_4) {
            v13_1.close();
            v0_1.release();
            throw v14_4;
        }
        while (v13_1.moveToNext()) {
            int v8_3;
            if (!v13_1.isNull(v14_2)) {
                v8_3 = v13_1.getString(v14_2);
            } else {
                v8_3 = 0;
            }
            String v9_1;
            if (!v13_1.isNull(v2_1)) {
                v9_1 = v13_1.getString(v2_1);
            } else {
                v9_1 = 0;
            }
            int v8_6;
            com.yunke.module_db.bean.PromptDbBean v12_1 = new com.yunke.module_db.bean.PromptDbBean(v8_3, v9_1, v13_1.getLong(v3_1));
            v12_1.setId(v13_1.getLong(v4_1));
            if (!v13_1.isNull(v5_1)) {
                v8_6 = v13_1.getString(v5_1);
            } else {
                v8_6 = 0;
            }
            v12_1.setRemark(v8_6);
            v12_1.setDataSource(v13_1.getInt(v6_1));
            v7_1.add(v12_1);
        }
        v13_1.close();
        v0_1.release();
        return v7_1;
    }

    public void update(long p3, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdate.acquire();
        if (p5 != 0) {
            v0_2.bindString(1, p5);
        } else {
            v0_2.bindNull(1);
        }
        v0_2.bindLong(2, p3);
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdate;
            v2_1.release(v0_2);
            return;
        } catch (Throwable v3_4) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdate.release(v0_2);
            throw v3_4;
        }
    }
}
