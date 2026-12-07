package com.yunke.common.net.request;
public class CheckPhoneBody implements com.yunke.common.net.request.Body {
    private String phone;

    public CheckPhoneBody()
    {
        return;
    }

    public com.yunke.common.net.request.CheckPhoneBody phone(String p1)
    {
        this.phone = p1;
        return this;
    }
}
