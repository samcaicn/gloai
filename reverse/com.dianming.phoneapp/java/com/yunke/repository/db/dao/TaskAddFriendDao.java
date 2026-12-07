package com.yunke.repository.db.dao;
public interface TaskAddFriendDao {

    public abstract void taskAddFriendDeleteByObject(com.yunke.repository.db.table.TaskAddFriendModel p0);

    public abstract varargs void taskAddFriendDeleteByObject(com.yunke.repository.db.table.TaskAddFriendModel[] p0);

    public abstract void taskAddFriendDeleteByPushComplete();

    public abstract void taskAddFriendDeleteTable();

    public abstract int taskAddFriendExecuteCount(long p0, long p1);

    public abstract long taskAddFriendInsert(com.yunke.repository.db.table.TaskAddFriendModel p0);

    public abstract varargs void taskAddFriendInsert(com.yunke.repository.db.table.TaskAddFriendModel[] p0);

    public abstract com.yunke.repository.db.table.TaskAddFriendModel taskAddFriendQueryAddFriendId(int p0);

    public abstract java.util.List taskAddFriendQueryAll();

    public abstract long taskAddFriendQueryLastExecuteTime();

    public abstract long taskAddFriendQueryLastExecutionTime();

    public abstract com.yunke.repository.db.table.TaskAddFriendModel taskAddFriendQueryNotPushTaskStatus();

    public abstract com.yunke.repository.db.model.TaskAddFriendCountModel taskAddFriendQueryTaskComplete(String p0);

    public abstract java.util.List taskAddFriendQueryUnExecuted(int p0);

    public abstract void taskAddFriendUpdateTaskPushStatus(com.yunke.repository.db.table.TaskAddFriendModel p0);

    public abstract int taskAddFriendUpdateTaskStatus(int p0, String p1, long p2);
}
