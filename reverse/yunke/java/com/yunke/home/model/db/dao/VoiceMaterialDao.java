package com.yunke.home.model.db.dao;
public interface VoiceMaterialDao {

    public abstract long addVoiceMaterial(com.yunke.home.model.db.table.VoiceMaterialEntity p0);

    public abstract void changeVoiceMaterialName(String p0, long p1);

    public abstract void deleteVoiceByGroupId(long p0);

    public abstract void deleteVoiceMaterial(long p0);

    public abstract java.util.List getMaterialList();

    public abstract java.util.List getVoiceMaterial(long p0, int p1, int p2);

    public abstract java.util.List getVoiceMaterialByGroupId(long p0);

    public abstract Long hasFile(String p0, long p1);

    public abstract Long hasFileByGroupId(String p0, long p1);

    public abstract Long isExist(long p0);

    public abstract void updateOrder(long p0, int p1);
}
