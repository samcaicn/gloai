package com.yunke.rpa.model.db.dao;
public interface LiveSingleDataDao {

    public abstract com.yunke.rpa.model.db.LiveSingleDataEntity findByTaskId(long p0);

    public abstract java.util.List findUnUploadList(int p0, int p1);

    public abstract void updateUploadState(long p0);

    public abstract void upsert(com.yunke.rpa.model.db.LiveSingleDataEntity p0);
}
