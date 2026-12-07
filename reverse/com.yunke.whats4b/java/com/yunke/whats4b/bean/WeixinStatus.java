package com.yunke.whats4b.bean;
public class WeixinStatus {
    public int status;
    public String wid;

    public WeixinStatus()
    {
        return;
    }

    public WeixinStatus(String p1, int p2)
    {
        this.wid = p1;
        this.status = p2;
        return;
    }

    public int getStatus()
    {
        return this.status;
    }

    public String getWid()
    {
        return this.wid;
    }

    public void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public void setWid(String p1)
    {
        this.wid = p1;
        return;
    }
}
