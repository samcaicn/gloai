package com.yunke.common.net.entity;
public class VIdeoDecodeEntity implements x2.b {
    com.yunke.common.net.entity.VIdeoDecodeEntity$VideoDecodeDataEntity data;
    int retCode;
    String retDesc;

    public VIdeoDecodeEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.VIdeoDecodeEntity$VideoDecodeDataEntity getData()
    {
        return this.data;
    }

    public int getRetCode()
    {
        return this.retCode;
    }

    public String getRetDesc()
    {
        return this.retDesc;
    }

    public void setData(com.yunke.common.net.entity.VIdeoDecodeEntity$VideoDecodeDataEntity p1)
    {
        this.data = p1;
        return;
    }

    public void setRetCode(int p1)
    {
        this.retCode = p1;
        return;
    }

    public void setRetDesc(String p1)
    {
        this.retDesc = p1;
        return;
    }
}
