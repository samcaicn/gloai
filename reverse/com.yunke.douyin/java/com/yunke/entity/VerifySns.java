package com.yunke.entity;
public class VerifySns {
    String md5;
    String owner;
    String snsId;
    String timestamp;

    public VerifySns()
    {
        return;
    }

    public VerifySns(String p1, String p2, String p3, String p4)
    {
        this.md5 = p1;
        this.snsId = p2;
        this.owner = p3;
        this.timestamp = p4;
        return;
    }

    public String getMd5()
    {
        return this.md5;
    }

    public String getOwner()
    {
        return this.owner;
    }

    public String getSnsId()
    {
        return this.snsId;
    }

    public String getTimestamp()
    {
        return this.timestamp;
    }

    public void setMd5(String p1)
    {
        this.md5 = p1;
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

    public void setTimestamp(String p1)
    {
        this.timestamp = p1;
        return;
    }
}
