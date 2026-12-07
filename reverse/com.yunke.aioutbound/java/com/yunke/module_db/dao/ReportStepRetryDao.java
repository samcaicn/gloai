package com.yunke.module_db.dao;
public interface ReportStepRetryDao {

    public abstract int deleteAll();

    public abstract int deleteOldSuccess(long p0);

    public abstract long insert(com.yunke.module_db.bean.ReportStepRetryRecord p0);

    public abstract java.util.List queryPending(int p0);

    public abstract int updateStatus(long p0, int p1, int p2, String p3, long p4);
}
