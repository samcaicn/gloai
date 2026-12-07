package com.yunke.repository.db.dao;
public final class ScriptLibraryDao_Impl implements com.yunke.repository.db.dao.ScriptLibraryDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfScriptLibraryContentModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfScriptLibraryGroupModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfScriptLibraryKeysModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAllContentsByUserId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAllGroupsByUserId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAllKeysByUserId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteContent;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteGroup;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteKeys;

    public ScriptLibraryDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfScriptLibraryGroupModel = new com.yunke.repository.db.dao.ScriptLibraryDao_Impl$1(this, p2);
        this.__insertionAdapterOfScriptLibraryContentModel = new com.yunke.repository.db.dao.ScriptLibraryDao_Impl$2(this, p2);
        this.__insertionAdapterOfScriptLibraryKeysModel = new com.yunke.repository.db.dao.ScriptLibraryDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteGroup = new com.yunke.repository.db.dao.ScriptLibraryDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteContent = new com.yunke.repository.db.dao.ScriptLibraryDao_Impl$5(this, p2);
        this.__preparedStmtOfDeleteKeys = new com.yunke.repository.db.dao.ScriptLibraryDao_Impl$6(this, p2);
        this.__preparedStmtOfDeleteAllGroupsByUserId = new com.yunke.repository.db.dao.ScriptLibraryDao_Impl$7(this, p2);
        this.__preparedStmtOfDeleteAllContentsByUserId = new com.yunke.repository.db.dao.ScriptLibraryDao_Impl$8(this, p2);
        this.__preparedStmtOfDeleteAllKeysByUserId = new com.yunke.repository.db.dao.ScriptLibraryDao_Impl$9(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.ScriptLibraryDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void batchUpdateScriptLibrary(java.util.List p2, java.util.List p3, java.util.List p4, String p5)
    {
        this.__db.beginTransaction();
        try {
            com.yunke.repository.db.dao.ScriptLibraryDao$DefaultImpls.batchUpdateScriptLibrary(this, p2, p3, p4, p5);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_3) {
            this.__db.endTransaction();
            throw v2_3;
        }
    }

    public int deleteAllContentsByUserId(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteAllContentsByUserId.acquire();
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
            this.__preparedStmtOfDeleteAllContentsByUserId.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAllContentsByUserId.release(v0_2);
            throw v3_2;
        }
    }

    public int deleteAllGroupsByUserId(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteAllGroupsByUserId.acquire();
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
            this.__preparedStmtOfDeleteAllGroupsByUserId.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAllGroupsByUserId.release(v0_2);
            throw v3_2;
        }
    }

    public int deleteAllKeysByUserId(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteAllKeysByUserId.acquire();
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
            this.__preparedStmtOfDeleteAllKeysByUserId.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAllKeysByUserId.release(v0_2);
            throw v3_2;
        }
    }

    public kotlin.Triple deleteAllUserData(String p2)
    {
        this.__db.beginTransaction();
        try {
            Throwable v2_1 = com.yunke.repository.db.dao.ScriptLibraryDao$DefaultImpls.deleteAllUserData(this, p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v2_1;
        } catch (Throwable v2_2) {
            this.__db.endTransaction();
            throw v2_2;
        }
    }

    public int deleteContent(String p3, String p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteContent.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteContent.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteContent.release(v0_2);
            throw v3_3;
        }
    }

    public int deleteContentsByGroupIds(String p3, java.util.List p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_3 = androidx.room.util.StringUtil.newStringBuilder();
        v0_3.append("delete from script_library_content where userId=");
        v0_3.append("?");
        v0_3.append(" and groupId IN (");
        androidx.room.util.StringUtil.appendPlaceholders(v0_3, p4.size());
        v0_3.append(")");
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__db.compileStatement(v0_3.toString());
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        Throwable v3_1 = p4.iterator();
        androidx.room.RoomDatabase v4_1 = 2;
        while (v3_1.hasNext()) {
            String v1_7 = ((String) v3_1.next());
            if (v1_7 != null) {
                v0_2.bindString(v4_1, v1_7);
            } else {
                v0_2.bindNull(v4_1);
            }
            v4_1++;
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_3 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v3_3;
        } catch (Throwable v3_4) {
            this.__db.endTransaction();
            throw v3_4;
        }
    }

    public int deleteGroup(String p3, String p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteGroup.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteGroup.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteGroup.release(v0_2);
            throw v3_3;
        }
    }

    public int deleteKeys(String p3, String p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteKeys.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteKeys.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteKeys.release(v0_2);
            throw v3_3;
        }
    }

    public int deleteKeysByGroupIds(String p3, java.util.List p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_3 = androidx.room.util.StringUtil.newStringBuilder();
        v0_3.append("delete from script_library_keys where userId=");
        v0_3.append("?");
        v0_3.append(" and groupId IN (");
        androidx.room.util.StringUtil.appendPlaceholders(v0_3, p4.size());
        v0_3.append(")");
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__db.compileStatement(v0_3.toString());
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        Throwable v3_1 = p4.iterator();
        androidx.room.RoomDatabase v4_1 = 2;
        while (v3_1.hasNext()) {
            String v1_7 = ((String) v3_1.next());
            if (v1_7 != null) {
                v0_2.bindString(v4_1, v1_7);
            } else {
                v0_2.bindNull(v4_1);
            }
            v4_1++;
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_3 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v3_3;
        } catch (Throwable v3_4) {
            this.__db.endTransaction();
            throw v3_4;
        }
    }

    public java.util.List getGroupDetailsByContentOrKey(String p8, String p9, int p10, int p11)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT g.id AS groupId, k.`key` AS `key`, c.content AS content\n    FROM script_library_group g\n    LEFT JOIN script_library_keys k ON g.id = k.groupId\n    LEFT JOIN script_library_content c ON g.id = c.groupId\n    WHERE\n        ((k.`key` LIKE \'%\' || ? || \'%\' OR\n         k.`key` = ? OR\n         ? LIKE \'%\' || k.`key` || \'%\')\n        OR\n        (c.content LIKE \'%\' || ? || \'%\' OR\n         c.content = ?))\n        AND g.userId = ?\n    LIMIT ? OFFSET ?\n    ", 8);
        if (p9 != null) {
            v0_1.bindString(1, p9);
        } else {
            v0_1.bindNull(1);
        }
        if (p9 != null) {
            v0_1.bindString(2, p9);
        } else {
            v0_1.bindNull(2);
        }
        if (p9 != null) {
            v0_1.bindString(3, p9);
        } else {
            v0_1.bindNull(3);
        }
        if (p9 != null) {
            v0_1.bindString(4, p9);
        } else {
            v0_1.bindNull(4);
        }
        if (p9 != null) {
            v0_1.bindString(5, p9);
        } else {
            v0_1.bindNull(5);
        }
        if (p8 != null) {
            v0_1.bindString(6, p8);
        } else {
            v0_1.bindNull(6);
        }
        v0_1.bindLong(7, ((long) p10));
        v0_1.bindLong(8, ((long) p11));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v8_5 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v11_2 = new java.util.ArrayList(v8_5.getCount());
        } catch (Throwable v9_4) {
            v8_5.close();
            v0_1.release();
            throw v9_4;
        }
        while (v8_5.moveToNext()) {
            String v1_4;
            if (!v8_5.isNull(0)) {
                v1_4 = v8_5.getString(0);
            } else {
                v1_4 = 0;
            }
            String v4_4;
            if (!v8_5.isNull(1)) {
                v4_4 = v8_5.getString(1);
            } else {
                v4_4 = 0;
            }
            String v5_1;
            if (!v8_5.isNull(2)) {
                v5_1 = v8_5.getString(2);
            } else {
                v5_1 = 0;
            }
            v11_2.add(new com.yunke.repository.entity.ScriptLibraryRawResult(v1_4, v4_4, v5_1));
        }
        v8_5.close();
        v0_1.release();
        return v11_2;
    }

    public int getScriptLibraryCount(String p4)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select count(*) from script_library_group where userId=?", 1);
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        int v2 = 0;
        android.database.Cursor v4_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v4_1.moveToFirst()) {
                v2 = v4_1.getInt(0);
            }
        } catch (Throwable v1_3) {
            v4_1.close();
            v0_1.release();
            throw v1_3;
        }
        v4_1.close();
        v0_1.release();
        return v2;
    }

    public com.yunke.repository.db.table.ScriptLibraryGroupModel getScriptLibraryGroup(String p13, String p14)
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("select * from script_library_group where userId=? and id=?", 2);
        if (p13 != null) {
            v2.bindString(1, p13);
        } else {
            v2.bindNull(1);
        }
        if (p14 != null) {
            v2.bindString(2, p14);
        } else {
            v2.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.ScriptLibraryGroupModel v0_1 = 0;
        android.database.Cursor v13_3 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            com.yunke.repository.db.DataConverters v14_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "id");
            com.yunke.repository.db.DataConverters v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "userId");
            long v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "name");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "createTime");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "updateTime");
        } catch (com.yunke.repository.db.table.ScriptLibraryGroupModel v0_4) {
            com.yunke.repository.db.DataConverters v14_12 = v0_4;
            v13_3.close();
            v2.release();
            throw v14_12;
        }
        if (v13_3.moveToFirst()) {
            String v7;
            if (!v13_3.isNull(v14_3)) {
                v7 = v13_3.getString(v14_3);
            } else {
                v7 = 0;
            }
            String v8;
            if (!v13_3.isNull(v1_2)) {
                v8 = v13_3.getString(v1_2);
            } else {
                v8 = 0;
            }
            String v9;
            if (!v13_3.isNull(v3_1)) {
                v9 = v13_3.getString(v3_1);
            } else {
                v9 = 0;
            }
            com.yunke.repository.db.DataConverters v14_10;
            if (!v13_3.isNull(v4_1)) {
                v14_10 = Long.valueOf(v13_3.getLong(v4_1));
            } else {
                v14_10 = 0;
            }
            java.util.Date v10 = this.__dataConverters.fromTimestamp(v14_10);
            if (!v13_3.isNull(v5_1)) {
                v0_1 = Long.valueOf(v13_3.getLong(v5_1));
            } else {
            }
            v0_1 = new com.yunke.repository.db.table.ScriptLibraryGroupModel(v7, v8, v9, v10, this.__dataConverters.fromTimestamp(v0_1));
        }
        v13_3.close();
        v2.release();
        return v0_1;
    }

    public void insertContents(java.util.List p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfScriptLibraryContentModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public void insertGroup(com.yunke.repository.db.table.ScriptLibraryGroupModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfScriptLibraryGroupModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public void insertGroups(java.util.List p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfScriptLibraryGroupModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public void insertKeys(java.util.List p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfScriptLibraryKeysModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
