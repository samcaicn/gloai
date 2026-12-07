package com.yunke.common.net.request;
public class RegistBody implements com.yunke.common.net.request.Body {
    private String channelId;
    private String companyName;
    private String device;
    private String imei;
    private String net;
    private String password;
    private String phone;
    private String platform;
    private String type;
    private String version;
    private String yCode;

    public RegistBody()
    {
        return;
    }

    public com.yunke.common.net.request.RegistBody channelId(String p1)
    {
        this.channelId = p1;
        return this;
    }

    public com.yunke.common.net.request.RegistBody companyName(String p1)
    {
        this.companyName = p1;
        return this;
    }

    public com.yunke.common.net.request.RegistBody device(String p1)
    {
        this.device = p1;
        return this;
    }

    public com.yunke.common.net.request.RegistBody imei(String p1)
    {
        this.imei = p1;
        return this;
    }

    public com.yunke.common.net.request.RegistBody net(String p1)
    {
        this.net = p1;
        return this;
    }

    public com.yunke.common.net.request.RegistBody password(String p1)
    {
        this.password = p1;
        return this;
    }

    public com.yunke.common.net.request.RegistBody phone(String p1)
    {
        this.phone = p1;
        return this;
    }

    public com.yunke.common.net.request.RegistBody platform(String p1)
    {
        this.platform = p1;
        return this;
    }

    public com.yunke.common.net.request.RegistBody type(String p1)
    {
        this.type = p1;
        return this;
    }

    public com.yunke.common.net.request.RegistBody version(String p1)
    {
        this.version = p1;
        return this;
    }

    public com.yunke.common.net.request.RegistBody yCode(String p1)
    {
        this.yCode = p1;
        return this;
    }
}
