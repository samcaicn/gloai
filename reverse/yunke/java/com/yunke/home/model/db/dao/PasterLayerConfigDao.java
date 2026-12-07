package com.yunke.home.model.db.dao;
public interface PasterLayerConfigDao {

    public abstract void deleteByGroupId(long p0);

    public abstract void deleteById(long p0);

    public abstract java.util.List getAllConfigs();

    public abstract com.yunke.home.model.db.table.PasterLayerConfigEntity getConfigById(long p0);

    public abstract com.yunke.home.model.db.table.PasterLayerConfigEntity getConfigByName(String p0);

    public abstract java.util.List getConfigsByGroupId(long p0);

    public abstract int hasConfigByName(String p0);

    public abstract long insertOrUpdate(com.yunke.home.model.db.table.PasterLayerConfigEntity p0);

    public abstract int rename(long p0, String p1);

    public abstract void update(com.yunke.home.model.db.table.PasterLayerConfigEntity p0);
}
