package com.yunke.home.model.db.dao;
public interface InteractionMaterialGroupDao {

    public abstract void deleteGroup(int p0);

    public abstract java.util.List getAllGroup();

    public abstract com.yunke.home.model.db.table.InteractionMaterialGroupEntity getGroupById(int p0);

    public abstract Integer getGroupByName(String p0);

    public abstract void updateGroupName(String p0, int p1);

    public abstract long upsertGroup(com.yunke.home.model.db.table.InteractionMaterialGroupEntity p0);
}
