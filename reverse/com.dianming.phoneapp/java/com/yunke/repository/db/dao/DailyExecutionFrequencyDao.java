package com.yunke.repository.db.dao;
public interface DailyExecutionFrequencyDao {

    public abstract void deleteAll();

    public abstract com.yunke.repository.db.table.DailyExecutionFrequencyModel getDailyExecutionFrequencyByType(String p0, String p1);

    public abstract void insert(com.yunke.repository.db.table.DailyExecutionFrequencyModel p0);

    public abstract void restAddBatchCount(String p0);

    public abstract void restAddSearchBatchCount(String p0);
}
