package com.yunke.common.net.request;
public class AuthLoginBody implements com.yunke.common.net.request.Body {
    private String appId;
    private String authType;
    private String channelId;
    private String code;
    private String device;
    private String loginType;
    private String platform;
    private String sign;
    private String version;

    public AuthLoginBody()
    {
        return;
    }

    public com.yunke.common.net.request.AuthLoginBody appId(String p1)
    {
        this.appId = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthLoginBody authType(String p1)
    {
        this.authType = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthLoginBody channelId(String p1)
    {
        this.channelId = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthLoginBody code(String p1)
    {
        this.code = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthLoginBody device(String p1)
    {
        this.device = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthLoginBody loginType(String p1)
    {
        this.loginType = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthLoginBody platform(String p1)
    {
        this.platform = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthLoginBody sign(String p1)
    {
        this.sign = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthLoginBody version(String p1)
    {
        this.version = p1;
        return this;
    }
}
