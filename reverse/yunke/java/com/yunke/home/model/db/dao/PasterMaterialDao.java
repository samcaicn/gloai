package com.yunke.home.model.db.dao;
public interface PasterMaterialDao {

    public abstract long addVoiceMaterial(com.yunke.home.model.db.table.PasterMaterialEntity p0);

    public abstract void changeVoiceMaterialName(String p0, long p1);

    public abstract void deleteVoiceByGroupId(long p0);

    public abstract void deleteVoiceMaterial(long p0);

    public abstract java.util.List getAll();

    public abstract java.util.List getVoiceMaterial(long p0, int p1, int p2);

    public abstract java.util.List getVoiceMaterialByGroupId(long p0);

    public abstract Long isExist(long p0);

    public abstract void updateOrder(long p0, int p1);
}
