package com.yunke.home.model.db.dao;
public interface CommentMaterialDao {

    public abstract void deleteAll();

    public abstract void deleteById(int p0);

    public abstract java.util.List getAll();

    public abstract java.util.List getEntities(int p0, int p1);

    public abstract void insert(com.yunke.home.model.db.table.CommentMaterialEntity p0);

    public abstract void insertInteraction(com.yunke.home.model.db.table.InteractionMaterialEntity p0);

    public abstract void rename(int p0, String p1);

    public abstract java.util.List search(String p0, int p1, int p2);
}
