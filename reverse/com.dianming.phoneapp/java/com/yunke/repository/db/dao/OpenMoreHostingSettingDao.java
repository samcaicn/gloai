package com.yunke.repository.db.dao;
public interface OpenMoreHostingSettingDao {

    public abstract void delAll();

    public abstract java.util.List getOpenMoreHostingSettingNowDateList(String p0, String p1, java.util.Date p2);

    public abstract com.yunke.repository.db.table.OpenMoreHostingSettingModel getOpenMoreHostingSettingNowDateOnly(String p0, String p1, java.util.Date p2);

    public abstract com.yunke.repository.db.table.OpenMoreHostingSettingModel getOpenMoreHostingSettingNowDateOnlyNotTime(String p0, String p1);

    public abstract com.yunke.repository.db.table.OpenMoreHostingSettingModel getOpenMoreHostingSettingNowDateOnlyOne(String p0, String p1, java.util.Date p2);

    public abstract void pendingTasksInsert(com.yunke.repository.db.table.OpenMoreHostingSettingModel p0);

    public abstract int updateAggregateChatSend(String p0, String p1, long p2);

    public abstract void updatePendingTask(com.yunke.repository.db.table.OpenMoreHostingSettingModel p0);

    public abstract int updateTaskStartTypeByTaskKey(String p0);

    public abstract int updateTaskStartTypeByTaskKeys(java.util.List p0);
}
