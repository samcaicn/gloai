package com.yunke.module_db.dao;
public final class ScriptGroupDao_Impl implements com.yunke.module_db.dao.ScriptGroupDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfScriptGroupDbBean;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateName;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateServiceId;

    public ScriptGroupDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfScriptGroupDbBean = new com.yunke.module_db.dao.ScriptGroupDao_Impl$1(this, p2);
        this.__preparedStmtOfDelete = new com.yunke.module_db.dao.ScriptGroupDao_Impl$2(this, p2);
        this.__preparedStmtOfDelete_1 = new com.yunke.module_db.dao.ScriptGroupDao_Impl$3(this, p2);
        this.__preparedStmtOfUpdateName = new com.yunke.module_db.dao.ScriptGroupDao_Impl$4(this, p2);
        this.__preparedStmtOfUpdateServiceId = new com.yunke.module_db.dao.ScriptGroupDao_Impl$5(this, p2);
        this.__preparedStmtOfDeleteAll = new com.yunke.module_db.dao.ScriptGroupDao_Impl$6(this, p2);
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

    public long insert(com.yunke.module_db.bean.ScriptGroupDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfScriptGroupDbBean.insertAndReturnId(p3);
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
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_group  order by position,create_time desc", 0);
        this.__db.assertNotSuspendingTransaction();
        int v3_3 = 0;
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "name");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "create_time");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "_id");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "call_type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "server_id");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "data_source");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "status");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "remark");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "position");
            java.util.ArrayList v12_1 = new java.util.ArrayList(v2_0.getCount());
        } catch (Throwable v0_4) {
            v2_0.close();
            v1_1.release();
            throw v0_4;
        }
        while (v2_0.moveToNext()) {
            int v13_3;
            if (!v2_0.isNull(v0_2)) {
                v13_3 = v2_0.getString(v0_2);
            } else {
                v13_3 = v3_3;
            }
            int v13_10;
            int v3_2 = new com.yunke.module_db.bean.ScriptGroupDbBean(v13_3, v2_0.getLong(v4_1));
            v3_2.setId(v2_0.getLong(v5_1));
            v3_2.setCallType(v2_0.getInt(v6_1));
            v3_2.setServerId(v2_0.getLong(v7_1));
            v3_2.setDataSource(v2_0.getInt(v8_1));
            v3_2.setStatus(v2_0.getInt(v9_1));
            if (!v2_0.isNull(v10_1)) {
                v13_10 = v2_0.getString(v10_1);
            } else {
                v13_10 = 0;
            }
            v3_2.setRemark(v13_10);
            v3_2.setPosition(v2_0.getInt(v11_1));
            v12_1.add(v3_2);
            v3_3 = 0;
        }
        v2_0.close();
        v1_1.release();
        return v12_1;
    }

    public java.util.List query(String p17)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_group  where name = ?", 1);
        if (p17 != null) {
            v2_1.bindString(1, p17);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        int v3_0 = 0;
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "name");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "server_id");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "data_source");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "status");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "position");
            java.util.ArrayList v12_1 = new java.util.ArrayList(v1_2.getCount());
        } catch (Throwable v0_4) {
            v1_2.close();
            v2_1.release();
            throw v0_4;
        }
        while (v1_2.moveToNext()) {
            int v13_3;
            if (!v1_2.isNull(v0_3)) {
                v13_3 = v1_2.getString(v0_3);
            } else {
                v13_3 = v3_0;
            }
            int v13_10;
            int v3_3 = new com.yunke.module_db.bean.ScriptGroupDbBean(v13_3, v1_2.getLong(v4_1));
            v3_3.setId(v1_2.getLong(v5_1));
            v3_3.setCallType(v1_2.getInt(v6_1));
            v3_3.setServerId(v1_2.getLong(v7_1));
            v3_3.setDataSource(v1_2.getInt(v8_1));
            v3_3.setStatus(v1_2.getInt(v9_1));
            if (!v1_2.isNull(v10_1)) {
                v13_10 = v1_2.getString(v10_1);
            } else {
                v13_10 = 0;
            }
            v3_3.setRemark(v13_10);
            v3_3.setPosition(v1_2.getInt(v11_1));
            v12_1.add(v3_3);
            v3_0 = 0;
        }
        v1_2.close();
        v2_1.release();
        return v12_1;
    }

    public int updateName(long p3, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateName.acquire();
        if (p5 != 0) {
            v0_2.bindString(1, p5);
        } else {
            v0_2.bindNull(1);
        }
        v0_2.bindLong(2, p3);
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdateName;
            v2_1.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdateName.release(v0_2);
            throw v3_3;
        }
    }

    public int updateServiceId(long p3, long p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateServiceId.acquire();
        v0_2.bindLong(1, p5);
        v0_2.bindLong(2, p3);
        this.__db.beginTransaction();
        try {
            Throwable v3_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdateServiceId;
            v2_1.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdateServiceId.release(v0_2);
            throw v3_2;
        }
    }
}
