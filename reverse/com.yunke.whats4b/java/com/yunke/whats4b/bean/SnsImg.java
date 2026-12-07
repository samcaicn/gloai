package com.yunke.whats4b.bean;
public class SnsImg {
    String createTime;
    String owner;
    String snsId;
    String status;
    String url;

    public SnsImg()
    {
        return;
    }

    public SnsImg(String p1, String p2, String p3, String p4, String p5)
    {
        this.owner = p1;
        this.snsId = p2;
        this.createTime = p3;
        this.url = p4;
        this.status = p5;
        return;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getOwner()
    {
        return this.owner;
    }

    public String getSnsId()
    {
        return this.snsId;
    }

    public String getStatus()
    {
        return this.status;
    }

    public String getUrl()
    {
        return this.url;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setOwner(String p1)
    {
        this.owner = p1;
        return;
    }

    public void setSnsId(String p1)
    {
        this.snsId = p1;
        return;
    }

    public void setStatus(String p1)
    {
        this.status = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }
}
