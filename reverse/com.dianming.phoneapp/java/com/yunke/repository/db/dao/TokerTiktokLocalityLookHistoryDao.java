package com.yunke.repository.db.dao;
public interface TokerTiktokLocalityLookHistoryDao {

    public abstract void delAll();

    public abstract java.util.List getAllLookHistory();

    public abstract Object insertAll(java.util.List p0, kotlin.coroutines.Continuation p1);

    public abstract void insertLookHistory(com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel p0);

    public abstract com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel queryLookHistoryBean(String p0);

    public abstract void updateLookHistory(com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel p0);
}
