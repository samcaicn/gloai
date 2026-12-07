package com.yunke.whats4b.bean;
public class WhatsAppLoginUser {
    private String bindPhone;
    private long lastChatTime;
    private String name;
    private String uid;

    public WhatsAppLoginUser()
    {
        return;
    }

    public WhatsAppLoginUser(String p1, String p2, String p3, long p4)
    {
        this.uid = p1;
        this.name = p2;
        this.bindPhone = p3;
        this.lastChatTime = p4;
        return;
    }

    public String getBindPhone()
    {
        return this.bindPhone;
    }

    public long getLastChatTime()
    {
        return this.lastChatTime;
    }

    public String getName()
    {
        return this.name;
    }

    public String getUid()
    {
        return this.uid;
    }

    public void setBindPhone(String p1)
    {
        this.bindPhone = p1;
        return;
    }

    public void setLastChatTime(long p1)
    {
        this.lastChatTime = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setUid(String p1)
    {
        this.uid = p1;
        return;
    }
}
