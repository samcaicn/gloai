package com.yunke.module_db.dao;
public interface ScriptGroupDao {

    public abstract void delete(int p0);

    public abstract void delete(long p0);

    public abstract void deleteAll();

    public abstract long insert(com.yunke.module_db.bean.ScriptGroupDbBean p0);

    public abstract java.util.List query();

    public abstract java.util.List query(String p0);

    public abstract int updateName(long p0, String p1);

    public abstract int updateServiceId(long p0, long p1);
}
