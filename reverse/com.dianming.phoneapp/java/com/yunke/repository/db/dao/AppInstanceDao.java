package com.yunke.repository.db.dao;
public interface AppInstanceDao {

    public abstract void delAll();

    public abstract int deleteAppInstanceFromNameModel(String p0);

    public abstract int deleteAppInstanceModel(int p0);

    public abstract com.yunke.repository.db.table.AppInstanceModel getAccountIfErrorTypeZero(String p0, String p1);

    public abstract java.util.List getAccountsAll();

    public abstract java.util.List getAccountsByCategory(String p0);

    public abstract java.util.List getAccountsByCategorySelect(String p0);

    public abstract com.yunke.repository.db.table.AppInstanceModel getAccountsByCategorySelectOnly(String p0, String p1);

    public abstract long insertAppInstanceModel(com.yunke.repository.db.table.AppInstanceModel p0);

    public abstract long safeInsertAppInstanceModel(com.yunke.repository.db.table.AppInstanceModel p0);

    public abstract void updateAccountById(String p0, int p1, String p2, String p3, String p4);

    public abstract int updateAppInstanceByAccount(String p0, String p1, String p2, String p3, java.util.Date p4, int p5, int p6, boolean p7);

    public abstract void updateSelectById(int p0, boolean p1);
}
