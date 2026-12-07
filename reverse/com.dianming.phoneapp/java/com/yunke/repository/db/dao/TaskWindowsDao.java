package com.yunke.repository.db.dao;
public interface TaskWindowsDao {

    public abstract int deleteAllTask(String p0);

    public abstract int deleteTask(String p0, String p1);

    public abstract com.yunke.repository.db.table.TaskWindowsModel getLatestGlobalTaskAcrossPlatforms(String p0, java.util.List p1);

    public abstract java.util.List getLatestGlobalTasksAcrossPlatforms(String p0, java.util.List p1);

    public abstract com.yunke.repository.db.table.TaskWindowsModel getLatestTask(String p0);

    public abstract com.yunke.repository.db.table.TaskWindowsModel getLatestTaskByPlatform(String p0, String p1);

    public abstract long insertIgnore(com.yunke.repository.db.table.TaskWindowsModel p0);
}
