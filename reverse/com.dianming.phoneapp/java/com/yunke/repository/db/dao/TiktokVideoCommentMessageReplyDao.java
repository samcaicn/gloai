package com.yunke.repository.db.dao;
public interface TiktokVideoCommentMessageReplyDao {

    public abstract int delete(String p0, String p1);

    public abstract Object deleteMessagesOlderThan(long p0, kotlin.coroutines.Continuation p1);

    public abstract Object executeInTransaction(kotlin.jvm.functions.Function1 p0, kotlin.coroutines.Continuation p1);

    public abstract java.util.List getMessagesByStatus(int p0, String p1);

    public abstract Object getMessagesOlderThan(long p0, kotlin.coroutines.Continuation p1);

    public abstract Object insertOrUpdate(com.yunke.repository.db.table.TiktokVideoCommentMessageReplyModel p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateStatus(String p0, int p1, kotlin.coroutines.Continuation p2);

    public abstract Object updateStatusInTransaction(java.util.List p0, int p1, kotlin.coroutines.Continuation p2);
}
