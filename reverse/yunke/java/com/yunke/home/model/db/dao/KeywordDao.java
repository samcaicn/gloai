package com.yunke.home.model.db.dao;
public interface KeywordDao {

    public abstract void delete(com.yunke.home.model.db.table.KeywordEntity p0);

    public abstract String findByName(String p0);

    public abstract java.util.List getAll();

    public abstract void insert(com.yunke.home.model.db.table.KeywordEntity p0);
}
