package com.yunke.home.model.db.dao;
public interface VideoMaterialDao {

    public abstract long addVideoMaterial(com.yunke.home.model.db.table.VideoMaterialEntity p0);

    public abstract void changeVideoMaterialName(String p0, int p1);

    public abstract void deleteVideoMaterial(int p0);

    public abstract void deleteVideoMaterialFromGroup(int p0);

    public abstract com.yunke.home.model.db.table.VideoMaterialEntity findVideoMaterial(int p0, String p1);

    public abstract java.util.List getVideoMaterial(int p0, int p1, int p2);

    public abstract java.util.List getVideoMaterial(java.util.List p0);

    public abstract java.util.List getVideoMaterialList();

    public abstract java.util.List getVideoMaterialListByGroup(int p0);

    public abstract Integer hasFile(String p0, int p1);

    public abstract Integer hasFileByGroupId(String p0, int p1);

    public abstract Integer isExist(int p0);

    public abstract void updateFilePath(String p0, int p1);

    public abstract void updateOrder(int p0, int p1);
}
