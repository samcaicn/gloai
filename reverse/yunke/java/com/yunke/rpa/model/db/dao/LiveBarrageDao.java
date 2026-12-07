package com.yunke.rpa.model.db.dao;
public interface LiveBarrageDao {

    public abstract com.yunke.rpa.model.db.BarrageEntity findBarrage(long p0, String p1, int p2);

    public abstract java.util.List findUnUploadBarrageList(long p0);

    public abstract int getTotalCount(long p0);

    public abstract int getTotalUserCount(long p0);

    public abstract int getUnUploadCount(long p0);

    public abstract java.util.List queryAllBarrage(long p0, int p1);

    public abstract com.yunke.rpa.model.db.BarrageEntity queryById(long p0);

    public abstract com.yunke.rpa.model.db.BarrageEntity queryLastBarrage(long p0);

    public abstract com.yunke.rpa.model.db.BarrageEntity queryMyLastBarrage(long p0);

    public abstract void updateCloudUuid(long p0, String p1);

    public abstract void updateMessageKey(long p0, String p1);

    public abstract void updateUploadState(long p0, java.util.List p1);

    public abstract long upsert(com.yunke.rpa.model.db.BarrageEntity p0);
}
