package com.yunke.repository.db.dao;
public interface NotificationMessagePendingReplyDao {

    public abstract Object bumpByKey(String p0, String p1, boolean p2, boolean p3, long p4, kotlin.coroutines.Continuation p5);

    public abstract Object bumpTimeAndCount(String p0, String p1, boolean p2, long p3, kotlin.coroutines.Continuation p4);

    public abstract Object deleteById(int p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteByIds(java.util.List p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteByKey(String p0, String p1, boolean p2, kotlin.coroutines.Continuation p3);

    public abstract Object exists(String p0, String p1, boolean p2, kotlin.coroutines.Continuation p3);

    public abstract Object findByKey(String p0, String p1, boolean p2, kotlin.coroutines.Continuation p3);

    public abstract Object findOlderThanCount(String p0, long p1, long p2, kotlin.coroutines.Continuation p3);

    public abstract Object findOlderThanMinutes(String p0, boolean p1, long p2, long p3, kotlin.coroutines.Continuation p4);

    public abstract Object findOneOlderThanMinutes(String p0, boolean p1, long p2, long p3, kotlin.coroutines.Continuation p4);

    public abstract Object getAllPendingReply(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object insert(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p0, kotlin.coroutines.Continuation p1);

    public abstract Object insertAll(java.util.List p0, kotlin.coroutines.Continuation p1);

    public abstract Object insertIgnore(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p0, kotlin.coroutines.Continuation p1);

    public abstract Object update(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateMsgCount(int p0, boolean p1, long p2, kotlin.coroutines.Continuation p3);

    public abstract Object upsertPending(String p0, String p1, boolean p2, boolean p3, String p4, String p5, String p6, String p7, kotlin.coroutines.Continuation p8);
}
