package com.yunke.module_db.dao;
public final class ScriptListDao_Impl implements com.yunke.module_db.dao.ScriptListDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfScriptListDbBean;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByGroup;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateServerId;

    public ScriptListDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfScriptListDbBean = new com.yunke.module_db.dao.ScriptListDao_Impl$1(this, p2);
        this.__preparedStmtOfDelete = new com.yunke.module_db.dao.ScriptListDao_Impl$2(this, p2);
        this.__preparedStmtOfDelete_1 = new com.yunke.module_db.dao.ScriptListDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteByGroup = new com.yunke.module_db.dao.ScriptListDao_Impl$4(this, p2);
        this.__preparedStmtOfUpdateServerId = new com.yunke.module_db.dao.ScriptListDao_Impl$5(this, p2);
        this.__preparedStmtOfDeleteAll = new com.yunke.module_db.dao.ScriptListDao_Impl$6(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void delete(int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelete_1.acquire();
        v0_2.bindLong(1, ((long) p5));
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v4_1 = this.__preparedStmtOfDelete_1;
            v4_1.release(v0_2);
            return;
        } catch (Throwable v5_3) {
            v4_1.__db.endTransaction();
            v4_1.__preparedStmtOfDelete_1.release(v0_2);
            throw v5_3;
        }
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

    public void deleteAll()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v3_1 = this.__preparedStmtOfDeleteAll;
            v3_1.release(v0_2);
            return;
        } catch (Throwable v1_1) {
            v3_1.__db.endTransaction();
            v3_1.__preparedStmtOfDeleteAll.release(v0_2);
            throw v1_1;
        }
    }

    public void deleteByGroup(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteByGroup.acquire();
        v0_2.bindLong(1, p3);
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfDeleteByGroup;
            v2_1.release(v0_2);
            return;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfDeleteByGroup.release(v0_2);
            throw v3_3;
        }
    }

    public long insert(com.yunke.module_db.bean.ScriptListDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfScriptListDbBean.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public java.util.List query(long p17)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_list where _id = ? order by position,create_time desc", 1);
        v1_1.bindLong(1, p17);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "group_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "create_time");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "_id");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "server_id");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "data_source");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "remark");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "position");
            java.util.ArrayList v12_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (Throwable v0_3) {
            androidx.room.RoomSQLiteQuery v15_0 = v1_1;
            v2_1.close();
            v15_0.release();
            throw v0_3;
        }
        while (v2_1.moveToNext()) {
            Throwable v16_1 = v0_2;
            v15_0 = v1_1;
            try {
                Throwable v0_11;
                int v3_3 = new com.yunke.module_db.bean.ScriptListDbBean(v2_1.getLong(v0_2), v2_1.getLong(v4_1));
                v3_3.setId(v2_1.getLong(v5_1));
                v3_3.setCallType(v2_1.getInt(v6_1));
                v3_3.setServerId(v2_1.getLong(v7_1));
                v3_3.setDataSource(v2_1.getInt(v8_1));
                v3_3.setStatus(v2_1.getInt(v9_1));
            } catch (Throwable v0_3) {
            }
            if (!v2_1.isNull(v10_1)) {
                v0_11 = v2_1.getString(v10_1);
            } else {
                v0_11 = 0;
            }
            v3_3.setRemark(v0_11);
            v3_3.setPosition(v2_1.getInt(v11_1));
            v12_1.add(v3_3);
            v0_2 = v16_1;
            v1_1 = v15_0;
        }
        androidx.room.RoomSQLiteQuery v15_1 = v1_1;
        v2_1.close();
        v15_1.release();
        return v12_1;
    }

    public java.util.List queryByGroup(long p17)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_list where group_id = ? order by position,create_time desc", 1);
        v1_1.bindLong(1, p17);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "group_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "create_time");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "_id");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "server_id");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "data_source");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "remark");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "position");
            java.util.ArrayList v12_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (Throwable v0_3) {
            androidx.room.RoomSQLiteQuery v15_0 = v1_1;
            v2_1.close();
            v15_0.release();
            throw v0_3;
        }
        while (v2_1.moveToNext()) {
            Throwable v16_1 = v0_2;
            v15_0 = v1_1;
            try {
                Throwable v0_11;
                int v3_3 = new com.yunke.module_db.bean.ScriptListDbBean(v2_1.getLong(v0_2), v2_1.getLong(v4_1));
                v3_3.setId(v2_1.getLong(v5_1));
                v3_3.setCallType(v2_1.getInt(v6_1));
                v3_3.setServerId(v2_1.getLong(v7_1));
                v3_3.setDataSource(v2_1.getInt(v8_1));
                v3_3.setStatus(v2_1.getInt(v9_1));
            } catch (Throwable v0_3) {
            }
            if (!v2_1.isNull(v10_1)) {
                v0_11 = v2_1.getString(v10_1);
            } else {
                v0_11 = 0;
            }
            v3_3.setRemark(v0_11);
            v3_3.setPosition(v2_1.getInt(v11_1));
            v12_1.add(v3_3);
            v0_2 = v16_1;
            v1_1 = v15_0;
        }
        androidx.room.RoomSQLiteQuery v15_1 = v1_1;
        v2_1.close();
        v15_1.release();
        return v12_1;
    }

    public int updateServerId(long p3, long p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateServerId.acquire();
        v0_2.bindLong(1, p5);
        v0_2.bindLong(2, p3);
        this.__db.beginTransaction();
        try {
            Throwable v3_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdateServerId;
            v2_1.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdateServerId.release(v0_2);
            throw v3_2;
        }
    }
}
