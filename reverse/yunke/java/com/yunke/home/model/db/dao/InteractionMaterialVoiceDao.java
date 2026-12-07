package com.yunke.home.model.db.dao;
public interface InteractionMaterialVoiceDao {

    public abstract void deleteByGroupId(int p0);

    public abstract void deleteById(int p0);

    public abstract void deleteByMId(long p0);

    public abstract java.util.List getListByGroupId(int p0);

    public abstract java.util.List getListByMId(long p0);

    public abstract Integer hasFileByGroupId(String p0, int p1);

    public abstract Integer hasFileByMId(String p0, long p1);

    public abstract void insert(com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p0);

    public abstract void update(com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p0);
}
