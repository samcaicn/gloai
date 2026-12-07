package com.yunke.repository.db.dao;
public final class InputAddPersonDao_Impl implements com.yunke.repository.db.dao.InputAddPersonDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfInputAddPersonModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfInputAddPersonQueryState;

    public InputAddPersonDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfInputAddPersonModel = new com.yunke.repository.db.dao.InputAddPersonDao_Impl$1(this, p2);
        this.__preparedStmtOfInputAddPersonQueryState = new com.yunke.repository.db.dao.InputAddPersonDao_Impl$2(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.InputAddPersonDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void inputAddPersonInsert(com.yunke.repository.db.table.InputAddPersonModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfInputAddPersonModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public void inputAddPersonInsertAll(java.util.List p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfInputAddPersonModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public java.util.List inputAddPersonQueryAddedState(String p9, int p10, int p11)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from input_add_person_tab where  userId=? and state!=0 order by createTime desc  limit ? offset ? ", 3);
        if (p9 != null) {
            v0_1.bindString(1, p9);
        } else {
            v0_1.bindNull(1);
        }
        v0_1.bindLong(2, ((long) p10));
        v0_1.bindLong(3, ((long) p11));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v9_4 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            Throwable v10_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "userId");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "friendKey");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "createTime");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "state");
            java.util.ArrayList v4_1 = new java.util.ArrayList(v9_4.getCount());
        } catch (Throwable v10_4) {
            v9_4.close();
            v0_1.release();
            throw v10_4;
        }
        while (v9_4.moveToNext()) {
            int v6_1;
            com.yunke.repository.db.table.InputAddPersonModel v5_3 = new com.yunke.repository.db.table.InputAddPersonModel();
            if (!v9_4.isNull(v10_3)) {
                v6_1 = v9_4.getString(v10_3);
            } else {
                v6_1 = 0;
            }
            int v6_3;
            v5_3.setUserId(v6_1);
            if (!v9_4.isNull(v1_2)) {
                v6_3 = v9_4.getString(v1_2);
            } else {
                v6_3 = 0;
            }
            int v6_6;
            v5_3.setFriendKey(v6_3);
            if (!v9_4.isNull(v2_1)) {
                v6_6 = Long.valueOf(v9_4.getLong(v2_1));
            } else {
                v6_6 = 0;
            }
            v5_3.setCreateTime(this.__dataConverters.fromTimestamp(v6_6));
            v5_3.setState(v9_4.getInt(v3_1));
            v4_1.add(v5_3);
        }
        v9_4.close();
        v0_1.release();
        return v4_1;
    }

    public int inputAddPersonQueryDelete(String p3, java.util.List p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_3 = androidx.room.util.StringUtil.newStringBuilder();
        v0_3.append("delete from input_add_person_tab where userId=");
        v0_3.append("?");
        v0_3.append(" and friendKey in (");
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

    public com.yunke.repository.db.table.InputAddPersonModel inputAddPersonQueryFriend(String p8, String p9)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from input_add_person_tab where  userId=? and friendKey=?", 2);
        if (p8 != null) {
            v0_1.bindString(1, p8);
        } else {
            v0_1.bindNull(1);
        }
        if (p9 != 0) {
            v0_1.bindString(2, p9);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.InputAddPersonModel v1_1 = 0;
        android.database.Cursor v8_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            int v9_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_3, "userId");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_3, "friendKey");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_3, "createTime");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_3, "state");
        } catch (int v9_8) {
            v8_3.close();
            v0_1.release();
            throw v9_8;
        }
        if (v8_3.moveToFirst()) {
            int v9_4;
            com.yunke.repository.db.table.InputAddPersonModel v5_2 = new com.yunke.repository.db.table.InputAddPersonModel();
            if (!v8_3.isNull(v9_3)) {
                v9_4 = v8_3.getString(v9_3);
            } else {
                v9_4 = 0;
            }
            int v9_6;
            v5_2.setUserId(v9_4);
            if (!v8_3.isNull(v2_1)) {
                v9_6 = v8_3.getString(v2_1);
            } else {
                v9_6 = 0;
            }
            v5_2.setFriendKey(v9_6);
            if (!v8_3.isNull(v3_1)) {
                v1_1 = Long.valueOf(v8_3.getLong(v3_1));
            } else {
            }
            v5_2.setCreateTime(this.__dataConverters.fromTimestamp(v1_1));
            v5_2.setState(v8_3.getInt(v4_1));
            v1_1 = v5_2;
        }
        v8_3.close();
        v0_1.release();
        return v1_1;
    }

    public java.util.List inputAddPersonQueryFriendAll(String p11)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from input_add_person_tab where  userId=?", 1);
        if (p11 != null) {
            v0_1.bindString(1, p11);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v11_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            Throwable v1_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_1, "userId");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_1, "friendKey");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_1, "createTime");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_1, "state");
            java.util.ArrayList v6_1 = new java.util.ArrayList(v11_1.getCount());
        } catch (Throwable v1_4) {
            v11_1.close();
            v0_1.release();
            throw v1_4;
        }
        while (v11_1.moveToNext()) {
            int v8_1;
            com.yunke.repository.db.table.InputAddPersonModel v7_3 = new com.yunke.repository.db.table.InputAddPersonModel();
            if (!v11_1.isNull(v1_3)) {
                v8_1 = v11_1.getString(v1_3);
            } else {
                v8_1 = 0;
            }
            int v8_3;
            v7_3.setUserId(v8_1);
            if (!v11_1.isNull(v3_1)) {
                v8_3 = v11_1.getString(v3_1);
            } else {
                v8_3 = 0;
            }
            int v8_6;
            v7_3.setFriendKey(v8_3);
            if (!v11_1.isNull(v4_1)) {
                v8_6 = Long.valueOf(v11_1.getLong(v4_1));
            } else {
                v8_6 = 0;
            }
            v7_3.setCreateTime(this.__dataConverters.fromTimestamp(v8_6));
            v7_3.setState(v11_1.getInt(v5_1));
            v6_1.add(v7_3);
        }
        v11_1.close();
        v0_1.release();
        return v6_1;
    }

    public java.util.List inputAddPersonQueryNotAddedState(String p9, int p10, int p11)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from input_add_person_tab where  userId=? and state=0  order by createTime desc  limit ? offset ? ", 3);
        if (p9 != null) {
            v0_1.bindString(1, p9);
        } else {
            v0_1.bindNull(1);
        }
        v0_1.bindLong(2, ((long) p10));
        v0_1.bindLong(3, ((long) p11));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v9_4 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            Throwable v10_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "userId");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "friendKey");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "createTime");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_4, "state");
            java.util.ArrayList v4_1 = new java.util.ArrayList(v9_4.getCount());
        } catch (Throwable v10_4) {
            v9_4.close();
            v0_1.release();
            throw v10_4;
        }
        while (v9_4.moveToNext()) {
            int v6_1;
            com.yunke.repository.db.table.InputAddPersonModel v5_3 = new com.yunke.repository.db.table.InputAddPersonModel();
            if (!v9_4.isNull(v10_3)) {
                v6_1 = v9_4.getString(v10_3);
            } else {
                v6_1 = 0;
            }
            int v6_3;
            v5_3.setUserId(v6_1);
            if (!v9_4.isNull(v1_2)) {
                v6_3 = v9_4.getString(v1_2);
            } else {
                v6_3 = 0;
            }
            int v6_6;
            v5_3.setFriendKey(v6_3);
            if (!v9_4.isNull(v2_1)) {
                v6_6 = Long.valueOf(v9_4.getLong(v2_1));
            } else {
                v6_6 = 0;
            }
            v5_3.setCreateTime(this.__dataConverters.fromTimestamp(v6_6));
            v5_3.setState(v9_4.getInt(v3_1));
            v4_1.add(v5_3);
        }
        v9_4.close();
        v0_1.release();
        return v4_1;
    }

    public int inputAddPersonQueryState(int p5, java.util.Date p6, String p7, String p8)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfInputAddPersonQueryState.acquire();
        v0_2.bindLong(1, ((long) p5));
        Throwable v5_1 = this.__dataConverters.dateToTimestamp(p6);
        if (v5_1 != null) {
            v0_2.bindLong(2, v5_1.longValue());
        } else {
            v0_2.bindNull(2);
        }
        if (p7 != null) {
            v0_2.bindString(3, p7);
        } else {
            v0_2.bindNull(3);
        }
        if (p8 != null) {
            v0_2.bindString(4, p8);
        } else {
            v0_2.bindNull(4);
        }
        this.__db.beginTransaction();
        try {
            Throwable v5_5 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfInputAddPersonQueryState.release(v0_2);
            return v5_5;
        } catch (Throwable v5_6) {
            this.__db.endTransaction();
            this.__preparedStmtOfInputAddPersonQueryState.release(v0_2);
            throw v5_6;
        }
    }
}
