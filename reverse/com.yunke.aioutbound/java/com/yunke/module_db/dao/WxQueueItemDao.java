package com.yunke.module_db.dao;
public interface WxQueueItemDao {

    public abstract int countPendingByTask(String p0);

    public abstract int deleteByTask(String p0);

    public abstract int deleteCompleted();

    public abstract long insert(com.yunke.module_db.bean.WxQueueItemDbBean p0);

    public abstract java.util.List queryByTask(String p0);

    public abstract java.util.List queryPendingByTask(String p0);

    public abstract int resetStuckByTask(String p0);

    public abstract int updateStatus(long p0, int p1, int p2);
}
