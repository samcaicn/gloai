package com.yunke.repository.db.dao;
public interface AutoReplyMessageDao {

    public abstract long autoReplyGroupInsert(com.yunke.repository.db.table.AutoReplyMessageModel p0);

    public abstract java.util.List autoReplyGroupQueryMessages(int p0, String p1);

    public abstract void autoReplyMessageDelete(int p0, String p1);
}
