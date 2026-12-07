package com.yunke.common.net.entity;
public class SocketBaseEntity {
    String pushType;

    public SocketBaseEntity()
    {
        return;
    }

    public String getPushType()
    {
        return this.pushType;
    }

    public void setPushType(String p1)
    {
        this.pushType = p1;
        return;
    }
}
