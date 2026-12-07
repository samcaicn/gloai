package com.yunke.module_db.dao;
public interface ScriptRecordDao {

    public abstract void delete(long p0);

    public abstract void deleteAll();

    public abstract void deleteFormScript(long p0);

    public abstract void deleteFromType(int p0);

    public abstract long insert(com.yunke.module_db.bean.ScriptRecordDbBean p0);

    public abstract java.util.List query();

    public abstract java.util.List query(int p0);

    public abstract java.util.List query(int p0, int p1);

    public abstract java.util.List query(int p0, int p1, int p2);

    public abstract java.util.List query(long p0);

    public abstract java.util.List query(String p0);

    public abstract java.util.List queryById(long p0);

    public abstract java.util.List queryByScript(long p0);

    public abstract java.util.List queryPathIsNull();

    public abstract int update(long p0, long p1);

    public abstract int update(long p0, String p1, int p2);

    public abstract int update(long p0, String p1, String p2);

    public abstract int updateClonePath(long p0, String p1, int p2);

    public abstract int updatePath(long p0, String p1);

    public abstract int updateSort(long p0, int p1);
}
