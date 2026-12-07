package com.yunke.common.net.request;
public class AuthBindPhoneBody implements com.yunke.common.net.request.Body {
    private String authType;
    private String channelId;
    private String code;
    private String device;
    private String loginType;
    private String openId;
    private String openToken;
    private String phone;
    private String platform;
    private String sign;
    private String smsCode;
    private String smsCodeType;
    private String version;

    public AuthBindPhoneBody()
    {
        return;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody authType(String p1)
    {
        this.authType = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody channelId(String p1)
    {
        this.channelId = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody code(String p1)
    {
        this.code = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody device(String p1)
    {
        this.device = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody loginType(String p1)
    {
        this.loginType = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody openId(String p1)
    {
        this.openId = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody openToken(String p1)
    {
        this.openToken = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody phone(String p1)
    {
        this.phone = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody platform(String p1)
    {
        this.platform = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody sign(String p1)
    {
        this.sign = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody smsCode(String p1)
    {
        this.smsCode = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody smsCodeType(String p1)
    {
        this.smsCodeType = p1;
        return this;
    }

    public com.yunke.common.net.request.AuthBindPhoneBody version(String p1)
    {
        this.version = p1;
        return this;
    }
}
