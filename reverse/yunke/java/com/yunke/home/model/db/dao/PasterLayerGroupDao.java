package com.yunke.home.model.db.dao;
public interface PasterLayerGroupDao {

    public abstract void deleteGroup(long p0);

    public abstract void deleteGroup(com.yunke.home.model.db.table.PasterLayerGroupEntity p0);

    public abstract java.util.List getAll();

    public abstract com.yunke.home.model.db.table.PasterLayerGroupEntity getGroup(long p0);

    public abstract Integer getGroupFromName(String p0);

    public abstract Integer getGroupIdFromName(String p0);

    public abstract java.util.List getGroups(int p0, int p1);

    public abstract java.util.List searchMaterialGroup(String p0, int p1, int p2);

    public abstract void updateGroupName(String p0, long p1);

    public abstract long upsertGroup(com.yunke.home.model.db.table.PasterLayerGroupEntity p0);
}
