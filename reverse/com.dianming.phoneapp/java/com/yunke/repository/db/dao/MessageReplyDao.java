package com.yunke.repository.db.dao;
public interface MessageReplyDao {

    public abstract void delAll();

    public abstract int delete(String p0, String p1);

    public abstract Object deleteMessagesOlderThan(long p0, kotlin.coroutines.Continuation p1);

    public abstract int deleteMessagesOlderThanStatus(long p0, int p1);

    public abstract Object executeInTransaction(kotlin.jvm.functions.Function1 p0, kotlin.coroutines.Continuation p1);

    public abstract java.util.List getMessagesByStatus(int p0, String p1);

    public abstract java.util.List getMessagesByStatusAndTime(int p0, String p1, long p2);

    public abstract Object getMessagesOlderThan(long p0, kotlin.coroutines.Continuation p1);

    public abstract Object insertOrUpdate(com.yunke.repository.db.table.MessageReplyModel p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateStatus(String p0, int p1, kotlin.coroutines.Continuation p2);

    public abstract Object updateStatusInTransaction(java.util.List p0, int p1, kotlin.coroutines.Continuation p2);
}
