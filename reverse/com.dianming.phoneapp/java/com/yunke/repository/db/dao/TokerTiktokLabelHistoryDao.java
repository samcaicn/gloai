package com.yunke.repository.db.dao;
public interface TokerTiktokLabelHistoryDao {

    public abstract void delAll();

    public abstract void delTypeList(String p0);

    public abstract void delete(com.yunke.repository.db.table.TokerTiktokLabelModel p0);

    public abstract java.util.List getAllLookHistory();

    public abstract void insertAll(java.util.List p0);

    public abstract void insertHistory(com.yunke.repository.db.table.TokerTiktokLabelModel p0);

    public abstract com.yunke.repository.db.table.TokerTiktokLabelModel queryLookHistoryBean(String p0);

    public abstract java.util.List queryLookHistoryBeanList(boolean p0, String p1);

    public abstract void updateLookHistory(com.yunke.repository.db.table.TokerTiktokLabelModel p0);
}
