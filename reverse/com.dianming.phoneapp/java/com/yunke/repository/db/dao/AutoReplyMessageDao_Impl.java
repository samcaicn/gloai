package com.yunke.repository.db.dao;
public final class AutoReplyMessageDao_Impl implements com.yunke.repository.db.dao.AutoReplyMessageDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfAutoReplyMessageModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAutoReplyMessageDelete;

    public AutoReplyMessageDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfAutoReplyMessageModel = new com.yunke.repository.db.dao.AutoReplyMessageDao_Impl$1(this, p2);
        this.__preparedStmtOfAutoReplyMessageDelete = new com.yunke.repository.db.dao.AutoReplyMessageDao_Impl$2(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.AutoReplyMessageDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long autoReplyGroupInsert(com.yunke.repository.db.table.AutoReplyMessageModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfAutoReplyMessageModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public java.util.List autoReplyGroupQueryMessages(int p6, String p7)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select message from auto_reply_message_table  where groupId=? and userId=?", 2);
        v0_1.bindLong(1, ((long) p6));
        if (p7 != null) {
            v0_1.bindString(2, p7);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v2_1 = new java.util.ArrayList(v6_3.getCount());
        } catch (Throwable v7_2) {
            v6_3.close();
            v0_1.release();
            throw v7_2;
        }
        while (v6_3.moveToNext()) {
            String v3_3;
            if (!v6_3.isNull(0)) {
                v3_3 = v6_3.getString(0);
            } else {
                v3_3 = 0;
            }
            v2_1.add(v3_3);
        }
        v6_3.close();
        v0_1.release();
        return v2_1;
    }

    public void autoReplyMessageDelete(int p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAutoReplyMessageDelete.acquire();
        v0_2.bindLong(1, ((long) p5));
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyMessageDelete.release(v0_2);
            return;
        } catch (Throwable v5_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyMessageDelete.release(v0_2);
            throw v5_5;
        }
    }
}
