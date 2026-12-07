package com.yunke.repository.db.dao;
public interface FunctionalFrequencyDao {

    public abstract int getAddFriendCountDay(String p0);

    public abstract int getAutoVerifyCountDay(String p0);

    public abstract com.yunke.repository.db.table.FunctionalFrequencyModel getModel(String p0);

    public abstract void insertAll(com.yunke.repository.db.table.FunctionalFrequencyModel p0);

    public abstract void updateFrequency(String p0);
}
