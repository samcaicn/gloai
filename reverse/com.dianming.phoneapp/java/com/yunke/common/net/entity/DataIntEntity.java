package com.yunke.common.net.entity;
public class DataIntEntity extends com.yunke.entity.YunkeStatusEntity {
    private int data;

    public DataIntEntity()
    {
        return;
    }

    public int getData()
    {
        return this.data;
    }

    public com.yunke.common.net.entity.DataIntEntity setData(int p1)
    {
        this.data = p1;
        return this;
    }
}
