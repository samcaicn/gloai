package com.yunke.module_db.dao;
public final class ScriptRecordDao_Impl implements com.yunke.module_db.dao.ScriptRecordDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfScriptRecordDbBean;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteFormScript;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteFromType;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdate;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateClonePath;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdatePath;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateSort;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdate_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdate_2;

    public ScriptRecordDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfScriptRecordDbBean = new com.yunke.module_db.dao.ScriptRecordDao_Impl$1(this, p2);
        this.__preparedStmtOfDelete = new com.yunke.module_db.dao.ScriptRecordDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteFromType = new com.yunke.module_db.dao.ScriptRecordDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteFormScript = new com.yunke.module_db.dao.ScriptRecordDao_Impl$4(this, p2);
        this.__preparedStmtOfUpdatePath = new com.yunke.module_db.dao.ScriptRecordDao_Impl$5(this, p2);
        this.__preparedStmtOfUpdate = new com.yunke.module_db.dao.ScriptRecordDao_Impl$6(this, p2);
        this.__preparedStmtOfUpdate_1 = new com.yunke.module_db.dao.ScriptRecordDao_Impl$7(this, p2);
        this.__preparedStmtOfUpdate_2 = new com.yunke.module_db.dao.ScriptRecordDao_Impl$8(this, p2);
        this.__preparedStmtOfUpdateSort = new com.yunke.module_db.dao.ScriptRecordDao_Impl$9(this, p2);
        this.__preparedStmtOfDeleteAll = new com.yunke.module_db.dao.ScriptRecordDao_Impl$10(this, p2);
        this.__preparedStmtOfUpdateClonePath = new com.yunke.module_db.dao.ScriptRecordDao_Impl$11(this, p2);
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

    public void deleteFormScript(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteFormScript.acquire();
        v0_2.bindLong(1, p3);
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfDeleteFormScript;
            v2_1.release(v0_2);
            return;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfDeleteFormScript.release(v0_2);
            throw v3_3;
        }
    }

    public void deleteFromType(int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteFromType.acquire();
        v0_2.bindLong(1, ((long) p5));
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v4_1 = this.__preparedStmtOfDeleteFromType;
            v4_1.release(v0_2);
            return;
        } catch (Throwable v5_3) {
            v4_1.__db.endTransaction();
            v4_1.__preparedStmtOfDeleteFromType.release(v0_2);
            throw v5_3;
        }
    }

    public long insert(com.yunke.module_db.bean.ScriptRecordDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfScriptRecordDbBean.insertAndReturnId(p3);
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
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_record", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "script_id");
            int v4_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "server_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "type");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "call_type");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "data_source");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "duration");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "status");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "remark");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "position");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "clone_duration");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "clone_path");
                java.util.ArrayList v1_5 = new java.util.ArrayList(v2_0.getCount());
            } catch (Throwable v0_3) {
                v2_0.close();
                v16.release();
                throw v0_3;
            }
            while (v2_0.moveToNext()) {
                String v25;
                int v20_0 = v2_0.getLong(v0_2);
                long v22 = v2_0.getLong(v4_9);
                int v24 = v2_0.getInt(v5_3);
                if (!v2_0.isNull(v6_1)) {
                    v25 = v2_0.getString(v6_1);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v2_0.isNull(v7_1)) {
                    v26 = v2_0.getString(v7_1);
                } else {
                    v26 = 0;
                }
                int v4_5;
                com.yunke.module_db.bean.ScriptRecordDbBean v3_10 = new com.yunke.module_db.bean.ScriptRecordDbBean(v20_0, v22, v24, v25, v26, v2_0.getLong(v8_1));
                int v19_2 = v4_9;
                int v20_1 = v5_3;
                v3_10.setId(v2_0.getLong(v9_1));
                v3_10.setCallType(v2_0.getInt(v10_1));
                v3_10.setDataSource(v2_0.getInt(v11_1));
                v3_10.setDuration(v2_0.getInt(v12_1));
                v3_10.setStatus(v2_0.getInt(v13_1));
                if (!v2_0.isNull(v14_1)) {
                    v4_5 = v2_0.getString(v14_1);
                } else {
                    v4_5 = 0;
                }
                int v5_1;
                v3_10.setRemark(v4_5);
                v3_10.setPosition(v2_0.getInt(v15_1));
                int v4_7 = v18;
                if (!v2_0.isNull(v4_7)) {
                    v5_1 = v2_0.getString(v4_7);
                } else {
                    v5_1 = 0;
                }
                v3_10.setClonePath(v5_1);
                int v5_2 = v17_1;
                int v17_0 = v0_2;
                v3_10.setCloneDuration(v2_0.getInt(v5_2));
                v1_5.add(v3_10);
                v18 = v4_7;
                v0_2 = v17_0;
                v4_9 = v19_2;
                v17_1 = v5_2;
                v5_3 = v20_1;
            }
            v2_0.close();
            v16.release();
            return v1_5;
        } catch (Throwable v0_3) {
            v16 = v1_1;
        }
    }

    public java.util.List query(int p29)
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_record where type = ? order by position,create_time desc", 1);
        v1_1.bindLong(1, ((long) p29));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "script_id");
            int v4_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "server_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "type");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_type");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "data_source");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "duration");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "remark");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "position");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v29_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "clone_duration");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "clone_path");
                java.util.ArrayList v1_5 = new java.util.ArrayList(v2_1.getCount());
            } catch (Throwable v0_2) {
                v2_1.close();
                v16.release();
                throw v0_2;
            }
            while (v2_1.moveToNext()) {
                String v24;
                int v19_1 = v2_1.getLong(v0_4);
                long v21 = v2_1.getLong(v4_9);
                int v23 = v2_1.getInt(v5_3);
                if (!v2_1.isNull(v6_1)) {
                    v24 = v2_1.getString(v6_1);
                } else {
                    v24 = 0;
                }
                String v25;
                if (!v2_1.isNull(v7_1)) {
                    v25 = v2_1.getString(v7_1);
                } else {
                    v25 = 0;
                }
                int v4_6;
                com.yunke.module_db.bean.ScriptRecordDbBean v3_11 = new com.yunke.module_db.bean.ScriptRecordDbBean(v19_1, v21, v23, v24, v25, v2_1.getLong(v8_1));
                int v18_0 = v4_9;
                int v19_0 = v5_3;
                v3_11.setId(v2_1.getLong(v9_1));
                v3_11.setCallType(v2_1.getInt(v10_1));
                v3_11.setDataSource(v2_1.getInt(v11_1));
                v3_11.setDuration(v2_1.getInt(v12_1));
                v3_11.setStatus(v2_1.getInt(v13_1));
                if (!v2_1.isNull(v14_1)) {
                    v4_6 = v2_1.getString(v14_1);
                } else {
                    v4_6 = 0;
                }
                int v5_1;
                v3_11.setRemark(v4_6);
                v3_11.setPosition(v2_1.getInt(v15_1));
                int v4_8 = v17;
                if (!v2_1.isNull(v4_8)) {
                    v5_1 = v2_1.getString(v4_8);
                } else {
                    v5_1 = 0;
                }
                v3_11.setClonePath(v5_1);
                int v5_2 = v29_2;
                int v29_1 = v0_4;
                v3_11.setCloneDuration(v2_1.getInt(v5_2));
                v1_5.add(v3_11);
                v0_4 = v29_1;
                v17 = v4_8;
                v29_2 = v5_2;
                v4_9 = v18_0;
                v5_3 = v19_0;
            }
            v2_1.close();
            v16.release();
            return v1_5;
        } catch (Throwable v0_2) {
            v16 = v1_1;
        }
    }

    public java.util.List query(int p28, int p29)
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_record where type = ? and  data_source = ? order by position,create_time desc", 2);
        v1_1.bindLong(1, ((long) p28));
        v1_1.bindLong(2, ((long) p29));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "script_id");
            int v4_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "server_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "type");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "call_type");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "data_source");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "duration");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "status");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "remark");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "position");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v28_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "clone_duration");
                int v29_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "clone_path");
                java.util.ArrayList v1_5 = new java.util.ArrayList(v2_2.getCount());
            } catch (Throwable v0_1) {
                v2_2.close();
                v16.release();
                throw v0_1;
            }
            while (v2_2.moveToNext()) {
                String v23;
                int v18_1 = v2_2.getLong(v0_4);
                long v20 = v2_2.getLong(v4_9);
                int v22 = v2_2.getInt(v5_3);
                if (!v2_2.isNull(v6_1)) {
                    v23 = v2_2.getString(v6_1);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v2_2.isNull(v7_1)) {
                    v24 = v2_2.getString(v7_1);
                } else {
                    v24 = 0;
                }
                int v4_6;
                com.yunke.module_db.bean.ScriptRecordDbBean v3_1 = new com.yunke.module_db.bean.ScriptRecordDbBean(v18_1, v20, v22, v23, v24, v2_2.getLong(v8_1));
                int v17_2 = v4_9;
                int v18_0 = v5_3;
                v3_1.setId(v2_2.getLong(v9_1));
                v3_1.setCallType(v2_2.getInt(v10_1));
                v3_1.setDataSource(v2_2.getInt(v11_1));
                v3_1.setDuration(v2_2.getInt(v12_1));
                v3_1.setStatus(v2_2.getInt(v13_1));
                if (!v2_2.isNull(v14_1)) {
                    v4_6 = v2_2.getString(v14_1);
                } else {
                    v4_6 = 0;
                }
                int v5_1;
                v3_1.setRemark(v4_6);
                v3_1.setPosition(v2_2.getInt(v15_1));
                int v4_8 = v29_1;
                if (!v2_2.isNull(v4_8)) {
                    v5_1 = v2_2.getString(v4_8);
                } else {
                    v5_1 = 0;
                }
                v3_1.setClonePath(v5_1);
                int v5_2 = v28_2;
                int v28_1 = v0_4;
                v3_1.setCloneDuration(v2_2.getInt(v5_2));
                v1_5.add(v3_1);
                v0_4 = v28_1;
                v29_1 = v4_8;
                v28_2 = v5_2;
                v4_9 = v17_2;
                v5_3 = v18_0;
            }
            v2_2.close();
            v16.release();
            return v1_5;
        } catch (Throwable v0_1) {
            v16 = v1_1;
        }
    }

    public java.util.List query(int p28, int p29, int p30)
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_record where type = ? order by position,create_time desc LIMIT ? OFFSET (?-1) * ?", 4);
        v1_1.bindLong(1, ((long) p28));
        v1_1.bindLong(2, ((long) p30));
        v1_1.bindLong(3, ((long) p29));
        v1_1.bindLong(4, ((long) p30));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "script_id");
            int v4_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "server_id");
            int v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "type");
            int v6_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "call_type");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "data_source");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "duration");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "status");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "remark");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "position");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v28_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "clone_duration");
                int v29_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "clone_path");
                java.util.ArrayList v1_5 = new java.util.ArrayList(v2_3.getCount());
            } catch (Throwable v0_1) {
                v2_3.close();
                v16.release();
                throw v0_1;
            }
            while (v2_3.moveToNext()) {
                String v23;
                long v18 = v2_3.getLong(v0_3);
                long v20 = v2_3.getLong(v4_9);
                int v22 = v2_3.getInt(v5_5);
                if (!v2_3.isNull(v6_3)) {
                    v23 = v2_3.getString(v6_3);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v2_3.isNull(v7_1)) {
                    v24 = v2_3.getString(v7_1);
                } else {
                    v24 = 0;
                }
                int v4_6;
                com.yunke.module_db.bean.ScriptRecordDbBean v3_2 = new com.yunke.module_db.bean.ScriptRecordDbBean(v18, v20, v22, v23, v24, v2_3.getLong(v8_1));
                int v30_1 = v4_9;
                int v17_2 = v5_5;
                v3_2.setId(v2_3.getLong(v9_1));
                v3_2.setCallType(v2_3.getInt(v10_1));
                v3_2.setDataSource(v2_3.getInt(v11_1));
                v3_2.setDuration(v2_3.getInt(v12_1));
                v3_2.setStatus(v2_3.getInt(v13_1));
                if (!v2_3.isNull(v14_1)) {
                    v4_6 = v2_3.getString(v14_1);
                } else {
                    v4_6 = 0;
                }
                int v5_3;
                v3_2.setRemark(v4_6);
                v3_2.setPosition(v2_3.getInt(v15_1));
                int v4_8 = v29_1;
                if (!v2_3.isNull(v4_8)) {
                    v5_3 = v2_3.getString(v4_8);
                } else {
                    v5_3 = 0;
                }
                v3_2.setClonePath(v5_3);
                int v5_4 = v28_2;
                int v28_1 = v0_3;
                v3_2.setCloneDuration(v2_3.getInt(v5_4));
                v1_5.add(v3_2);
                v0_3 = v28_1;
                v29_1 = v4_8;
                v28_2 = v5_4;
                v5_5 = v17_2;
                v4_9 = v30_1;
            }
            v2_3.close();
            v16.release();
            return v1_5;
        } catch (Throwable v0_1) {
            v16 = v1_1;
        }
    }

    public java.util.List query(long p28)
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_record where server_id = ? order by position,create_time desc", 1);
        v1_1.bindLong(1, p28);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "script_id");
            int v4_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "server_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "type");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_type");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "data_source");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "duration");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "remark");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "position");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v28_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "clone_duration");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "clone_path");
                java.util.ArrayList v1_5 = new java.util.ArrayList(v2_1.getCount());
            } catch (Throwable v0_1) {
                v2_1.close();
                v16.release();
                throw v0_1;
            }
            while (v2_1.moveToNext()) {
                String v23;
                int v18_1 = v2_1.getLong(v0_4);
                long v20 = v2_1.getLong(v4_9);
                int v22 = v2_1.getInt(v5_3);
                if (!v2_1.isNull(v6_1)) {
                    v23 = v2_1.getString(v6_1);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v2_1.isNull(v7_1)) {
                    v24 = v2_1.getString(v7_1);
                } else {
                    v24 = 0;
                }
                int v4_6;
                com.yunke.module_db.bean.ScriptRecordDbBean v3_10 = new com.yunke.module_db.bean.ScriptRecordDbBean(v18_1, v20, v22, v23, v24, v2_1.getLong(v8_1));
                int v17_2 = v4_9;
                int v18_0 = v5_3;
                v3_10.setId(v2_1.getLong(v9_1));
                v3_10.setCallType(v2_1.getInt(v10_1));
                v3_10.setDataSource(v2_1.getInt(v11_1));
                v3_10.setDuration(v2_1.getInt(v12_1));
                v3_10.setStatus(v2_1.getInt(v13_1));
                if (!v2_1.isNull(v14_1)) {
                    v4_6 = v2_1.getString(v14_1);
                } else {
                    v4_6 = 0;
                }
                int v5_1;
                v3_10.setRemark(v4_6);
                v3_10.setPosition(v2_1.getInt(v15_1));
                int v4_8 = v29;
                if (!v2_1.isNull(v4_8)) {
                    v5_1 = v2_1.getString(v4_8);
                } else {
                    v5_1 = 0;
                }
                v3_10.setClonePath(v5_1);
                int v5_2 = v28_2;
                int v28_1 = v0_4;
                v3_10.setCloneDuration(v2_1.getInt(v5_2));
                v1_5.add(v3_10);
                v0_4 = v28_1;
                v29 = v4_8;
                v28_2 = v5_2;
                v4_9 = v17_2;
                v5_3 = v18_0;
            }
            v2_1.close();
            v16.release();
            return v1_5;
        } catch (Throwable v0_1) {
            v16 = v1_1;
        }
    }

    public java.util.List query(String p29)
    {
        java.util.ArrayList v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_record where text_content = ?", 1);
        if (p29 != 0) {
            v2_1.bindString(1, p29);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "script_id");
            int v4_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "server_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "type");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_type");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "data_source");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "duration");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "status");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "position");
            androidx.room.RoomSQLiteQuery v16 = v2_1;
            try {
                int v29_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "clone_duration");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "clone_path");
                java.util.ArrayList v2_5 = new java.util.ArrayList(v1_2.getCount());
            } catch (Throwable v0_2) {
                v1_2.close();
                v16.release();
                throw v0_2;
            }
            while (v1_2.moveToNext()) {
                String v24;
                int v19_1 = v1_2.getLong(v0_4);
                long v21 = v1_2.getLong(v4_9);
                int v23 = v1_2.getInt(v5_3);
                if (!v1_2.isNull(v6_1)) {
                    v24 = v1_2.getString(v6_1);
                } else {
                    v24 = 0;
                }
                String v25;
                if (!v1_2.isNull(v7_1)) {
                    v25 = v1_2.getString(v7_1);
                } else {
                    v25 = 0;
                }
                int v4_6;
                com.yunke.module_db.bean.ScriptRecordDbBean v3_0 = new com.yunke.module_db.bean.ScriptRecordDbBean(v19_1, v21, v23, v24, v25, v1_2.getLong(v8_1));
                int v18_0 = v4_9;
                int v19_0 = v5_3;
                v3_0.setId(v1_2.getLong(v9_1));
                v3_0.setCallType(v1_2.getInt(v10_1));
                v3_0.setDataSource(v1_2.getInt(v11_1));
                v3_0.setDuration(v1_2.getInt(v12_1));
                v3_0.setStatus(v1_2.getInt(v13_1));
                if (!v1_2.isNull(v14_1)) {
                    v4_6 = v1_2.getString(v14_1);
                } else {
                    v4_6 = 0;
                }
                int v5_1;
                v3_0.setRemark(v4_6);
                v3_0.setPosition(v1_2.getInt(v15_1));
                int v4_8 = v17;
                if (!v1_2.isNull(v4_8)) {
                    v5_1 = v1_2.getString(v4_8);
                } else {
                    v5_1 = 0;
                }
                v3_0.setClonePath(v5_1);
                int v5_2 = v29_2;
                int v29_1 = v0_4;
                v3_0.setCloneDuration(v1_2.getInt(v5_2));
                v2_5.add(v3_0);
                v0_4 = v29_1;
                v17 = v4_8;
                v29_2 = v5_2;
                v4_9 = v18_0;
                v5_3 = v19_0;
            }
            v1_2.close();
            v16.release();
            return v2_5;
        } catch (Throwable v0_2) {
            v16 = v2_1;
        }
    }

    public java.util.List queryById(long p28)
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_record where _id = ?", 1);
        v1_1.bindLong(1, p28);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "script_id");
            int v4_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "server_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "type");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_type");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "data_source");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "duration");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "remark");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "position");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v28_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "clone_duration");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "clone_path");
                java.util.ArrayList v1_5 = new java.util.ArrayList(v2_1.getCount());
            } catch (Throwable v0_1) {
                v2_1.close();
                v16.release();
                throw v0_1;
            }
            while (v2_1.moveToNext()) {
                String v23;
                int v18_1 = v2_1.getLong(v0_4);
                long v20 = v2_1.getLong(v4_9);
                int v22 = v2_1.getInt(v5_3);
                if (!v2_1.isNull(v6_1)) {
                    v23 = v2_1.getString(v6_1);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v2_1.isNull(v7_1)) {
                    v24 = v2_1.getString(v7_1);
                } else {
                    v24 = 0;
                }
                int v4_6;
                com.yunke.module_db.bean.ScriptRecordDbBean v3_10 = new com.yunke.module_db.bean.ScriptRecordDbBean(v18_1, v20, v22, v23, v24, v2_1.getLong(v8_1));
                int v17_2 = v4_9;
                int v18_0 = v5_3;
                v3_10.setId(v2_1.getLong(v9_1));
                v3_10.setCallType(v2_1.getInt(v10_1));
                v3_10.setDataSource(v2_1.getInt(v11_1));
                v3_10.setDuration(v2_1.getInt(v12_1));
                v3_10.setStatus(v2_1.getInt(v13_1));
                if (!v2_1.isNull(v14_1)) {
                    v4_6 = v2_1.getString(v14_1);
                } else {
                    v4_6 = 0;
                }
                int v5_1;
                v3_10.setRemark(v4_6);
                v3_10.setPosition(v2_1.getInt(v15_1));
                int v4_8 = v29;
                if (!v2_1.isNull(v4_8)) {
                    v5_1 = v2_1.getString(v4_8);
                } else {
                    v5_1 = 0;
                }
                v3_10.setClonePath(v5_1);
                int v5_2 = v28_2;
                int v28_1 = v0_4;
                v3_10.setCloneDuration(v2_1.getInt(v5_2));
                v1_5.add(v3_10);
                v0_4 = v28_1;
                v29 = v4_8;
                v28_2 = v5_2;
                v4_9 = v17_2;
                v5_3 = v18_0;
            }
            v2_1.close();
            v16.release();
            return v1_5;
        } catch (Throwable v0_1) {
            v16 = v1_1;
        }
    }

    public java.util.List queryByScript(long p28)
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_record where script_id = ? order by position,create_time desc", 1);
        v1_1.bindLong(1, p28);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "script_id");
            int v4_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "server_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "type");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_type");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "data_source");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "duration");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "status");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "remark");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "position");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v28_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "clone_duration");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "clone_path");
                java.util.ArrayList v1_5 = new java.util.ArrayList(v2_1.getCount());
            } catch (Throwable v0_1) {
                v2_1.close();
                v16.release();
                throw v0_1;
            }
            while (v2_1.moveToNext()) {
                String v23;
                int v18_1 = v2_1.getLong(v0_4);
                long v20 = v2_1.getLong(v4_9);
                int v22 = v2_1.getInt(v5_3);
                if (!v2_1.isNull(v6_1)) {
                    v23 = v2_1.getString(v6_1);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v2_1.isNull(v7_1)) {
                    v24 = v2_1.getString(v7_1);
                } else {
                    v24 = 0;
                }
                int v4_6;
                com.yunke.module_db.bean.ScriptRecordDbBean v3_10 = new com.yunke.module_db.bean.ScriptRecordDbBean(v18_1, v20, v22, v23, v24, v2_1.getLong(v8_1));
                int v17_2 = v4_9;
                int v18_0 = v5_3;
                v3_10.setId(v2_1.getLong(v9_1));
                v3_10.setCallType(v2_1.getInt(v10_1));
                v3_10.setDataSource(v2_1.getInt(v11_1));
                v3_10.setDuration(v2_1.getInt(v12_1));
                v3_10.setStatus(v2_1.getInt(v13_1));
                if (!v2_1.isNull(v14_1)) {
                    v4_6 = v2_1.getString(v14_1);
                } else {
                    v4_6 = 0;
                }
                int v5_1;
                v3_10.setRemark(v4_6);
                v3_10.setPosition(v2_1.getInt(v15_1));
                int v4_8 = v29;
                if (!v2_1.isNull(v4_8)) {
                    v5_1 = v2_1.getString(v4_8);
                } else {
                    v5_1 = 0;
                }
                v3_10.setClonePath(v5_1);
                int v5_2 = v28_2;
                int v28_1 = v0_4;
                v3_10.setCloneDuration(v2_1.getInt(v5_2));
                v1_5.add(v3_10);
                v0_4 = v28_1;
                v29 = v4_8;
                v28_2 = v5_2;
                v4_9 = v17_2;
                v5_3 = v18_0;
            }
            v2_1.close();
            v16.release();
            return v1_5;
        } catch (Throwable v0_1) {
            v16 = v1_1;
        }
    }

    public java.util.List queryPathIsNull()
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM script_record where path =\'\' order by position,create_time desc", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "script_id");
            int v4_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "server_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "type");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "path");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "text_content");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "create_time");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "_id");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "call_type");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "data_source");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "duration");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "status");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "remark");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "position");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "clone_duration");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "clone_path");
                java.util.ArrayList v1_5 = new java.util.ArrayList(v2_0.getCount());
            } catch (Throwable v0_3) {
                v2_0.close();
                v16.release();
                throw v0_3;
            }
            while (v2_0.moveToNext()) {
                String v25;
                int v20_0 = v2_0.getLong(v0_2);
                long v22 = v2_0.getLong(v4_9);
                int v24 = v2_0.getInt(v5_3);
                if (!v2_0.isNull(v6_1)) {
                    v25 = v2_0.getString(v6_1);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v2_0.isNull(v7_1)) {
                    v26 = v2_0.getString(v7_1);
                } else {
                    v26 = 0;
                }
                int v4_5;
                com.yunke.module_db.bean.ScriptRecordDbBean v3_10 = new com.yunke.module_db.bean.ScriptRecordDbBean(v20_0, v22, v24, v25, v26, v2_0.getLong(v8_1));
                int v19_2 = v4_9;
                int v20_1 = v5_3;
                v3_10.setId(v2_0.getLong(v9_1));
                v3_10.setCallType(v2_0.getInt(v10_1));
                v3_10.setDataSource(v2_0.getInt(v11_1));
                v3_10.setDuration(v2_0.getInt(v12_1));
                v3_10.setStatus(v2_0.getInt(v13_1));
                if (!v2_0.isNull(v14_1)) {
                    v4_5 = v2_0.getString(v14_1);
                } else {
                    v4_5 = 0;
                }
                int v5_1;
                v3_10.setRemark(v4_5);
                v3_10.setPosition(v2_0.getInt(v15_1));
                int v4_7 = v18;
                if (!v2_0.isNull(v4_7)) {
                    v5_1 = v2_0.getString(v4_7);
                } else {
                    v5_1 = 0;
                }
                v3_10.setClonePath(v5_1);
                int v5_2 = v17_1;
                int v17_0 = v0_2;
                v3_10.setCloneDuration(v2_0.getInt(v5_2));
                v1_5.add(v3_10);
                v18 = v4_7;
                v0_2 = v17_0;
                v4_9 = v19_2;
                v17_1 = v5_2;
                v5_3 = v20_1;
            }
            v2_0.close();
            v16.release();
            return v1_5;
        } catch (Throwable v0_3) {
            v16 = v1_1;
        }
    }

    public int update(long p3, long p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdate_2.acquire();
        v0_2.bindLong(1, p5);
        v0_2.bindLong(2, p3);
        this.__db.beginTransaction();
        try {
            Throwable v3_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdate_2;
            v2_1.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdate_2.release(v0_2);
            throw v3_2;
        }
    }

    public int update(long p4, String p6, int p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdate.acquire();
        if (p6 != 0) {
            v0_2.bindString(1, p6);
        } else {
            v0_2.bindNull(1);
        }
        v0_2.bindLong(2, ((long) p7));
        v0_2.bindLong(3, p4);
        this.__db.beginTransaction();
        try {
            Throwable v4_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v3_1 = this.__preparedStmtOfUpdate;
            v3_1.release(v0_2);
            return v4_2;
        } catch (Throwable v4_3) {
            v3_1.__db.endTransaction();
            v3_1.__preparedStmtOfUpdate.release(v0_2);
            throw v4_3;
        }
    }

    public int update(long p3, String p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdate_1.acquire();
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
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdate_1;
            v2_1.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdate_1.release(v0_2);
            throw v3_3;
        }
    }

    public int updateClonePath(long p4, String p6, int p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateClonePath.acquire();
        if (p6 != 0) {
            v0_2.bindString(1, p6);
        } else {
            v0_2.bindNull(1);
        }
        v0_2.bindLong(2, ((long) p7));
        v0_2.bindLong(3, p4);
        this.__db.beginTransaction();
        try {
            Throwable v4_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v3_1 = this.__preparedStmtOfUpdateClonePath;
            v3_1.release(v0_2);
            return v4_2;
        } catch (Throwable v4_3) {
            v3_1.__db.endTransaction();
            v3_1.__preparedStmtOfUpdateClonePath.release(v0_2);
            throw v4_3;
        }
    }

    public int updatePath(long p3, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdatePath.acquire();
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
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdatePath;
            v2_1.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdatePath.release(v0_2);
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
}
