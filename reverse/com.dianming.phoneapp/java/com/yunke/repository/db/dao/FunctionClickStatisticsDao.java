package com.yunke.repository.db.dao;
public interface FunctionClickStatisticsDao {

    public abstract Object delete(int p0, String p1, String p2, String p3, kotlin.coroutines.Continuation p4);

    public abstract Object deleteIfBeforeTime(int p0, String p1, String p2, long p3, String p4, kotlin.coroutines.Continuation p5);

    public abstract Object deleteRecordsBeforeTime(long p0, String p1, kotlin.coroutines.Continuation p2);

    public abstract Object getAll(kotlin.coroutines.Continuation p0);

    public abstract Object getByClickTypeKeyAndDate(int p0, String p1, String p2, String p3, kotlin.coroutines.Continuation p4);

    public abstract Object getLatestRecord(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object getLatestRecordByClickType(int p0, String p1, kotlin.coroutines.Continuation p2);

    public abstract Object getPendingUploadCount(long p0, String p1, kotlin.coroutines.Continuation p2);

    public abstract Object getRecordsBeforeTime(long p0, String p1, kotlin.coroutines.Continuation p2);

    public abstract Object incrementCancelCount(int p0, String p1, long p2, String p3, kotlin.coroutines.Continuation p4);

    public abstract Object incrementClickCount(int p0, String p1, long p2, String p3, kotlin.coroutines.Continuation p4);

    public abstract Object incrementClickCountUpdate(int p0, String p1, long p2, String p3, kotlin.coroutines.Continuation p4);

    public abstract Object incrementErrorCount(int p0, String p1, long p2, String p3, kotlin.coroutines.Continuation p4);

    public abstract Object incrementSuccessCount(int p0, String p1, long p2, String p3, kotlin.coroutines.Continuation p4);

    public abstract Object insertIfAbsent(com.yunke.repository.db.table.FunctionClickStatisticsModel p0, kotlin.coroutines.Continuation p1);

    public abstract Object insertOrUpdate(com.yunke.repository.db.table.FunctionClickStatisticsModel p0, kotlin.coroutines.Continuation p1);

    public abstract Object update(com.yunke.repository.db.table.FunctionClickStatisticsModel p0, kotlin.coroutines.Continuation p1);
}
