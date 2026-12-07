package com.yunke.repository.db.dao;
public final class TiktokReplyCommentHistoryDao_Impl implements com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfTiktokReplyCommentHistoryModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteOlderThan;

    public TiktokReplyCommentHistoryDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfTiktokReplyCommentHistoryModel = new com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl$1(this, p2);
        this.__preparedStmtOfDeleteOlderThan = new com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl$2(this, p2);
        return;
    }

    static bridge synthetic androidx.room.RoomDatabase a(com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl p0)
    {
        return p0.__db;
    }

    static bridge synthetic androidx.room.EntityInsertionAdapter b(com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl p0)
    {
        return p0.__insertionAdapterOfTiktokReplyCommentHistoryModel;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement c(com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteOlderThan;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public Object countByKey(String p4, kotlin.coroutines.Continuation p5)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM tiktok_reply_comment_history_table WHERE `key` = ?", 1);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl$5(this, v0_2), p5);
    }

    public Object deleteOlderThan(long p3, kotlin.coroutines.Continuation p5)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl$4(this, p3), p5);
    }

    public Object insert(com.yunke.repository.db.table.TiktokReplyCommentHistoryModel p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl$3(this, p3), p4);
    }
}
