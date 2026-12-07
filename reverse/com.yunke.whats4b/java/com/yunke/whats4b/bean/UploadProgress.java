package com.yunke.whats4b.bean;
public class UploadProgress {
    String upHistory;
    String upNow;
    String wxId;

    public UploadProgress()
    {
        return;
    }

    public UploadProgress(String p1, String p2, String p3)
    {
        this.wxId = p1;
        this.upNow = p2;
        this.upHistory = p3;
        return;
    }

    public String getUpHistory()
    {
        return this.upHistory;
    }

    public String getUpNow()
    {
        return this.upNow;
    }

    public String getWxId()
    {
        return this.wxId;
    }

    public void setUpHistory(String p1)
    {
        this.upHistory = p1;
        return;
    }

    public void setUpNow(String p1)
    {
        this.upNow = p1;
        return;
    }

    public void setWxId(String p1)
    {
        this.wxId = p1;
        return;
    }
}
