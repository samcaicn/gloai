package com.yunke.whats4b.bean;
public class WeChatReuploadTime {
    String endTime;
    int isForce;
    String startTime;
    String wxid;

    public WeChatReuploadTime()
    {
        return;
    }

    public WeChatReuploadTime(String p1, String p2, String p3, int p4)
    {
        this.wxid = p1;
        this.startTime = p2;
        this.endTime = p3;
        this.isForce = p4;
        return;
    }

    public String getEndTime()
    {
        return this.endTime;
    }

    public int getIsForce()
    {
        return this.isForce;
    }

    public String getStartTime()
    {
        return this.startTime;
    }

    public String getWxid()
    {
        return this.wxid;
    }

    public void setEndTime(String p1)
    {
        this.endTime = p1;
        return;
    }

    public void setIsForce(int p1)
    {
        this.isForce = p1;
        return;
    }

    public void setStartTime(String p1)
    {
        this.startTime = p1;
        return;
    }

    public void setWxid(String p1)
    {
        this.wxid = p1;
        return;
    }
}
