package com.yunke.common.net.entity;
public class OnlineStatusEntity {
    private String WXZ_NETTY;
    private String appId;
    private String companyCode;
    private String userId;

    public OnlineStatusEntity()
    {
        this.appId = "weixiaozhu";
        this.WXZ_NETTY = "USER_ONLINE_STATUS";
        return;
    }

    public String getAppId()
    {
        return this.appId;
    }

    public String getCompanyCode()
    {
        return this.companyCode;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public String getWXZ_NETTY()
    {
        return this.WXZ_NETTY;
    }

    public void setAppId(String p1)
    {
        this.appId = p1;
        return;
    }

    public void setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public void setWXZ_NETTY(String p1)
    {
        this.WXZ_NETTY = p1;
        return;
    }
}
