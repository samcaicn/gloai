package com.yunke.entity;
public class YunkeStringArrayEntity extends com.yunke.entity.YunkeStatusEntity {
    private String[] data;

    public YunkeStringArrayEntity()
    {
        return;
    }

    public String[] getData()
    {
        return this.data;
    }

    public void setData(String[] p1)
    {
        this.data = p1;
        return;
    }
}
