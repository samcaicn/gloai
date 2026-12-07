package com.yunke.module_db.dao;
public interface PendingTaskSubStatusDao {

    public abstract int deleteAll();

    public abstract int deleteByTaskSubAndKind(String p0, int p1);

    public abstract int deleteByTaskSubAndPhone(String p0, String p1);

    public abstract long insert(com.yunke.module_db.bean.PendingTaskSubStatusRecord p0);

    public abstract com.yunke.module_db.bean.PendingTaskSubStatusRecord queryByTaskSubAndPhone(String p0, String p1);

    public abstract java.util.List queryByTaskSubId(String p0);

    public abstract int updateOutcome(String p0, String p1, int p2, boolean p3, int p4, long p5, long p6);
}
