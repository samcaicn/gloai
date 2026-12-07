package com.yunke.common.net.request;
public class SendCodeBody implements com.yunke.common.net.request.Body {
    private String phone;
    private String security;
    private String type;

    public SendCodeBody()
    {
        return;
    }

    public com.yunke.common.net.request.SendCodeBody phone(String p1)
    {
        this.phone = p1;
        return this;
    }

    public com.yunke.common.net.request.SendCodeBody security(String p1)
    {
        this.security = p1;
        return this;
    }

    public com.yunke.common.net.request.SendCodeBody type(String p1)
    {
        this.type = p1;
        return this;
    }
}
