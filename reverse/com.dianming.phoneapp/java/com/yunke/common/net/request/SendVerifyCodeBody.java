package com.yunke.common.net.request;
public class SendVerifyCodeBody implements com.yunke.common.net.request.Body {
    private String phone;
    private String security;
    private String type;

    public SendVerifyCodeBody()
    {
        return;
    }

    public com.yunke.common.net.request.SendVerifyCodeBody phone(String p1)
    {
        this.phone = p1;
        return this;
    }

    public com.yunke.common.net.request.SendVerifyCodeBody security(String p1)
    {
        this.security = p1;
        return this;
    }

    public com.yunke.common.net.request.SendVerifyCodeBody type(String p1)
    {
        this.type = p1;
        return this;
    }
}
