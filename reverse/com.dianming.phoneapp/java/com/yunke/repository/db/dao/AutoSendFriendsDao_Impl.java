package com.yunke.repository.db.dao;
public final class AutoSendFriendsDao_Impl implements com.yunke.repository.db.dao.AutoSendFriendsDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfAutoSendFriendsModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAutoSendFriendsUpdateFriend;

    public AutoSendFriendsDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfAutoSendFriendsModel = new com.yunke.repository.db.dao.AutoSendFriendsDao_Impl$1(this, p2);
        this.__preparedStmtOfAutoSendFriendsUpdateFriend = new com.yunke.repository.db.dao.AutoSendFriendsDao_Impl$2(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.AutoSendFriendsDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long autoSendFriendsInsert(com.yunke.repository.db.table.AutoSendFriendsModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfAutoSendFriendsModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public com.yunke.repository.db.table.AutoSendFriendsModel autoSendFriendsQueryFriend(String p7, String p8)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from auto_send_friends_table where userid=? and friendName=?", 2);
        if (p7 != null) {
            v0_1.bindString(1, p7);
        } else {
            v0_1.bindNull(1);
        }
        if (p8 != null) {
            v0_1.bindString(2, p8);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.AutoSendFriendsModel v1_1 = 0;
        android.database.Cursor v7_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.Date v8_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v7_3, "id");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v7_3, "userId");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v7_3, "friendName");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v7_3, "sendDate");
        } catch (java.util.Date v8_10) {
            v7_3.close();
            v0_1.release();
            throw v8_10;
        }
        if (v7_3.moveToFirst()) {
            java.util.Date v8_6;
            com.yunke.repository.db.table.AutoSendFriendsModel v5_2 = new com.yunke.repository.db.table.AutoSendFriendsModel();
            v5_2.setId(v7_3.getInt(v8_3));
            if (!v7_3.isNull(v2_1)) {
                v8_6 = v7_3.getString(v2_1);
            } else {
                v8_6 = 0;
            }
            java.util.Date v8_8;
            v5_2.setUserId(v8_6);
            if (!v7_3.isNull(v3_1)) {
                v8_8 = v7_3.getString(v3_1);
            } else {
                v8_8 = 0;
            }
            v5_2.setFriendName(v8_8);
            if (!v7_3.isNull(v4_1)) {
                v1_1 = Long.valueOf(v7_3.getLong(v4_1));
            } else {
            }
            v5_2.setSendDate(this.__dataConverters.fromTimestamp(v1_1));
            v1_1 = v5_2;
        }
        v7_3.close();
        v0_1.release();
        return v1_1;
    }

    public int autoSendFriendsUpdateFriend(String p5, java.util.Date p6, String p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAutoSendFriendsUpdateFriend.acquire();
        androidx.room.SharedSQLiteStatement v6_7 = this.__dataConverters.dateToTimestamp(p6);
        if (v6_7 != null) {
            v0_2.bindLong(1, v6_7.longValue());
        } else {
            v0_2.bindNull(1);
        }
        if (p5 != null) {
            v0_2.bindString(2, p5);
        } else {
            v0_2.bindNull(2);
        }
        if (p7 != null) {
            v0_2.bindString(3, p7);
        } else {
            v0_2.bindNull(3);
        }
        this.__db.beginTransaction();
        try {
            Throwable v5_3 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAutoSendFriendsUpdateFriend.release(v0_2);
            return v5_3;
        } catch (Throwable v5_4) {
            this.__db.endTransaction();
            this.__preparedStmtOfAutoSendFriendsUpdateFriend.release(v0_2);
            throw v5_4;
        }
    }
}
