package com.yunke.module_db.dao;
public interface ScriptTagDao {

    public abstract void delete(int p0);

    public abstract void delete(com.yunke.module_db.bean.ScriptTagDbBean p0);

    public abstract void delete(String p0);

    public abstract void deleteAll();

    public abstract void deleteScript(long p0);

    public abstract long insert(com.yunke.module_db.bean.ScriptTagDbBean p0);

    public abstract java.util.List query();

    public abstract java.util.List query(int p0);

    public abstract java.util.List query(int p0, int p1, int p2);

    public abstract java.util.List query(long p0);

    public abstract java.util.List query(long p0, int p1);

    public abstract java.util.List query(String p0);

    public abstract int updateName(long p0, String p1);

    public abstract int updateStatus(long p0, int p1);
}
