package com.yunke.module_db.dao;
public interface ScriptDao {

    public abstract void delete(long p0);

    public abstract void delete(String p0);

    public abstract void deleteAll();

    public abstract void deleteParent(long p0);

    public abstract void deletePath(String p0);

    public abstract long insert(com.yunke.module_db.bean.ScriptDbBean p0);

    public abstract void insert(java.util.List p0);

    public abstract com.yunke.module_db.bean.ScriptDbBean query(long p0);

    public abstract java.util.List query(long p0, int p1);

    public abstract java.util.List query(String p0);

    public abstract java.util.List query(String p0, int p1);

    public abstract java.util.List queryAll();

    public abstract java.util.List queryById(long p0, int p1);

    public abstract java.util.List queryFromFileName(String p0);

    public abstract java.util.List queryFromScript(String p0);

    public abstract java.util.List queryFromType(String p0, String p1);

    public abstract java.util.List queryParent(long p0);

    public abstract java.util.List queryParentId(long p0, String p1);

    public abstract java.util.List queryTextNotNull();

    public abstract java.util.List queryTextNull();

    public abstract int updateContent(String p0, String p1);

    public abstract int updateName(long p0, String p1);

    public abstract int updateSort(long p0, int p1);

    public abstract int updateStatus(long p0, int p1);

    public abstract int updateType(long p0, String p1);
}
