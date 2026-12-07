package com.yunke.home.model.db.livetask;
public interface LiveTaskDao {

    public abstract void cleanLiveTask(long p0);

    public abstract void cleanLiveTaskByStartTime(long p0);

    public abstract void cleanLiveTaskDetail(long p0);

    public abstract void cleanLiveTaskDetailByTaskId(long p0);

    public abstract int getExecutedTaskCount(long p0);

    public abstract java.util.List getLiveDetail(long p0, long p1);

    public abstract com.yunke.home.model.db.livetask.LiveTaskEntity getPreStartTask(long p0);

    public abstract com.yunke.home.model.db.livetask.LiveTaskEntity getPreStartTaskByStartTime(long p0);

    public abstract int getPreStartTaskCount(long p0);

    public abstract java.util.List getPreStartTaskList(long p0);

    public abstract Long getStopTaskIdByTaskId(long p0);

    public abstract java.util.List getUnDownloadTaskDetailList(long p0);

    public abstract void setDownloadComplete(String p0);

    public abstract void stopByUser(long p0);

    public abstract void upsert(com.yunke.home.model.db.livetask.LiveTaskDetailEntity p0);

    public abstract void upsert(com.yunke.home.model.db.livetask.LiveTaskEntity p0);
}
