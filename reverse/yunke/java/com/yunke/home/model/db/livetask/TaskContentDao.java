package com.yunke.home.model.db.livetask;
public interface TaskContentDao {

    public abstract java.util.List getErrorTask(long p0, long p1);

    public abstract int getExecutedTaskCount(long p0);

    public abstract com.yunke.home.model.db.livetask.TaskContent getInWindowNotStartedTask(long p0);

    public abstract Long getNotPreExecuteTaskIdByTaskId(long p0);

    public abstract com.yunke.home.model.db.livetask.TaskContent getPreStartTask(long p0);

    public abstract int getPreStartTaskCount(long p0);

    public abstract java.util.List getPreStartTaskList(long p0);

    public abstract Long getStopTaskIdByTaskId(long p0);

    public abstract com.yunke.home.model.db.livetask.TaskContent getTaskContent(long p0);

    public abstract void removeTaskByTaskId(long p0);

    public abstract void removeTodayPreStartTask();

    public abstract void stopByUser(long p0);

    public abstract void updateStatus(long p0, int p1);

    public abstract void updateStatusByLiveTaskId(String p0, int p1);

    public abstract void upsert(com.yunke.home.model.db.livetask.TaskContent p0);
}
