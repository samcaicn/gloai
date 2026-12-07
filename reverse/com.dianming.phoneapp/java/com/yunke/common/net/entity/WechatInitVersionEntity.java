package com.yunke.common.net.entity;
public class WechatInitVersionEntity {
    private boolean highVersion;
    private int initType;
    private String wechatVersion;

    public WechatInitVersionEntity()
    {
        return;
    }

    public int getInitType()
    {
        return this.initType;
    }

    public String getWechatVersion()
    {
        return this.wechatVersion;
    }

    public boolean isHighVersion()
    {
        return this.highVersion;
    }

    public void setHighVersion(boolean p1)
    {
        this.highVersion = p1;
        return;
    }

    public void setInitType(int p1)
    {
        this.initType = p1;
        return;
    }

    public void setWechatVersion(String p1)
    {
        this.wechatVersion = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("WechatInitVersionEntity{highVersion=");
        v0_1.append(this.highVersion);
        v0_1.append(", wechatVersion=\'");
        v0_1.append(this.wechatVersion);
        v0_1.append(39);
        v0_1.append(", initType=");
        v0_1.append(this.initType);
        v0_1.append(125);
        return v0_1.toString();
    }
}
