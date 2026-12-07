package com.yunke.common.net.request;
public class LoginBody implements com.yunke.common.net.request.Body {
    private String device;
    private String imei;
    private String net;
    private String password;
    private String phone;
    private String platform;
    private String version;
    private String yCode;

    public LoginBody()
    {
        return;
    }

    public com.yunke.common.net.request.LoginBody device(String p1)
    {
        this.device = p1;
        return this;
    }

    public com.yunke.common.net.request.LoginBody imei(String p1)
    {
        this.imei = p1;
        return this;
    }

    public com.yunke.common.net.request.LoginBody net(String p1)
    {
        this.net = p1;
        return this;
    }

    public com.yunke.common.net.request.LoginBody password(String p1)
    {
        this.password = p1;
        return this;
    }

    public com.yunke.common.net.request.LoginBody phone(String p1)
    {
        this.phone = p1;
        return this;
    }

    public com.yunke.common.net.request.LoginBody platform(String p1)
    {
        this.platform = p1;
        return this;
    }

    public com.yunke.common.net.request.LoginBody version(String p1)
    {
        this.version = p1;
        return this;
    }

    public com.yunke.common.net.request.LoginBody yCode(String p1)
    {
        this.yCode = p1;
        return this;
    }
}
