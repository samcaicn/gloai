package com.yunke.module_db.dao;
public interface YunkePushExecutedMsgDao {

    public abstract int countByUser(String p0);

    public abstract int deleteOlderThan(String p0, long p1);

    public abstract int deleteOldest(String p0, int p1);

    public abstract java.util.List loadByUser(String p0, int p1);

    public abstract void upsert(com.yunke.module_db.bean.YunkePushExecutedMsgRecord p0);

    public abstract void upsertAll(java.util.List p0);
}
