package com.yunke.common.net.entity;
public class CurrentDateWxidEntity {
    private Long currentDate;
    private String wxAlias;
    private String wxId;

    public CurrentDateWxidEntity()
    {
        return;
    }

    public Long getCurrentDate()
    {
        return this.currentDate;
    }

    public String getWxAlias()
    {
        return this.wxAlias;
    }

    public String getWxId()
    {
        return this.wxId;
    }

    public void setCurrentDate(Long p1)
    {
        this.currentDate = p1;
        return;
    }

    public void setWxAlias(String p1)
    {
        this.wxAlias = p1;
        return;
    }

    public void setWxId(String p1)
    {
        this.wxId = p1;
        return;
    }
}
