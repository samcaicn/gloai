package com.yunke.repository.db.dao;
public final class NotificationMessagePendingReplyDao_Impl implements com.yunke.repository.db.dao.NotificationMessagePendingReplyDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfNotificationMessagePendingReplyModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfNotificationMessagePendingReplyModel_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfBumpByKey;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfBumpTimeAndCount;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteById;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByKey;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateMsgCount;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfNotificationMessagePendingReplyModel;

    public NotificationMessagePendingReplyDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfNotificationMessagePendingReplyModel = new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$1(this, p2);
        this.__insertionAdapterOfNotificationMessagePendingReplyModel_1 = new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$2(this, p2);
        this.__updateAdapterOfNotificationMessagePendingReplyModel = new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteById = new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteByKey = new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$5(this, p2);
        this.__preparedStmtOfBumpTimeAndCount = new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$6(this, p2);
        this.__preparedStmtOfUpdateMsgCount = new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$7(this, p2);
        this.__preparedStmtOfBumpByKey = new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$8(this, p2);
        return;
    }

    public static synthetic Object a(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p0, String p1, String p2, boolean p3, boolean p4, String p5, String p6, String p7, String p8, kotlin.coroutines.Continuation p9)
    {
        p0.getClass();
        return com.yunke.repository.db.dao.NotificationMessagePendingReplyDao$DefaultImpls.upsertPending(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    static bridge synthetic androidx.room.RoomDatabase b(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p0)
    {
        return p0.__db;
    }

    static bridge synthetic androidx.room.EntityInsertionAdapter c(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p0)
    {
        return p0.__insertionAdapterOfNotificationMessagePendingReplyModel;
    }

    static bridge synthetic androidx.room.EntityInsertionAdapter d(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p0)
    {
        return p0.__insertionAdapterOfNotificationMessagePendingReplyModel_1;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement e(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p0)
    {
        return p0.__preparedStmtOfBumpByKey;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement f(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p0)
    {
        return p0.__preparedStmtOfBumpTimeAndCount;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement g(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteById;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement h(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteByKey;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement i(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p0)
    {
        return p0.__preparedStmtOfUpdateMsgCount;
    }

    static bridge synthetic androidx.room.EntityDeletionOrUpdateAdapter j(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p0)
    {
        return p0.__updateAdapterOfNotificationMessagePendingReplyModel;
    }

    public Object bumpByKey(String p10, String p11, boolean p12, boolean p13, long p14, kotlin.coroutines.Continuation p16)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$17(this, p14, p13, p10, p11, p12), p16);
    }

    public Object bumpTimeAndCount(String p9, String p10, boolean p11, long p12, kotlin.coroutines.Continuation p14)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$15(this, p12, p9, p10, p11), p14);
    }

    public Object deleteById(int p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$13(this, p3), p4);
    }

    public Object deleteByIds(java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$24(this, p3), p4);
    }

    public Object deleteByKey(String p3, String p4, boolean p5, kotlin.coroutines.Continuation p6)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$14(this, p3, p4, p5), p6);
    }

    public Object exists(String p4, String p5, boolean p6, kotlin.coroutines.Continuation p7)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_pending_reply_table WHERE userId = ? AND senderName = ? AND isCloneApp = ?", 3);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        if (p5 != null) {
            v0_2.bindString(2, p5);
        } else {
            v0_2.bindNull(2);
        }
        v0_2.bindLong(3, ((long) p6));
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$18(this, v0_2), p7);
    }

    public Object findByKey(String p4, String p5, boolean p6, kotlin.coroutines.Continuation p7)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_pending_reply_table WHERE userId = ? AND senderName = ? AND isCloneApp = ? LIMIT 1", 3);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        if (p5 != null) {
            v0_2.bindString(2, p5);
        } else {
            v0_2.bindNull(2);
        }
        v0_2.bindLong(3, ((long) p6));
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$19(this, v0_2), p7);
    }

    public Object findOlderThanCount(String p4, long p5, long p7, kotlin.coroutines.Continuation p9)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM notification_message_pending_reply_table WHERE userId = ? AND createTime <= (? - (? * 60 * 1000))", 3);
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        v0_1.bindLong(2, p5);
        v0_1.bindLong(3, p7);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$23(this, v0_1), p9);
    }

    public Object findOlderThanMinutes(String p4, boolean p5, long p6, long p8, kotlin.coroutines.Continuation p10)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_pending_reply_table WHERE userId = ? AND isCloneApp = ? AND createTime <= (? - (? * 60 * 1000)) ORDER BY createTime DESC LIMIT 20", 4);
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        v0_1.bindLong(2, ((long) p5));
        v0_1.bindLong(3, p6);
        v0_1.bindLong(4, p8);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$21(this, v0_1), p10);
    }

    public Object findOneOlderThanMinutes(String p4, boolean p5, long p6, long p8, kotlin.coroutines.Continuation p10)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_pending_reply_table WHERE userId = ? AND isCloneApp = ? AND createTime <= (? - (? * 60 * 1000)) ORDER BY createTime DESC", 4);
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        v0_1.bindLong(2, ((long) p5));
        v0_1.bindLong(3, p6);
        v0_1.bindLong(4, p8);
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$22(this, v0_1), p10);
    }

    public Object getAllPendingReply(String p4, kotlin.coroutines.Continuation p5)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_pending_reply_table WHERE userId = ?", 1);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$20(this, v0_2), p5);
    }

    public Object insert(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$9(this, p3), p4);
    }

    public Object insertAll(java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$10(this, p3), p4);
    }

    public Object insertIgnore(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$11(this, p3), p4);
    }

    public Object update(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$12(this, p3), p4);
    }

    public Object updateMsgCount(int p8, boolean p9, long p10, kotlin.coroutines.Continuation p12)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl$16(this, p10, p9, p8), p12);
    }

    public Object upsertPending(String p12, String p13, boolean p14, boolean p15, String p16, String p17, String p18, String p19, kotlin.coroutines.Continuation p20)
    {
        return androidx.room.RoomDatabaseKt.withTransaction(this.__db, new com.yunke.repository.db.dao.g(this, p12, p13, p14, p15, p16, p17, p18, p19), p20);
    }
}
