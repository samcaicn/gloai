package com.yunke.repository.db.dao;
public interface TokerTiktokAvatarDao {

    public abstract void delAll();

    public abstract void insertAvatar(com.yunke.repository.db.table.TokerTiktokAvatarModel p0);

    public abstract com.yunke.repository.db.table.TokerTiktokAvatarModel queryAvatarByImgPath(String p0);

    public abstract com.yunke.repository.db.table.TokerTiktokAvatarModel queryAvatarPathByTiktokId(String p0);

    public abstract java.util.List queryAvatarPathByTiktokId();

    public abstract void updateAvatar(com.yunke.repository.db.table.TokerTiktokAvatarModel p0);
}
