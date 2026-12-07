package com.yunke.repository.db.dao;
public interface AutoReplyGroupDao {

    public abstract com.yunke.repository.db.table.AutoReplyGroupModel autoReplyGetDefaultModel(String p0, String p1, long p2);

    public abstract String autoReplyGetIdSuffix(String p0, int p1);

    public abstract long autoReplyGroupInsert(com.yunke.repository.db.table.AutoReplyGroupModel p0);

    public abstract long autoReplyGroupQueryCount(String p0);

    public abstract void autoReplyGroupQueryGroupAddCount(int p0, String p1);

    public abstract void autoReplyGroupQueryGroupDelete(int p0, String p1);

    public abstract com.yunke.repository.db.table.AutoReplyGroupModel autoReplyGroupQueryGroupId(int p0, String p1);

    public abstract com.yunke.repository.db.table.AutoReplyGroupModel autoReplyGroupQueryGroupName(String p0, String p1);

    public abstract long autoReplyGroupQueryGroupQueryCount(String p0);

    public abstract void autoReplyGroupQueryGroupUpdatePid(String p0, int p1, String p2);

    public abstract void autoReplyGroupQueryGroupUpdateSwitch(boolean p0, java.util.Date p1, int p2, String p3);

    public abstract java.util.List autoReplyGroupQueryScheme(String p0, int p1, int p2);

    public abstract void autoReplyGroupUpdate(String p0, long p1, long p2, String p3, String p4, boolean p5, java.util.Date p6, int p7, String p8, int p9, int p10, int p11, String p12);

    public abstract java.util.List getsss(String p0);
}
