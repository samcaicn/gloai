package com.yunke.entity;
public class Verify {
    String md5;
    String msgSvrId;
    String owner;

    public Verify()
    {
        return;
    }

    public Verify(String p1, String p2, String p3)
    {
        this.owner = p1;
        this.md5 = p2;
        this.msgSvrId = p3;
        return;
    }

    public String getMd5()
    {
        return this.md5;
    }

    public String getMsgSvrId()
    {
        return this.msgSvrId;
    }

    public String getOwner()
    {
        return this.owner;
    }

    public void setMd5(String p1)
    {
        this.md5 = p1;
        return;
    }

    public void setMsgSvrId(String p1)
    {
        this.msgSvrId = p1;
        return;
    }

    public void setOwner(String p1)
    {
        this.owner = p1;
        return;
    }
}
