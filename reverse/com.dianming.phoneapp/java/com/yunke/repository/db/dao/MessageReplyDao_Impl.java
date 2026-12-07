package com.yunke.repository.db.dao;
public final class MessageReplyDao_Impl implements com.yunke.repository.db.dao.MessageReplyDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfMessageReplyModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteMessagesOlderThan;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteMessagesOlderThanStatus;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateStatus;

    public MessageReplyDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfMessageReplyModel = new com.yunke.repository.db.dao.MessageReplyDao_Impl$1(this, p2);
        this.__preparedStmtOfDelete = new com.yunke.repository.db.dao.MessageReplyDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteMessagesOlderThan = new com.yunke.repository.db.dao.MessageReplyDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteMessagesOlderThanStatus = new com.yunke.repository.db.dao.MessageReplyDao_Impl$4(this, p2);
        this.__preparedStmtOfUpdateStatus = new com.yunke.repository.db.dao.MessageReplyDao_Impl$5(this, p2);
        this.__preparedStmtOfDelAll = new com.yunke.repository.db.dao.MessageReplyDao_Impl$6(this, p2);
        return;
    }

    public static synthetic Object a(com.yunke.repository.db.dao.MessageReplyDao_Impl p0, kotlin.jvm.functions.Function1 p1, kotlin.coroutines.Continuation p2)
    {
        p0.getClass();
        return com.yunke.repository.db.dao.MessageReplyDao$DefaultImpls.executeInTransaction(p0, p1, p2);
    }

    static bridge synthetic androidx.room.RoomDatabase b(com.yunke.repository.db.dao.MessageReplyDao_Impl p0)
    {
        return p0.__db;
    }

    static bridge synthetic androidx.room.EntityInsertionAdapter c(com.yunke.repository.db.dao.MessageReplyDao_Impl p0)
    {
        return p0.__insertionAdapterOfMessageReplyModel;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement d(com.yunke.repository.db.dao.MessageReplyDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteMessagesOlderThan;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement e(com.yunke.repository.db.dao.MessageReplyDao_Impl p0)
    {
        return p0.__preparedStmtOfUpdateStatus;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void delAll()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelAll.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDelAll.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDelAll.release(v0_2);
            throw v1_2;
        }
    }

    public int delete(String p3, String p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelete.acquire();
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
            this.__preparedStmtOfDelete.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfDelete.release(v0_2);
            throw v3_3;
        }
    }

    public Object deleteMessagesOlderThan(long p3, kotlin.coroutines.Continuation p5)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.MessageReplyDao_Impl$8(this, p3), p5);
    }

    public int deleteMessagesOlderThanStatus(long p5, int p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteMessagesOlderThanStatus.acquire();
        v0_2.bindLong(1, ((long) p7));
        v0_2.bindLong(2, p5);
        this.__db.beginTransaction();
        try {
            Throwable v5_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteMessagesOlderThanStatus.release(v0_2);
            return v5_2;
        } catch (Throwable v5_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteMessagesOlderThanStatus.release(v0_2);
            throw v5_3;
        }
    }

    public Object executeInTransaction(kotlin.jvm.functions.Function1 p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.RoomDatabaseKt.withTransaction(this.__db, new com.yunke.repository.db.dao.b(this, p3), p4);
    }

    public java.util.List getMessagesByStatus(int p6, String p7)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT id FROM message_reply_table WHERE status = ? AND userId=?", 2);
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

    public java.util.List getMessagesByStatusAndTime(int p6, String p7, long p8)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT id FROM message_reply_table WHERE status = ? AND userId = ? AND (strftime(\'%s\', \'now\') * 1000 - createTime) > ? * 1000", 3);
        v0_1.bindLong(1, ((long) p6));
        if (p7 != null) {
            v0_1.bindString(2, p7);
        } else {
            v0_1.bindNull(2);
        }
        v0_1.bindLong(3, p8);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v9_1 = new java.util.ArrayList(v6_3.getCount());
        } catch (Throwable v7_2) {
            v6_3.close();
            v0_1.release();
            throw v7_2;
        }
        while (v6_3.moveToNext()) {
            String v1_4;
            if (!v6_3.isNull(0)) {
                v1_4 = v6_3.getString(0);
            } else {
                v1_4 = 0;
            }
            v9_1.add(v1_4);
        }
        v6_3.close();
        v0_1.release();
        return v9_1;
    }

    public Object getMessagesOlderThan(long p3, kotlin.coroutines.Continuation p5)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM message_reply_table WHERE (strftime(\'%s\', \'now\') * 1000 - createTime) > ? * 60 * 1000", 1);
        v0_2.bindLong(1, p3);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.MessageReplyDao_Impl$10(this, v0_2), p5);
    }

    public Object insertOrUpdate(com.yunke.repository.db.table.MessageReplyModel p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.MessageReplyDao_Impl$7(this, p3), p4);
    }

    public Object updateStatus(String p3, int p4, kotlin.coroutines.Continuation p5)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.MessageReplyDao_Impl$9(this, p4, p3), p5);
    }

    public Object updateStatusInTransaction(java.util.List p3, int p4, kotlin.coroutines.Continuation p5)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.MessageReplyDao_Impl$11(this, p3, p4), p5);
    }
}
