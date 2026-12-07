package com.yunke.module_db.dao;
public interface CallTaskCustomerDao {

    public abstract void delete(String p0);

    public abstract long insert(com.yunke.module_db.bean.CallTaskCustomerDbBean p0);

    public abstract java.util.List query();

    public abstract java.util.List query(String p0);

    public abstract java.util.List query(String p0, String p1);

    public abstract java.util.List queryByTask(String p0);

    public abstract int updateRemark(long p0, String p1, String p2);

    public abstract int updateTaskId(String p0, String p1);
}
