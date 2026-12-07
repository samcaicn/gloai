package com.yunke.module_db.dao;
public interface NoAICallDao {

    public abstract boolean existsByCallTime(String p0, long p1, long p2);

    public abstract long insert(com.yunke.module_db.bean.NoAICallDbBean p0);

    public abstract int updateEndTime(long p0, long p1);
}
