package com.yunke.home.model.db.dao;
public interface InteractionMaterialDao {

    public abstract void deleteByGroupId(int p0);

    public abstract void deleteById(long p0);

    public abstract java.util.List getByType(int p0, int p1, int p2);

    public abstract java.util.List getByType(int p0, int p1, int p2, int p3);

    public abstract java.util.List getByTypeAndGroupId(int p0, int p1, int p2, int p3);

    public abstract java.util.List getByTypeAndGroupId(int p0, int p1, int p2, int p3, int p4);

    public abstract java.util.List getList(int p0, int p1, int p2, boolean p3);

    public abstract java.util.List getList(int p0, int p1, boolean p2);

    public abstract java.util.List getListByGroupId(int p0, int p1, int p2, int p3, boolean p4);

    public abstract java.util.List getListByGroupId(int p0, int p1, int p2, boolean p3);

    public abstract java.util.List getListByGroupId(int p0, boolean p1);

    public abstract java.util.List getListByGroupIdAndLivePlatform(int p0, int p1, boolean p2);

    public abstract Integer getMaxOrder();

    public abstract java.util.List getTypeGroup();

    public abstract java.util.List getTypeGroup(int p0);

    public abstract long insert(com.yunke.home.model.db.table.InteractionMaterialEntity p0);

    public abstract void rename(long p0, String p1);

    public abstract void update(com.yunke.home.model.db.table.InteractionMaterialEntity p0);
}
