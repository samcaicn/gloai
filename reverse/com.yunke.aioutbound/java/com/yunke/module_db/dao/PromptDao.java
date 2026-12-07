package com.yunke.module_db.dao;
public interface PromptDao {

    public abstract void delete(long p0);

    public abstract long insert(com.yunke.module_db.bean.PromptDbBean p0);

    public abstract com.yunke.module_db.bean.PromptDbBean query(long p0);

    public abstract java.util.List query();

    public abstract java.util.List query(int p0);

    public abstract void update(long p0, String p1);
}
