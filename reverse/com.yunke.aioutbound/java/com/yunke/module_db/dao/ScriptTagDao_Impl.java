package com.yunke.module_db.dao;
public final class ScriptTagDao_Impl implements com.yunke.module_db.dao.ScriptTagDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityDeletionOrUpdateAdapter __deletionAdapterOfScriptTagDbBean;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfScriptTagDbBean;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteScript;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateName;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateStatus;

    public ScriptTagDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfScriptTagDbBean = new com.yunke.module_db.dao.ScriptTagDao_Impl$1(this, p2);
        this.__deletionAdapterOfScriptTagDbBean = new com.yunke.module_db.dao.ScriptTagDao_Impl$2(this, p2);
        this.__preparedStmtOfDelete = new com.yunke.module_db.dao.ScriptTagDao_Impl$3(this, p2);
        this.__preparedStmtOfDelete_1 = new com.yunke.module_db.dao.ScriptTagDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteScript = new com.yunke.module_db.dao.ScriptTagDao_Impl$5(this, p2);
        this.__preparedStmtOfDeleteAll = new com.yunke.module_db.dao.ScriptTagDao_Impl$6(this, p2);
        this.__preparedStmtOfUpdateStatus = new com.yunke.module_db.dao.ScriptTagDao_Impl$7(this, p2);
        this.__preparedStmtOfUpdateName = new com.yunke.module_db.dao.ScriptTagDao_Impl$8(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void delete(int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelete.acquire();
        v0_2.bindLong(1, ((long) p5));
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v4_1 = this.__preparedStmtOfDelete;
            v4_1.release(v0_2);
            return;
        } catch (Throwable v5_3) {
            v4_1.__db.endTransaction();
            v4_1.__preparedStmtOfDelete.release(v0_2);
            throw v5_3;
        }
    }

    public void delete(com.yunke.module_db.bean.ScriptTagDbBean p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfScriptTagDbBean.handle(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }

    public void delete(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelete_1.acquire();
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
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfDelete_1;
            v2_1.release(v0_2);
            return;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfDelete_1.release(v0_2);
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

    public void deleteScript(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteScript.acquire();
        v0_2.bindLong(1, p3);
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfDeleteScript;
            v2_1.release(v0_2);
            return;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfDeleteScript.release(v0_2);
            throw v3_3;
        }
    }

    public long insert(com.yunke.module_db.bean.ScriptTagDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfScriptTagDbBean.insertAndReturnId(p3);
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
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_tag order by create_time ", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "script_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "create_time");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "call_type");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "data_source");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "status");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_0.getCount());
        } catch (Throwable v0_3) {
            v2_0.close();
            v1_1.release();
            throw v0_3;
        }
        while (v2_0.moveToNext()) {
            String v15;
            long v13_0 = v2_0.getLong(v0_2);
            if (!v2_0.isNull(v4_1)) {
                v15 = v2_0.getString(v4_1);
            } else {
                v15 = 0;
            }
            com.yunke.module_db.bean.ScriptTagDbBean v12_1 = new com.yunke.module_db.bean.ScriptTagDbBean(v13_0, v15, v2_0.getLong(v5_1));
            v12_1.setId(v2_0.getLong(v6_1));
            v12_1.setCallType(v2_0.getInt(v7_1));
            v12_1.setDataSource(v2_0.getInt(v8_1));
            v12_1.setStatus(v2_0.getInt(v9_1));
            v10_1.add(v12_1);
        }
        v2_0.close();
        v1_1.release();
        return v10_1;
    }

    public java.util.List query(int p19)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_tag where  status = ? AND name!=\'\' order by create_time ", 1);
        v1_1.bindLong(1, ((long) p19));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "script_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "create_time");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_type");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "data_source");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (Throwable v0_4) {
            v2_1.close();
            v1_1.release();
            throw v0_4;
        }
        while (v2_1.moveToNext()) {
            String v15;
            long v13_0 = v2_1.getLong(v0_3);
            if (!v2_1.isNull(v4_1)) {
                v15 = v2_1.getString(v4_1);
            } else {
                v15 = 0;
            }
            com.yunke.module_db.bean.ScriptTagDbBean v12_1 = new com.yunke.module_db.bean.ScriptTagDbBean(v13_0, v15, v2_1.getLong(v5_1));
            v12_1.setId(v2_1.getLong(v6_1));
            v12_1.setCallType(v2_1.getInt(v7_1));
            v12_1.setDataSource(v2_1.getInt(v8_1));
            v12_1.setStatus(v2_1.getInt(v9_1));
            v10_1.add(v12_1);
        }
        v2_1.close();
        v1_1.release();
        return v10_1;
    }

    public java.util.List query(int p19, int p20, int p21)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_tag where  status = ? AND name!=\'\' order by create_time  limit ?,?", 3);
        v1_1.bindLong(1, ((long) p19));
        v1_1.bindLong(2, ((long) p20));
        v1_1.bindLong(3, ((long) p21));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "script_id");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "create_time");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "call_type");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "data_source");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "status");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_4) {
            v2_3.close();
            v1_1.release();
            throw v0_4;
        }
        while (v2_3.moveToNext()) {
            String v15;
            long v13_0 = v2_3.getLong(v0_3);
            if (!v2_3.isNull(v4_3)) {
                v15 = v2_3.getString(v4_3);
            } else {
                v15 = 0;
            }
            com.yunke.module_db.bean.ScriptTagDbBean v12_1 = new com.yunke.module_db.bean.ScriptTagDbBean(v13_0, v15, v2_3.getLong(v5_1));
            v12_1.setId(v2_3.getLong(v6_1));
            v12_1.setCallType(v2_3.getInt(v7_1));
            v12_1.setDataSource(v2_3.getInt(v8_1));
            v12_1.setStatus(v2_3.getInt(v9_1));
            v10_1.add(v12_1);
        }
        v2_3.close();
        v1_1.release();
        return v10_1;
    }

    public java.util.List query(long p19)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_tag where script_id = ? order by create_time ", 1);
        v1_1.bindLong(1, p19);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "script_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "create_time");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_type");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "data_source");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (Throwable v0_3) {
            v2_1.close();
            v1_1.release();
            throw v0_3;
        }
        while (v2_1.moveToNext()) {
            String v15;
            long v13_0 = v2_1.getLong(v0_2);
            if (!v2_1.isNull(v4_1)) {
                v15 = v2_1.getString(v4_1);
            } else {
                v15 = 0;
            }
            com.yunke.module_db.bean.ScriptTagDbBean v12_1 = new com.yunke.module_db.bean.ScriptTagDbBean(v13_0, v15, v2_1.getLong(v5_1));
            v12_1.setId(v2_1.getLong(v6_1));
            v12_1.setCallType(v2_1.getInt(v7_1));
            v12_1.setDataSource(v2_1.getInt(v8_1));
            v12_1.setStatus(v2_1.getInt(v9_1));
            v10_1.add(v12_1);
        }
        v2_1.close();
        v1_1.release();
        return v10_1;
    }

    public java.util.List query(long p19, int p21)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_tag where script_id = ? and status = ? order by create_time ", 2);
        v1_1.bindLong(1, p19);
        v1_1.bindLong(2, ((long) p21));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "script_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "create_time");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "call_type");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "data_source");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "status");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v0_4) {
            v2_2.close();
            v1_1.release();
            throw v0_4;
        }
        while (v2_2.moveToNext()) {
            String v15;
            long v13_0 = v2_2.getLong(v0_3);
            if (!v2_2.isNull(v4_1)) {
                v15 = v2_2.getString(v4_1);
            } else {
                v15 = 0;
            }
            com.yunke.module_db.bean.ScriptTagDbBean v12_1 = new com.yunke.module_db.bean.ScriptTagDbBean(v13_0, v15, v2_2.getLong(v5_1));
            v12_1.setId(v2_2.getLong(v6_1));
            v12_1.setCallType(v2_2.getInt(v7_1));
            v12_1.setDataSource(v2_2.getInt(v8_1));
            v12_1.setStatus(v2_2.getInt(v9_1));
            v10_1.add(v12_1);
        }
        v2_2.close();
        v1_1.release();
        return v10_1;
    }

    public java.util.List query(String p19)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_tag where name = ? order by create_time ", 1);
        if (p19 != null) {
            v2_1.bindString(1, p19);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "script_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_type");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "data_source");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "status");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v1_2.getCount());
        } catch (Throwable v0_4) {
            v1_2.close();
            v2_1.release();
            throw v0_4;
        }
        while (v1_2.moveToNext()) {
            String v15;
            long v13_0 = v1_2.getLong(v0_3);
            if (!v1_2.isNull(v4_1)) {
                v15 = v1_2.getString(v4_1);
            } else {
                v15 = 0;
            }
            com.yunke.module_db.bean.ScriptTagDbBean v12_1 = new com.yunke.module_db.bean.ScriptTagDbBean(v13_0, v15, v1_2.getLong(v5_1));
            v12_1.setId(v1_2.getLong(v6_1));
            v12_1.setCallType(v1_2.getInt(v7_1));
            v12_1.setDataSource(v1_2.getInt(v8_1));
            v12_1.setStatus(v1_2.getInt(v9_1));
            v10_1.add(v12_1);
        }
        v1_2.close();
        v2_1.release();
        return v10_1;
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

    public int updateStatus(long p5, int p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateStatus.acquire();
        v0_2.bindLong(1, ((long) p7));
        v0_2.bindLong(2, p5);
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
