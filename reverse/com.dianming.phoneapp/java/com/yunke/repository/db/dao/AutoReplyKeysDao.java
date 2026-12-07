package com.yunke.repository.db.dao;
public interface AutoReplyKeysDao {

    public abstract java.util.List autoReplyKeys(String p0, String p1, long p2, String p3);

    public abstract void autoReplyKeysDelete(int p0, String p1);

    public abstract long autoReplyKeysInsert(com.yunke.repository.db.table.AutoReplyKeysModel p0);

    public abstract java.util.List autoReplyQueryKeys(int p0, String p1, int p2);
}
