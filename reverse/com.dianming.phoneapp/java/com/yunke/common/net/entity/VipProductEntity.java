package com.yunke.common.net.entity;
public class VipProductEntity {
    private String bounsText;
    private long fee;
    private String id;
    private String name;
    private String remark;

    public VipProductEntity()
    {
        return;
    }

    public String getBounsText()
    {
        return this.bounsText;
    }

    public long getFee()
    {
        return this.fee;
    }

    public String getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public void setBounsText(String p1)
    {
        this.bounsText = p1;
        return;
    }

    public void setFee(long p1)
    {
        this.fee = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }
}
