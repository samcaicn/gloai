package com.yunke.common.net.request;
public class FlashLoginBody implements com.yunke.common.net.request.Body {
    String accessToken;
    String appId;
    String appVersion;
    String device;
    String loginType;
    String platform;
    String version;

    public FlashLoginBody(String p2)
    {
        this.version = "2.3.0.1";
        this.platform = "android";
        this.appVersion = com.yunke.common.utils.g.g();
        this.loginType = com.yunke.common.i.c().l();
        this.device = com.yunke.common.utils.g.h();
        this.accessToken = p2;
        return;
    }

    public com.yunke.common.net.request.FlashLoginBody accessToken(String p1)
    {
        this.accessToken = p1;
        return this;
    }

    public com.yunke.common.net.request.FlashLoginBody appId(String p1)
    {
        this.appId = p1;
        return this;
    }

    public com.yunke.common.net.request.FlashLoginBody appVersion(String p1)
    {
        this.appVersion = p1;
        return this;
    }

    public com.yunke.common.net.request.FlashLoginBody device(String p1)
    {
        this.device = p1;
        return this;
    }

    public com.yunke.common.net.request.FlashLoginBody loginType(String p1)
    {
        this.loginType = p1;
        return this;
    }

    public com.yunke.common.net.request.FlashLoginBody platform(String p1)
    {
        this.platform = p1;
        return this;
    }

    public com.yunke.common.net.request.FlashLoginBody version(String p1)
    {
        this.version = p1;
        return this;
    }
}
