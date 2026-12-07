package com.yunke.home.model.db.dao;
public interface BGMusicMaterialGroupDao {

    public abstract void deleteGroup(long p0);

    public abstract java.util.List getAll();

    public abstract Integer getByGroupName(String p0);

    public abstract java.util.List getVoiceMaterialGroups(int p0, int p1);

    public abstract long insertVoiceMaterialGroup(com.yunke.home.model.db.table.BGMusicMaterialGroupEntity p0, java.util.List p1);

    public abstract void insertVoiceMaterials(java.util.List p0);

    public abstract void updateVoiceMaterialGroupName(String p0, long p1);

    public abstract long upsertVoiceMaterialGroup(com.yunke.home.model.db.table.BGMusicMaterialGroupEntity p0);
}
