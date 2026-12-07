package com.yunke.repository.db.dao;
public interface TiktokReplyCommentHistoryDao {

    public abstract Object countByKey(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteOlderThan(long p0, kotlin.coroutines.Continuation p1);

    public abstract Object insert(com.yunke.repository.db.table.TiktokReplyCommentHistoryModel p0, kotlin.coroutines.Continuation p1);
}
