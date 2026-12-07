package com.yunke.module_db.dao;
public interface CallConfigDao {

    public abstract long insert(com.yunke.module_db.bean.CallConfigDbBean p0);

    public abstract com.yunke.module_db.bean.CallConfigDbBean query(long p0);

    public abstract java.util.List query();

    public abstract com.yunke.module_db.bean.CallConfigDbBean queryByTime(long p0);

    public abstract com.yunke.module_db.bean.CallConfigDbBean queryByTime(long p0, int p1);

    public abstract com.yunke.module_db.bean.CallConfigDbBean queryLatest();

    public abstract void updateEndTime(long p0, long p1);
}
