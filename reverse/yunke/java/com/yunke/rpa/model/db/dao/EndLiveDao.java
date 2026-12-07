package com.yunke.rpa.model.db.dao;
public interface EndLiveDao {

    public abstract com.yunke.rpa.model.db.EndLiveEntity findUnUpload(long p0);

    public abstract java.util.List findUnUploadList(int p0, int p1);

    public abstract void updateUploadState(long p0);

    public abstract void upsert(com.yunke.rpa.model.db.EndLiveEntity p0);
}
