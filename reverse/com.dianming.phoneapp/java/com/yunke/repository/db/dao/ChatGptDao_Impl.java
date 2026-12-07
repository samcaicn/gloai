package com.yunke.repository.db.dao;
public final class ChatGptDao_Impl implements com.yunke.repository.db.dao.ChatGptDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfChatGptModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfChatGptUpdate;

    public ChatGptDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfChatGptModel = new com.yunke.repository.db.dao.ChatGptDao_Impl$1(this, p2);
        this.__preparedStmtOfChatGptUpdate = new com.yunke.repository.db.dao.ChatGptDao_Impl$2(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.ChatGptDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void chatGptInsert(com.yunke.repository.db.table.ChatGptModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfChatGptModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public java.util.List chatGptQueryData(String p11, int p12, int p13)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from chat_gpt_table where userId=? order by id desc limit ? offset ? ", 3);
        if (p11 != null) {
            v0_1.bindString(1, p11);
        } else {
            v0_1.bindNull(1);
        }
        v0_1.bindLong(2, ((long) p12));
        v0_1.bindLong(3, ((long) p13));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v11_4 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            Throwable v12_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "id");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "message");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "userId");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "type");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "createTime");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v11_4, "key");
            java.util.ArrayList v6_1 = new java.util.ArrayList(v11_4.getCount());
        } catch (Throwable v12_4) {
            v11_4.close();
            v0_1.release();
            throw v12_4;
        }
        while (v11_4.moveToNext()) {
            String v8_2;
            com.yunke.repository.db.table.ChatGptModel v7_3 = new com.yunke.repository.db.table.ChatGptModel();
            if (!v11_4.isNull(v12_3)) {
                v8_2 = Integer.valueOf(v11_4.getInt(v12_3));
            } else {
                v8_2 = 0;
            }
            String v8_4;
            v7_3.setId(v8_2);
            if (!v11_4.isNull(v1_2)) {
                v8_4 = v11_4.getString(v1_2);
            } else {
                v8_4 = 0;
            }
            String v8_6;
            v7_3.setMessage(v8_4);
            if (!v11_4.isNull(v2_1)) {
                v8_6 = v11_4.getString(v2_1);
            } else {
                v8_6 = 0;
            }
            String v8_10;
            v7_3.setUserId(v8_6);
            v7_3.setType(v11_4.getInt(v3_1));
            if (!v11_4.isNull(v4_1)) {
                v8_10 = Long.valueOf(v11_4.getLong(v4_1));
            } else {
                v8_10 = 0;
            }
            String v8_13;
            v7_3.setCreateTime(this.__dataConverters.fromTimestamp(v8_10));
            if (!v11_4.isNull(v5_1)) {
                v8_13 = v11_4.getString(v5_1);
            } else {
                v8_13 = 0;
            }
            v7_3.setKey(v8_13);
            v6_1.add(v7_3);
        }
        v11_4.close();
        v0_1.release();
        return v6_1;
    }

    public com.yunke.repository.db.table.ChatGptModel chatGptQueryKey(String p10, String p11)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from chat_gpt_table where userId=? and `key`=?", 2);
        if (p10 != null) {
            v0_1.bindString(1, p10);
        } else {
            v0_1.bindNull(1);
        }
        if (p11) {
            v0_1.bindString(2, p11);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.ChatGptModel v1_1 = 0;
        android.database.Cursor v10_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            boolean v11_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "id");
            com.yunke.repository.db.DataConverters v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "message");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "userId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "type");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "createTime");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "key");
        } catch (boolean v11_15) {
            v10_3.close();
            v0_1.release();
            throw v11_15;
        }
        if (v10_3.moveToFirst()) {
            boolean v11_5;
            com.yunke.repository.db.table.ChatGptModel v7_2 = new com.yunke.repository.db.table.ChatGptModel();
            if (!v10_3.isNull(v11_3)) {
                v11_5 = Integer.valueOf(v10_3.getInt(v11_3));
            } else {
                v11_5 = 0;
            }
            boolean v11_7;
            v7_2.setId(v11_5);
            if (!v10_3.isNull(v2_1)) {
                v11_7 = v10_3.getString(v2_1);
            } else {
                v11_7 = 0;
            }
            boolean v11_9;
            v7_2.setMessage(v11_7);
            if (!v10_3.isNull(v3_1)) {
                v11_9 = v10_3.getString(v3_1);
            } else {
                v11_9 = 0;
            }
            boolean v11_12;
            v7_2.setUserId(v11_9);
            v7_2.setType(v10_3.getInt(v4_1));
            if (!v10_3.isNull(v5_1)) {
                v11_12 = Long.valueOf(v10_3.getLong(v5_1));
            } else {
                v11_12 = 0;
            }
            v7_2.setCreateTime(this.__dataConverters.fromTimestamp(v11_12));
            if (!v10_3.isNull(v6_1)) {
                v1_1 = v10_3.getString(v6_1);
            } else {
            }
            v7_2.setKey(v1_1);
            v1_1 = v7_2;
        }
        v10_3.close();
        v0_1.release();
        return v1_1;
    }

    public void chatGptUpdate(String p3, String p4, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfChatGptUpdate.acquire();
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
        if (p5 != null) {
            v0_2.bindString(3, p5);
        } else {
            v0_2.bindNull(3);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfChatGptUpdate.release(v0_2);
            return;
        } catch (Throwable v3_6) {
            this.__db.endTransaction();
            this.__preparedStmtOfChatGptUpdate.release(v0_2);
            throw v3_6;
        }
    }
}
