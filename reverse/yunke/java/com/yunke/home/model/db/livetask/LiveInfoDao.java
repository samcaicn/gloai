package com.yunke.home.model.db.livetask;
public interface LiveInfoDao {

    public abstract Long getNotPreExecuteTaskIdByTaskId(long p0);

    public abstract com.yunke.home.model.db.livetask.LiveInfoEntity getTaskById(long p0);

    public abstract Long hasTask(long p0, long p1, long p2);

    public abstract void insert(com.yunke.home.model.db.livetask.LiveInfoEntity p0);

    public abstract java.util.List queryTaskByStatus(int p0);

    public abstract void updateStatus(long p0, int p1);

    public abstract void updateStatusByLiveTaskId(String p0, int p1);
}
