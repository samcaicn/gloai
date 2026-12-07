package com.yunke.repository.db.dao;
public interface TokerTiktokSendPrivateHistoryDao {

    public abstract void delAll();

    public abstract java.util.List getAllLookHistory();

    public abstract Object insertAll(java.util.List p0, kotlin.coroutines.Continuation p1);

    public abstract void insertHistory(com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel p0);

    public abstract com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel queryLookHistoryBean(String p0);

    public abstract void updateLookHistory(com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel p0);
}
