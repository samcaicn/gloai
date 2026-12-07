package com.yunke.module_db.dao;
public interface CustomerDao {

    public abstract void delete();

    public abstract void delete(String p0);

    public abstract long insert(com.yunke.module_db.bean.CustomerDbBean p0);

    public abstract void insert(java.util.List p0);

    public abstract java.util.List query(int p0, int p1);

    public abstract java.util.List query(String p0);

    public abstract java.util.List queryAll();

    public abstract java.util.List queryById(String p0);

    public abstract java.util.List queryFormEditorID(String p0, int p1, int p2);

    public abstract java.util.List queryFormEditorID(String p0, int p1, int p2, String p3);

    public abstract java.util.List queryFormUserId(String p0, int p1, int p2);

    public abstract java.util.List queryFormUserId(String p0, int p1, int p2, String p3);

    public abstract java.util.List queryTimeDesc(int p0, int p1);
}
