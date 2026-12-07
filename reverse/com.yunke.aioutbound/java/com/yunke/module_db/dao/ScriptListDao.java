package com.yunke.module_db.dao;
public interface ScriptListDao {

    public abstract void delete(int p0);

    public abstract void delete(long p0);

    public abstract void deleteAll();

    public abstract void deleteByGroup(long p0);

    public abstract long insert(com.yunke.module_db.bean.ScriptListDbBean p0);

    public abstract java.util.List query(long p0);

    public abstract java.util.List queryByGroup(long p0);

    public abstract int updateServerId(long p0, long p1);
}
