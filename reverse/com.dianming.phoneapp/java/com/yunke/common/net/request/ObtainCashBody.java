package com.yunke.common.net.request;
public class ObtainCashBody implements com.yunke.common.net.request.Body {
    private long amount;
    private String appId;
    private String openId;

    public ObtainCashBody()
    {
        return;
    }

    public com.yunke.common.net.request.ObtainCashBody amount(long p1)
    {
        this.amount = p1;
        return this;
    }

    public com.yunke.common.net.request.ObtainCashBody appId(String p1)
    {
        this.appId = p1;
        return this;
    }

    public com.yunke.common.net.request.ObtainCashBody openId(String p1)
    {
        this.openId = p1;
        return this;
    }
}
