package com.yunke.common.net.entity;
public class WxPayEntity implements x2.b {
    public String appid;
    public String noncestr;
    public String partnerid;
    public String prepayid;
    public String sign;
    public String timestamp;

    public WxPayEntity()
    {
        return;
    }

    public String getAppid()
    {
        return this.appid;
    }

    public String getNoncestr()
    {
        return this.noncestr;
    }

    public String getPartnerid()
    {
        return this.partnerid;
    }

    public String getPrepayid()
    {
        return this.prepayid;
    }

    public String getSign()
    {
        return this.sign;
    }

    public String getTimestamp()
    {
        return this.timestamp;
    }
}
