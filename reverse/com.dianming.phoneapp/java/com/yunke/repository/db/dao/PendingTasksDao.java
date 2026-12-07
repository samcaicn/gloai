package com.yunke.repository.db.dao;
public interface PendingTasksDao {
    public static final com.yunke.repository.db.dao.PendingTasksDao$Companion Companion = None;
    public static final String DEFAULT_TASK_TYPE_ORDER_CASE = "\n            CASE taskType\n                WHEN '3' THEN 1\n                WHEN '2' THEN 2\n                WHEN '17' THEN 3\n                WHEN '4' THEN 4\n                WHEN '1' THEN 5\n                WHEN '29' THEN 6\n                WHEN '15' THEN 7\n                WHEN '16' THEN 8\n                WHEN '22' THEN 9\n                WHEN '23' THEN 10\n                WHEN '24' THEN 11\n                ELSE 12\n            END\n        ";

    static PendingTasksDao()
    {
        com.yunke.repository.db.dao.PendingTasksDao.Companion = com.yunke.repository.db.dao.PendingTasksDao$Companion.$$INSTANCE;
        return;
    }

    public abstract java.util.List getAiSnsContentList(String p0, String p1);

    public abstract java.util.List getFailureTaskByUserId(String p0, Integer p1, java.util.List p2, String p3, java.util.Date p4);

    public abstract java.util.List getFailureTaskByUserIdAll(String p0, Integer p1, String p2, java.util.Date p3);

    public abstract java.util.List getFailureTaskByUserIdAllOrdered(String p0, Integer p1, String p2, java.util.Date p3, java.util.List p4);

    public abstract java.util.List getFailureTaskByUserIdOrdered(String p0, Integer p1, java.util.List p2, String p3, java.util.Date p4, java.util.List p5);

    public abstract com.yunke.repository.db.table.PendingTasksModel getPendingTasks(String p0, String p1);

    public abstract com.yunke.repository.db.table.PendingTasksModel getPendingTasksBack(String p0, String p1);

    public abstract java.util.List getTaskTaskType(String p0, java.util.List p1, Integer p2);

    public abstract java.util.List getTopPriorityTaskByUserId(String p0, Integer p1, java.util.List p2, String p3, java.util.Date p4);

    public abstract java.util.List getTopPriorityTaskByUserIdAll(String p0, Integer p1, String p2, java.util.Date p3);

    public abstract java.util.List getTopPriorityTaskByUserIdAllOrdered(String p0, Integer p1, String p2, java.util.Date p3, java.util.List p4);

    public abstract java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskName(String p0, Integer p1, String p2, java.util.Date p3);

    public abstract java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFind(String p0, Integer p1, java.util.List p2, String p3, java.util.Date p4);

    public abstract java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFindOrdered(String p0, Integer p1, java.util.List p2, String p3, java.util.Date p4, java.util.List p5);

    public abstract java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskNameOrdered(String p0, Integer p1, String p2, java.util.Date p3, java.util.List p4);

    public abstract java.util.List getTopPriorityTaskByUserIdOrdered(String p0, Integer p1, java.util.List p2, String p3, java.util.Date p4, java.util.List p5);

    public abstract void pendingTasksDeleteAll();

    public abstract void pendingTasksDeleteTask(String p0, String p1);

    public abstract void pendingTasksDeleteUpdate(String p0, String p1, String p2, java.util.Date p3);

    public abstract void pendingTasksInsert(com.yunke.repository.db.table.PendingTasksModel p0);

    public abstract java.util.List queryPendingTasksWithCustomOrder(androidx.sqlite.db.SupportSQLiteQuery p0);

    public abstract void restAddCount(String p0);

    public abstract void updateExecuteCount(String p0, String p1, int p2);

    public abstract void updatePendingTask(com.yunke.repository.db.table.PendingTasksModel p0);
}
