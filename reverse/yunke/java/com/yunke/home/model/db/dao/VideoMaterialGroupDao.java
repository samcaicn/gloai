package com.yunke.home.model.db.dao;
public interface VideoMaterialGroupDao {

    public abstract long addVideoMaterialGroup(com.yunke.home.model.db.table.VideoMaterialGroupEntity p0);

    public abstract void deleteVideoMaterialGroup(int p0);

    public abstract java.util.List getAll();

    public abstract java.util.List getAllVideoMaterialGroup(int p0, int p1);

    public abstract com.yunke.home.model.db.table.VideoMaterialGroupEntity getVideoMaterialGroup(int p0);

    public abstract Integer getVideoMaterialGroupFromName(String p0);

    public abstract java.util.List searchVideoMaterialGroup(String p0, int p1, int p2);

    public abstract void updateGroup(int p0, int p1, long p2);

    public abstract void updateVideoMaterialGroupName(String p0, int p1);
}
