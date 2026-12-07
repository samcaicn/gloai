package com.yunke.repository.db.dao;
public interface XHSAvatarDao {

    public abstract void delAll();

    public abstract void insertAvatar(com.yunke.repository.db.table.XHSAvatarModel p0);

    public abstract com.yunke.repository.db.table.XHSAvatarModel queryAvatarByImgPath(String p0);

    public abstract com.yunke.repository.db.table.XHSAvatarModel queryAvatarPathByTiktokId(String p0);

    public abstract java.util.List queryAvatarPathByTiktokId();

    public abstract void updateAvatar(com.yunke.repository.db.table.XHSAvatarModel p0);
}
