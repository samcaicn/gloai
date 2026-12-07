package com.yunke.repository.db.dao;
public interface TaskQueueDao {

    public abstract int deleteTaskKey(String p0);

    public abstract int deleteTaskKey(String p0, String p1);

    public abstract java.util.List queryTaskAll(String p0);

    public abstract com.yunke.repository.db.table.TaskQueueModel queryTaskKey(String p0, String p1);

    public abstract long taskQueueInsert(com.yunke.repository.db.table.TaskQueueModel p0);
}
