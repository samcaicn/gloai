package com.yunke.repository.db.dao;
public interface RpaFunctionDao {

    public abstract void deleteRpaFunction();

    public abstract java.util.List getAllRpaFunction();

    public abstract java.util.List getOpenRpaFunctionId();

    public abstract int getRpaFunctionFromId(int p0);

    public abstract void rpaFunctionInsert(com.yunke.repository.db.table.RpaFunctionModel p0);

    public abstract void rpaFunctionInsert(java.util.List p0);
}
