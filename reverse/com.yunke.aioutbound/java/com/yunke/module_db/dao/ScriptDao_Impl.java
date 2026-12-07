package com.yunke.module_db.dao;
public final class ScriptDao_Impl implements com.yunke.module_db.dao.ScriptDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfScriptDbBean;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteParent;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeletePath;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateContent;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateName;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateSort;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateStatus;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateType;

    public ScriptDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfScriptDbBean = new com.yunke.module_db.dao.ScriptDao_Impl$1(this, p2);
        this.__preparedStmtOfDeleteAll = new com.yunke.module_db.dao.ScriptDao_Impl$2(this, p2);
        this.__preparedStmtOfDelete = new com.yunke.module_db.dao.ScriptDao_Impl$3(this, p2);
        this.__preparedStmtOfDelete_1 = new com.yunke.module_db.dao.ScriptDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteParent = new com.yunke.module_db.dao.ScriptDao_Impl$5(this, p2);
        this.__preparedStmtOfDeletePath = new com.yunke.module_db.dao.ScriptDao_Impl$6(this, p2);
        this.__preparedStmtOfUpdateStatus = new com.yunke.module_db.dao.ScriptDao_Impl$7(this, p2);
        this.__preparedStmtOfUpdateName = new com.yunke.module_db.dao.ScriptDao_Impl$8(this, p2);
        this.__preparedStmtOfUpdateType = new com.yunke.module_db.dao.ScriptDao_Impl$9(this, p2);
        this.__preparedStmtOfUpdateContent = new com.yunke.module_db.dao.ScriptDao_Impl$10(this, p2);
        this.__preparedStmtOfUpdateSort = new com.yunke.module_db.dao.ScriptDao_Impl$11(this, p2);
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

    public void deleteParent(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteParent.acquire();
        v0_2.bindLong(1, p3);
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfDeleteParent;
            v2_1.release(v0_2);
            return;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfDeleteParent.release(v0_2);
            throw v3_3;
        }
    }

    public void deletePath(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeletePath.acquire();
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
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfDeletePath;
            v2_1.release(v0_2);
            return;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfDeletePath.release(v0_2);
            throw v3_3;
        }
    }

    public long insert(com.yunke.module_db.bean.ScriptDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfScriptDbBean.insertAndReturnId(p3);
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
            this.__insertionAdapterOfScriptDbBean.insert(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }

    public com.yunke.module_db.bean.ScriptDbBean query(long p24)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script  where _id = ?", 1);
        v1_1.bindLong(1, p24);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.module_db.bean.ScriptDbBean v3_0 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "parent_id");
            long v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "position");
        } catch (int v0_14) {
            v2_1.close();
            v1_1.release();
            throw v0_14;
        }
        if (v2_1.moveToFirst()) {
            String v17;
            long v15 = v2_1.getLong(v0_2);
            if (!v2_1.isNull(v4_1)) {
                v17 = v2_1.getString(v4_1);
            } else {
                v17 = 0;
            }
            String v18;
            if (!v2_1.isNull(v5_1)) {
                v18 = v2_1.getString(v5_1);
            } else {
                v18 = 0;
            }
            String v19;
            if (!v2_1.isNull(v6_1)) {
                v19 = v2_1.getString(v6_1);
            } else {
                v19 = 0;
            }
            String v20;
            if (!v2_1.isNull(v7_1)) {
                v20 = v2_1.getString(v7_1);
            } else {
                v20 = 0;
            }
            com.yunke.module_db.bean.ScriptDbBean v14_1 = new com.yunke.module_db.bean.ScriptDbBean(v15, v17, v18, v19, v20, v2_1.getLong(v8_1));
            v14_1.setId(v2_1.getLong(v9_1));
            v14_1.setStatus(v2_1.getInt(v10_1));
            if (!v2_1.isNull(v11_1)) {
                v3_0 = v2_1.getString(v11_1);
            } else {
            }
            v14_1.setRemark(v3_0);
            v14_1.setPosition(v2_1.getInt(v12_1));
            v3_0 = v14_1;
        }
        v2_1.close();
        v1_1.release();
        return v3_0;
    }

    public java.util.List query(long p25, int p27)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script where parent_id = ? and status=? order by position,create_time desc ", 2);
        v1_1.bindLong(1, p25);
        v1_1.bindLong(2, ((long) p27));
        this.__db.assertNotSuspendingTransaction();
        int v3_3 = 0;
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "parent_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "position");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v0_1) {
            v2_2.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_2.moveToNext()) {
            String v18;
            long v16 = v2_2.getLong(v0_4);
            if (!v2_2.isNull(v4_0)) {
                v18 = v2_2.getString(v4_0);
            } else {
                v18 = v3_3;
            }
            String v19;
            if (!v2_2.isNull(v5_1)) {
                v19 = v2_2.getString(v5_1);
            } else {
                v19 = v3_3;
            }
            String v20;
            if (!v2_2.isNull(v6_1)) {
                v20 = v2_2.getString(v6_1);
            } else {
                v20 = v3_3;
            }
            String v21;
            if (!v2_2.isNull(v7_1)) {
                v21 = v2_2.getString(v7_1);
            } else {
                v21 = v3_3;
            }
            int v3_1;
            com.yunke.module_db.bean.ScriptDbBean v15_1 = new com.yunke.module_db.bean.ScriptDbBean(v16, v18, v19, v20, v21, v2_2.getLong(v8_1));
            int v25_1 = v4_0;
            v15_1.setId(v2_2.getLong(v9_1));
            v15_1.setStatus(v2_2.getInt(v10_1));
            if (!v2_2.isNull(v11_1)) {
                v3_1 = v2_2.getString(v11_1);
            } else {
                v3_1 = 0;
            }
            v15_1.setRemark(v3_1);
            v15_1.setPosition(v2_2.getInt(v12_1));
            v13_1.add(v15_1);
            v4_0 = v25_1;
            v3_3 = 0;
        }
        v2_2.close();
        v1_1.release();
        return v13_1;
    }

    public java.util.List query(String p25)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script where type = ? order by position,create_time desc", 1);
        if (p25 != 0) {
            v2_1.bindString(1, p25);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        int v3_2 = 0;
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "parent_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "position");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v1_2.getCount());
        } catch (Throwable v0_1) {
            v1_2.close();
            v2_1.release();
            throw v0_1;
        }
        while (v1_2.moveToNext()) {
            String v18;
            long v16 = v1_2.getLong(v0_4);
            if (!v1_2.isNull(v4_0)) {
                v18 = v1_2.getString(v4_0);
            } else {
                v18 = v3_2;
            }
            String v19;
            if (!v1_2.isNull(v5_1)) {
                v19 = v1_2.getString(v5_1);
            } else {
                v19 = v3_2;
            }
            String v20;
            if (!v1_2.isNull(v6_1)) {
                v20 = v1_2.getString(v6_1);
            } else {
                v20 = v3_2;
            }
            String v21;
            if (!v1_2.isNull(v7_1)) {
                v21 = v1_2.getString(v7_1);
            } else {
                v21 = v3_2;
            }
            int v3_0;
            com.yunke.module_db.bean.ScriptDbBean v15_1 = new com.yunke.module_db.bean.ScriptDbBean(v16, v18, v19, v20, v21, v1_2.getLong(v8_1));
            int v25_1 = v4_0;
            v15_1.setId(v1_2.getLong(v9_1));
            v15_1.setStatus(v1_2.getInt(v10_1));
            if (!v1_2.isNull(v11_1)) {
                v3_0 = v1_2.getString(v11_1);
            } else {
                v3_0 = 0;
            }
            v15_1.setRemark(v3_0);
            v15_1.setPosition(v1_2.getInt(v12_1));
            v13_1.add(v15_1);
            v4_0 = v25_1;
            v3_2 = 0;
        }
        v1_2.close();
        v2_1.release();
        return v13_1;
    }

    public java.util.List query(String p25, int p26)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script where type = ? and status=? order by position,create_time desc ", 2);
        if (p25 != 0) {
            v2_1.bindString(1, p25);
        } else {
            v2_1.bindNull(1);
        }
        v2_1.bindLong(2, ((long) p26));
        this.__db.assertNotSuspendingTransaction();
        int v3_3 = 0;
        android.database.Cursor v1_4 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "parent_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "position");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v1_4.getCount());
        } catch (Throwable v0_1) {
            v1_4.close();
            v2_1.release();
            throw v0_1;
        }
        while (v1_4.moveToNext()) {
            String v18;
            long v16 = v1_4.getLong(v0_4);
            if (!v1_4.isNull(v4_1)) {
                v18 = v1_4.getString(v4_1);
            } else {
                v18 = v3_3;
            }
            String v19;
            if (!v1_4.isNull(v5_1)) {
                v19 = v1_4.getString(v5_1);
            } else {
                v19 = v3_3;
            }
            String v20;
            if (!v1_4.isNull(v6_1)) {
                v20 = v1_4.getString(v6_1);
            } else {
                v20 = v3_3;
            }
            String v21;
            if (!v1_4.isNull(v7_1)) {
                v21 = v1_4.getString(v7_1);
            } else {
                v21 = v3_3;
            }
            int v3_1;
            com.yunke.module_db.bean.ScriptDbBean v15_1 = new com.yunke.module_db.bean.ScriptDbBean(v16, v18, v19, v20, v21, v1_4.getLong(v8_1));
            int v25_1 = v4_1;
            v15_1.setId(v1_4.getLong(v9_1));
            v15_1.setStatus(v1_4.getInt(v10_1));
            if (!v1_4.isNull(v11_1)) {
                v3_1 = v1_4.getString(v11_1);
            } else {
                v3_1 = 0;
            }
            v15_1.setRemark(v3_1);
            v15_1.setPosition(v1_4.getInt(v12_1));
            v13_1.add(v15_1);
            v4_1 = v25_1;
            v3_3 = 0;
        }
        v1_4.close();
        v2_1.release();
        return v13_1;
    }

    public java.util.List queryAll()
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script order by position,create_time desc ", 0);
        this.__db.assertNotSuspendingTransaction();
        int v3_1 = 0;
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "parent_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "position");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_0.getCount());
        } catch (Throwable v0_4) {
            v2_0.close();
            v1_1.release();
            throw v0_4;
        }
        while (v2_0.moveToNext()) {
            String v18;
            long v16 = v2_0.getLong(v0_2);
            if (!v2_0.isNull(v4_0)) {
                v18 = v2_0.getString(v4_0);
            } else {
                v18 = v3_1;
            }
            String v19;
            if (!v2_0.isNull(v5_1)) {
                v19 = v2_0.getString(v5_1);
            } else {
                v19 = v3_1;
            }
            String v20;
            if (!v2_0.isNull(v6_1)) {
                v20 = v2_0.getString(v6_1);
            } else {
                v20 = v3_1;
            }
            String v21;
            if (!v2_0.isNull(v7_1)) {
                v21 = v2_0.getString(v7_1);
            } else {
                v21 = v3_1;
            }
            int v3_6;
            com.yunke.module_db.bean.ScriptDbBean v15_1 = new com.yunke.module_db.bean.ScriptDbBean(v16, v18, v19, v20, v21, v2_0.getLong(v8_1));
            int v14_10 = v4_0;
            v15_1.setId(v2_0.getLong(v9_1));
            v15_1.setStatus(v2_0.getInt(v10_1));
            if (!v2_0.isNull(v11_1)) {
                v3_6 = v2_0.getString(v11_1);
            } else {
                v3_6 = 0;
            }
            v15_1.setRemark(v3_6);
            v15_1.setPosition(v2_0.getInt(v12_1));
            v13_1.add(v15_1);
            v4_0 = v14_10;
            v3_1 = 0;
        }
        v2_0.close();
        v1_1.release();
        return v13_1;
    }

    public java.util.List queryById(long p25, int p27)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script where _id = ? and status=? ", 2);
        v1_1.bindLong(1, p25);
        v1_1.bindLong(2, ((long) p27));
        this.__db.assertNotSuspendingTransaction();
        int v3_3 = 0;
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "parent_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "position");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v0_1) {
            v2_2.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_2.moveToNext()) {
            String v18;
            long v16 = v2_2.getLong(v0_4);
            if (!v2_2.isNull(v4_0)) {
                v18 = v2_2.getString(v4_0);
            } else {
                v18 = v3_3;
            }
            String v19;
            if (!v2_2.isNull(v5_1)) {
                v19 = v2_2.getString(v5_1);
            } else {
                v19 = v3_3;
            }
            String v20;
            if (!v2_2.isNull(v6_1)) {
                v20 = v2_2.getString(v6_1);
            } else {
                v20 = v3_3;
            }
            String v21;
            if (!v2_2.isNull(v7_1)) {
                v21 = v2_2.getString(v7_1);
            } else {
                v21 = v3_3;
            }
            int v3_1;
            com.yunke.module_db.bean.ScriptDbBean v15_1 = new com.yunke.module_db.bean.ScriptDbBean(v16, v18, v19, v20, v21, v2_2.getLong(v8_1));
            int v25_1 = v4_0;
            v15_1.setId(v2_2.getLong(v9_1));
            v15_1.setStatus(v2_2.getInt(v10_1));
            if (!v2_2.isNull(v11_1)) {
                v3_1 = v2_2.getString(v11_1);
            } else {
                v3_1 = 0;
            }
            v15_1.setRemark(v3_1);
            v15_1.setPosition(v2_2.getInt(v12_1));
            v13_1.add(v15_1);
            v4_0 = v25_1;
            v3_3 = 0;
        }
        v2_2.close();
        v1_1.release();
        return v13_1;
    }

    public java.util.List queryFromFileName(String p25)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script where path like ? order by position,create_time desc ", 1);
        if (p25 != 0) {
            v2_1.bindString(1, p25);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        int v3_2 = 0;
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "parent_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "position");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v1_2.getCount());
        } catch (Throwable v0_1) {
            v1_2.close();
            v2_1.release();
            throw v0_1;
        }
        while (v1_2.moveToNext()) {
            String v18;
            long v16 = v1_2.getLong(v0_4);
            if (!v1_2.isNull(v4_0)) {
                v18 = v1_2.getString(v4_0);
            } else {
                v18 = v3_2;
            }
            String v19;
            if (!v1_2.isNull(v5_1)) {
                v19 = v1_2.getString(v5_1);
            } else {
                v19 = v3_2;
            }
            String v20;
            if (!v1_2.isNull(v6_1)) {
                v20 = v1_2.getString(v6_1);
            } else {
                v20 = v3_2;
            }
            String v21;
            if (!v1_2.isNull(v7_1)) {
                v21 = v1_2.getString(v7_1);
            } else {
                v21 = v3_2;
            }
            int v3_0;
            com.yunke.module_db.bean.ScriptDbBean v15_1 = new com.yunke.module_db.bean.ScriptDbBean(v16, v18, v19, v20, v21, v1_2.getLong(v8_1));
            int v25_1 = v4_0;
            v15_1.setId(v1_2.getLong(v9_1));
            v15_1.setStatus(v1_2.getInt(v10_1));
            if (!v1_2.isNull(v11_1)) {
                v3_0 = v1_2.getString(v11_1);
            } else {
                v3_0 = 0;
            }
            v15_1.setRemark(v3_0);
            v15_1.setPosition(v1_2.getInt(v12_1));
            v13_1.add(v15_1);
            v4_0 = v25_1;
            v3_2 = 0;
        }
        v1_2.close();
        v2_1.release();
        return v13_1;
    }

    public java.util.List queryFromScript(String p25)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script where parent_id != 0 and  name = ? order by position,create_time desc ", 1);
        if (p25 != 0) {
            v2_1.bindString(1, p25);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        int v3_2 = 0;
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "parent_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "position");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v1_2.getCount());
        } catch (Throwable v0_1) {
            v1_2.close();
            v2_1.release();
            throw v0_1;
        }
        while (v1_2.moveToNext()) {
            String v18;
            long v16 = v1_2.getLong(v0_4);
            if (!v1_2.isNull(v4_0)) {
                v18 = v1_2.getString(v4_0);
            } else {
                v18 = v3_2;
            }
            String v19;
            if (!v1_2.isNull(v5_1)) {
                v19 = v1_2.getString(v5_1);
            } else {
                v19 = v3_2;
            }
            String v20;
            if (!v1_2.isNull(v6_1)) {
                v20 = v1_2.getString(v6_1);
            } else {
                v20 = v3_2;
            }
            String v21;
            if (!v1_2.isNull(v7_1)) {
                v21 = v1_2.getString(v7_1);
            } else {
                v21 = v3_2;
            }
            int v3_0;
            com.yunke.module_db.bean.ScriptDbBean v15_1 = new com.yunke.module_db.bean.ScriptDbBean(v16, v18, v19, v20, v21, v1_2.getLong(v8_1));
            int v25_1 = v4_0;
            v15_1.setId(v1_2.getLong(v9_1));
            v15_1.setStatus(v1_2.getInt(v10_1));
            if (!v1_2.isNull(v11_1)) {
                v3_0 = v1_2.getString(v11_1);
            } else {
                v3_0 = 0;
            }
            v15_1.setRemark(v3_0);
            v15_1.setPosition(v1_2.getInt(v12_1));
            v13_1.add(v15_1);
            v4_0 = v25_1;
            v3_2 = 0;
        }
        v1_2.close();
        v2_1.release();
        return v13_1;
    }

    public java.util.List queryFromType(String p25, String p26)
    {
        androidx.room.RoomSQLiteQuery v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script where type = ? and  name = ? order by position,create_time desc ", 2);
        if (p25 != null) {
            v3_0.bindString(1, p25);
        } else {
            v3_0.bindNull(1);
        }
        if (p26 != null) {
            v3_0.bindString(2, p26);
        } else {
            v3_0.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        int v2_5 = 0;
        android.database.Cursor v1_3 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "parent_id");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "position");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v1_3.getCount());
        } catch (Throwable v0_1) {
            androidx.room.RoomSQLiteQuery v14_11 = v3_0;
            v1_3.close();
            v14_11.release();
            throw v0_1;
        }
        while (v1_3.moveToNext()) {
            String v18;
            long v16 = v1_3.getLong(v0_4);
            if (!v1_3.isNull(v4_1)) {
                v18 = v1_3.getString(v4_1);
            } else {
                v18 = v2_5;
            }
            String v19;
            if (!v1_3.isNull(v5_1)) {
                v19 = v1_3.getString(v5_1);
            } else {
                v19 = v2_5;
            }
            String v20;
            if (!v1_3.isNull(v6_1)) {
                v20 = v1_3.getString(v6_1);
            } else {
                v20 = v2_5;
            }
            String v21;
            if (!v1_3.isNull(v7_1)) {
                v21 = v1_3.getString(v7_1);
            } else {
                v21 = v2_5;
            }
            com.yunke.module_db.bean.ScriptDbBean v15_1 = new com.yunke.module_db.bean.ScriptDbBean(v16, v18, v19, v20, v21, v1_3.getLong(v8_1));
            v14_11 = v3_0;
            try {
                int v2_3;
                v15_1.setId(v1_3.getLong(v9_1));
                v15_1.setStatus(v1_3.getInt(v10_1));
            } catch (Throwable v0_1) {
            }
            if (!v1_3.isNull(v11_1)) {
                v2_3 = v1_3.getString(v11_1);
            } else {
                v2_3 = 0;
            }
            v15_1.setRemark(v2_3);
            v15_1.setPosition(v1_3.getInt(v12_1));
            v13_1.add(v15_1);
            v3_0 = v14_11;
            v2_5 = 0;
        }
        androidx.room.RoomSQLiteQuery v14_2 = v3_0;
        v1_3.close();
        v14_2.release();
        return v13_1;
    }

    public java.util.List queryParent(long p25)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script where parent_id = ? order by position,create_time desc ", 1);
        v1_1.bindLong(1, p25);
        this.__db.assertNotSuspendingTransaction();
        int v3_2 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "parent_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "position");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (Throwable v0_1) {
            v2_1.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_1.moveToNext()) {
            String v18;
            long v16 = v2_1.getLong(v0_3);
            if (!v2_1.isNull(v4_0)) {
                v18 = v2_1.getString(v4_0);
            } else {
                v18 = v3_2;
            }
            String v19;
            if (!v2_1.isNull(v5_1)) {
                v19 = v2_1.getString(v5_1);
            } else {
                v19 = v3_2;
            }
            String v20;
            if (!v2_1.isNull(v6_1)) {
                v20 = v2_1.getString(v6_1);
            } else {
                v20 = v3_2;
            }
            String v21;
            if (!v2_1.isNull(v7_1)) {
                v21 = v2_1.getString(v7_1);
            } else {
                v21 = v3_2;
            }
            int v3_0;
            com.yunke.module_db.bean.ScriptDbBean v15_1 = new com.yunke.module_db.bean.ScriptDbBean(v16, v18, v19, v20, v21, v2_1.getLong(v8_1));
            int v25_1 = v4_0;
            v15_1.setId(v2_1.getLong(v9_1));
            v15_1.setStatus(v2_1.getInt(v10_1));
            if (!v2_1.isNull(v11_1)) {
                v3_0 = v2_1.getString(v11_1);
            } else {
                v3_0 = 0;
            }
            v15_1.setRemark(v3_0);
            v15_1.setPosition(v2_1.getInt(v12_1));
            v13_1.add(v15_1);
            v4_0 = v25_1;
            v3_2 = 0;
        }
        v2_1.close();
        v1_1.release();
        return v13_1;
    }

    public java.util.List queryParentId(long p25, String p27)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script where parent_id = ? and type = ? order by position,create_time desc ", 2);
        v2_1.bindLong(1, p25);
        if (p27 != null) {
            v2_1.bindString(2, p27);
        } else {
            v2_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        int v3_3 = 0;
        android.database.Cursor v1_3 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "parent_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "position");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v1_3.getCount());
        } catch (Throwable v0_1) {
            v1_3.close();
            v2_1.release();
            throw v0_1;
        }
        while (v1_3.moveToNext()) {
            String v18;
            long v16 = v1_3.getLong(v0_4);
            if (!v1_3.isNull(v4_0)) {
                v18 = v1_3.getString(v4_0);
            } else {
                v18 = v3_3;
            }
            String v19;
            if (!v1_3.isNull(v5_1)) {
                v19 = v1_3.getString(v5_1);
            } else {
                v19 = v3_3;
            }
            String v20;
            if (!v1_3.isNull(v6_1)) {
                v20 = v1_3.getString(v6_1);
            } else {
                v20 = v3_3;
            }
            String v21;
            if (!v1_3.isNull(v7_1)) {
                v21 = v1_3.getString(v7_1);
            } else {
                v21 = v3_3;
            }
            int v3_1;
            com.yunke.module_db.bean.ScriptDbBean v15_1 = new com.yunke.module_db.bean.ScriptDbBean(v16, v18, v19, v20, v21, v1_3.getLong(v8_1));
            int v25_1 = v4_0;
            v15_1.setId(v1_3.getLong(v9_1));
            v15_1.setStatus(v1_3.getInt(v10_1));
            if (!v1_3.isNull(v11_1)) {
                v3_1 = v1_3.getString(v11_1);
            } else {
                v3_1 = 0;
            }
            v15_1.setRemark(v3_1);
            v15_1.setPosition(v1_3.getInt(v12_1));
            v13_1.add(v15_1);
            v4_0 = v25_1;
            v3_3 = 0;
        }
        v1_3.close();
        v2_1.release();
        return v13_1;
    }

    public java.util.List queryTextNotNull()
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script where path !=\'\'  and text_content != \'\'", 0);
        this.__db.assertNotSuspendingTransaction();
        int v3_1 = 0;
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "parent_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "position");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_0.getCount());
        } catch (Throwable v0_4) {
            v2_0.close();
            v1_1.release();
            throw v0_4;
        }
        while (v2_0.moveToNext()) {
            String v18;
            long v16 = v2_0.getLong(v0_2);
            if (!v2_0.isNull(v4_0)) {
                v18 = v2_0.getString(v4_0);
            } else {
                v18 = v3_1;
            }
            String v19;
            if (!v2_0.isNull(v5_1)) {
                v19 = v2_0.getString(v5_1);
            } else {
                v19 = v3_1;
            }
            String v20;
            if (!v2_0.isNull(v6_1)) {
                v20 = v2_0.getString(v6_1);
            } else {
                v20 = v3_1;
            }
            String v21;
            if (!v2_0.isNull(v7_1)) {
                v21 = v2_0.getString(v7_1);
            } else {
                v21 = v3_1;
            }
            int v3_6;
            com.yunke.module_db.bean.ScriptDbBean v15_1 = new com.yunke.module_db.bean.ScriptDbBean(v16, v18, v19, v20, v21, v2_0.getLong(v8_1));
            int v14_10 = v4_0;
            v15_1.setId(v2_0.getLong(v9_1));
            v15_1.setStatus(v2_0.getInt(v10_1));
            if (!v2_0.isNull(v11_1)) {
                v3_6 = v2_0.getString(v11_1);
            } else {
                v3_6 = 0;
            }
            v15_1.setRemark(v3_6);
            v15_1.setPosition(v2_0.getInt(v12_1));
            v13_1.add(v15_1);
            v4_0 = v14_10;
            v3_1 = 0;
        }
        v2_0.close();
        v1_1.release();
        return v13_1;
    }

    public java.util.List queryTextNull()
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script where path !=\'\'  and text_content = \'\'  LIMIT 1", 0);
        this.__db.assertNotSuspendingTransaction();
        int v3_1 = 0;
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "parent_id");
            int v4_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "status");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "position");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_0.getCount());
        } catch (Throwable v0_4) {
            v2_0.close();
            v1_1.release();
            throw v0_4;
        }
        while (v2_0.moveToNext()) {
            String v18;
            long v16 = v2_0.getLong(v0_2);
            if (!v2_0.isNull(v4_0)) {
                v18 = v2_0.getString(v4_0);
            } else {
                v18 = v3_1;
            }
            String v19;
            if (!v2_0.isNull(v5_1)) {
                v19 = v2_0.getString(v5_1);
            } else {
                v19 = v3_1;
            }
            String v20;
            if (!v2_0.isNull(v6_1)) {
                v20 = v2_0.getString(v6_1);
            } else {
                v20 = v3_1;
            }
            String v21;
            if (!v2_0.isNull(v7_1)) {
                v21 = v2_0.getString(v7_1);
            } else {
                v21 = v3_1;
            }
            int v3_6;
            com.yunke.module_db.bean.ScriptDbBean v15_1 = new com.yunke.module_db.bean.ScriptDbBean(v16, v18, v19, v20, v21, v2_0.getLong(v8_1));
            int v14_10 = v4_0;
            v15_1.setId(v2_0.getLong(v9_1));
            v15_1.setStatus(v2_0.getInt(v10_1));
            if (!v2_0.isNull(v11_1)) {
                v3_6 = v2_0.getString(v11_1);
            } else {
                v3_6 = 0;
            }
            v15_1.setRemark(v3_6);
            v15_1.setPosition(v2_0.getInt(v12_1));
            v13_1.add(v15_1);
            v4_0 = v14_10;
            v3_1 = 0;
        }
        v2_0.close();
        v1_1.release();
        return v13_1;
    }

    public int updateContent(String p3, String p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateContent.acquire();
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
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdateContent;
            v2_1.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdateContent.release(v0_2);
            throw v3_3;
        }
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

    public int updateSort(long p5, int p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateSort.acquire();
        v0_2.bindLong(1, ((long) p7));
        v0_2.bindLong(2, p5);
        this.__db.beginTransaction();
        try {
            Throwable v5_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v4_1 = this.__preparedStmtOfUpdateSort;
            v4_1.release(v0_2);
            return v5_2;
        } catch (Throwable v5_3) {
            v4_1.__db.endTransaction();
            v4_1.__preparedStmtOfUpdateSort.release(v0_2);
            throw v5_3;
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

    public int updateType(long p3, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateType.acquire();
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
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdateType;
            v2_1.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdateType.release(v0_2);
            throw v3_3;
        }
    }
}
