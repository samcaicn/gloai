package com.yunke.home.model.db.dao;
public interface PasterMaterialGroupDao {

    public abstract void deleteGroup(long p0);

    public abstract void deleteVoiceMaterialGroup(com.yunke.home.model.db.table.PasterMaterialGroupEntity p0);

    public abstract java.util.List getAll();

    public abstract Integer getGroupFromName(String p0);

    public abstract com.yunke.home.model.db.table.PasterMaterialGroupEntity getVoiceMaterialGroup(long p0);

    public abstract Integer getVoiceMaterialGroupFromName(String p0);

    public abstract java.util.List getVoiceMaterialGroups(int p0, int p1);

    public abstract long insertVoiceMaterialGroup(com.yunke.home.model.db.table.PasterMaterialGroupEntity p0, java.util.List p1);

    public abstract void insertVoiceMaterials(java.util.List p0);

    public abstract java.util.List searchMaterialGroup(String p0, int p1, int p2);

    public abstract void updateGroup(long p0, int p1, int p2);

    public abstract void updateVoiceMaterialGroupName(String p0, long p1);

    public abstract long upsertVoiceMaterialGroup(com.yunke.home.model.db.table.PasterMaterialGroupEntity p0);
}
