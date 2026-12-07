package com.yunke.common.net.entity;
public class DataStringEntity extends com.yunke.entity.YunkeStatusEntity {
    private String data;

    public DataStringEntity()
    {
        return;
    }

    public String getData()
    {
        return this.data;
    }

    public com.yunke.common.net.entity.DataStringEntity setData(String p1)
    {
        this.data = p1;
        return this;
    }
}
