package com.yunke.common.net.entity;
public class SyncTimeFriendDataListEntity extends com.yunke.entity.YunkeStatusEntity {
    private java.util.List data;
    private Long syncTime;

    public SyncTimeFriendDataListEntity()
    {
        return;
    }

    public java.util.List getData()
    {
        return this.data;
    }

    public Long getSyncTime()
    {
        return this.syncTime;
    }

    public void setData(java.util.List p1)
    {
        this.data = p1;
        return;
    }

    public void setSyncTime(Long p1)
    {
        this.syncTime = p1;
        return;
    }
}
