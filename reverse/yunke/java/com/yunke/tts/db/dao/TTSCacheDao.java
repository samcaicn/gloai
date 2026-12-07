package com.yunke.tts.db.dao;
public interface TTSCacheDao {

    public abstract Object delete(String p0, kotlin.coroutines.c p1);

    public abstract Object deleteAll(kotlin.coroutines.c p0);

    public abstract Object deleteByKeys(java.util.List p0, kotlin.coroutines.c p1);

    public abstract Object deleteByTaskId(String p0, kotlin.coroutines.c p1);

    public abstract Object deleteExpired(long p0, kotlin.coroutines.c p1);

    public abstract Object findByKey(String p0, kotlin.coroutines.c p1);

    public abstract Object findByTaskIdAndKey(String p0, String p1, kotlin.coroutines.c p2);

    public abstract Object findExistingKeys(java.util.List p0, kotlin.coroutines.c p1);

    public abstract Object findLeastRecentlyUsed(kotlin.coroutines.c p0);

    public abstract Object getAll(kotlin.coroutines.c p0);

    public abstract Object getAllTaskIds(kotlin.coroutines.c p0);

    public abstract Object getBySpeakerId(String p0, kotlin.coroutines.c p1);

    public abstract Object getByTaskId(String p0, kotlin.coroutines.c p1);

    public abstract Object getCount(kotlin.coroutines.c p0);

    public abstract Object getTaskCount(String p0, kotlin.coroutines.c p1);

    public abstract Object getTaskTotalSize(String p0, kotlin.coroutines.c p1);

    public abstract Object getTotalSize(kotlin.coroutines.c p0);

    public abstract Object insert(com.yunke.tts.db.table.TTSCacheEntity p0, kotlin.coroutines.c p1);

    public abstract Object updateAccess(String p0, long p1, int p2, kotlin.coroutines.c p3);
}
