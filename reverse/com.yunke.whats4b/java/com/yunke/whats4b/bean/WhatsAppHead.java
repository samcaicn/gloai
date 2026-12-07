package com.yunke.whats4b.bean;
public class WhatsAppHead {
    public long headTime;
    public boolean headUpload;
    public String uid;

    public WhatsAppHead()
    {
        return;
    }

    public WhatsAppHead(String p1, long p2, boolean p4)
    {
        this.uid = p1;
        this.headTime = p2;
        this.headUpload = p4;
        return;
    }

    public long getHeadTime()
    {
        return this.headTime;
    }

    public String getUid()
    {
        return this.uid;
    }

    public boolean isHeadUpload()
    {
        return this.headUpload;
    }

    public void setHeadTime(long p1)
    {
        this.headTime = p1;
        return;
    }

    public void setHeadUpload(boolean p1)
    {
        this.headUpload = p1;
        return;
    }

    public void setUid(String p1)
    {
        this.uid = p1;
        return;
    }
}
