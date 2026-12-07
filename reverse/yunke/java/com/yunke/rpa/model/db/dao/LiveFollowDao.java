package com.yunke.rpa.model.db.dao;
public interface LiveFollowDao {

    public abstract java.util.List findUnUploadList(long p0, int p1, int p2);

    public abstract int getTotalCount(long p0);

    public abstract int getUnUploadCount(long p0);

    public abstract void updateUploadState(long p0, java.util.List p1);

    public abstract void upsert(com.yunke.rpa.model.db.FollowEntity p0);
}
