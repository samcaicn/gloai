package com.yunke.common.net.request;
public class RevisePhoneBody implements com.yunke.common.net.request.Body {
    private String phone;
    private String yCode;

    public RevisePhoneBody()
    {
        return;
    }

    public com.yunke.common.net.request.RevisePhoneBody phone(String p1)
    {
        this.phone = p1;
        return this;
    }

    public com.yunke.common.net.request.RevisePhoneBody yCode(String p1)
    {
        this.yCode = p1;
        return this;
    }
}
