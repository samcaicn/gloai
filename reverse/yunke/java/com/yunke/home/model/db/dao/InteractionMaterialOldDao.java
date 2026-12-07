package com.yunke.home.model.db.dao;
public interface InteractionMaterialOldDao {

    public abstract void deleteAll();

    public abstract java.util.List getList();

    public abstract long insert(com.yunke.home.model.db.table.InteractionMaterialOldEntity p0);

    public abstract void update(com.yunke.home.model.db.table.InteractionMaterialOldEntity p0);
}
