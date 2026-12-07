package com.yunke.whats4b.bean;
public class WhatsAppFriend {
    private long headTime;
    private String name;
    private String number;
    private String uid;

    public WhatsAppFriend()
    {
        return;
    }

    public WhatsAppFriend(String p1, String p2, String p3, long p4)
    {
        this.uid = p1;
        this.name = p2;
        this.number = p3;
        this.headTime = p4;
        return;
    }

    public long getHeadTime()
    {
        return this.headTime;
    }

    public String getName()
    {
        return this.name;
    }

    public String getNumber()
    {
        return this.number;
    }

    public String getUid()
    {
        return this.uid;
    }

    public void setHeadTime(long p1)
    {
        this.headTime = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setNumber(String p1)
    {
        this.number = p1;
        return;
    }

    public void setUid(String p1)
    {
        this.uid = p1;
        return;
    }
}
