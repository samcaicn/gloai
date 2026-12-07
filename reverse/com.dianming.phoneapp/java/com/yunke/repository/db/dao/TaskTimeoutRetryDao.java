package com.yunke.repository.db.dao;
public interface TaskTimeoutRetryDao {

    public abstract void taskTimeoutRetryDelete(String p0, String p1, String p2);

    public abstract void taskTimeoutRetryDelete(String p0, String p1, String p2, String p3);

    public abstract long taskTimeoutRetryInsert(com.yunke.repository.db.table.TaskTimeoutRetryModel p0);

    public abstract com.yunke.repository.db.table.TaskTimeoutRetryModel taskTimeoutRetryQuery(String p0, String p1, String p2);

    public abstract java.util.List taskTimeoutRetryQueryAll(String p0, int p1, int p2);

    public abstract long taskTimeoutRetryQueryCount(String p0, String p1);

    public abstract com.yunke.repository.db.table.TaskTimeoutRetryModel taskTimeoutRetryQueryFriend(String p0, String p1, String p2, String p3);

    public abstract void taskTimeoutRetryUpdateRetryCount(int p0, String p1, String p2, String p3);

    public abstract void taskTimeoutRetryUpdateRetryCount(int p0, String p1, String p2, String p3, String p4);
}
