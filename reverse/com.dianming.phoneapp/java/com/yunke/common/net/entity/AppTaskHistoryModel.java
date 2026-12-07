package com.yunke.common.net.entity;
public class AppTaskHistoryModel {
    private int count;
    private com.yunke.common.net.entity.AppTaskHistoryInfoModel info;
    private String type;

    public AppTaskHistoryModel()
    {
        return;
    }

    public int getCount()
    {
        return this.count;
    }

    public com.yunke.common.net.entity.AppTaskHistoryInfoModel getInfo()
    {
        return this.info;
    }

    public String getType()
    {
        return this.type;
    }

    public void setCount(int p1)
    {
        this.count = p1;
        return;
    }

    public void setInfo(com.yunke.common.net.entity.AppTaskHistoryInfoModel p1)
    {
        this.info = p1;
        return;
    }

    public void setType(String p1)
    {
        this.type = p1;
        return;
    }
}
