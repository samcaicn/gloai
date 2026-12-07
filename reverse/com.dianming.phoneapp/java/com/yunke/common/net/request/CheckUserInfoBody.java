package com.yunke.common.net.request;
public class CheckUserInfoBody implements com.yunke.common.net.request.Body {
    private String account;
    private String method;
    private String passwd;
    private Boolean passwdEncrypt;
    private String scope;
    private String smsCode;

    public CheckUserInfoBody()
    {
        return;
    }

    public com.yunke.common.net.request.CheckUserInfoBody account(String p1)
    {
        this.account = p1;
        return this;
    }

    public com.yunke.common.net.request.CheckUserInfoBody method(String p1)
    {
        this.method = p1;
        return this;
    }

    public com.yunke.common.net.request.CheckUserInfoBody passwd(String p1)
    {
        this.passwd = p1;
        return this;
    }

    public com.yunke.common.net.request.CheckUserInfoBody passwdEncrypt(Boolean p1)
    {
        this.passwdEncrypt = p1;
        return this;
    }

    public com.yunke.common.net.request.CheckUserInfoBody scope(String p1)
    {
        this.scope = p1;
        return this;
    }

    public com.yunke.common.net.request.CheckUserInfoBody smsCode(String p1)
    {
        this.smsCode = p1;
        return this;
    }
}
