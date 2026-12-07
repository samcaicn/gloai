package com.yunke.common.net.request;
public class ModifyPhoneBody implements com.yunke.common.net.request.Body {
    private String phone;
    private String yCode;

    public ModifyPhoneBody()
    {
        return;
    }

    public com.yunke.common.net.request.ModifyPhoneBody phone(String p1)
    {
        this.phone = p1;
        return this;
    }

    public com.yunke.common.net.request.ModifyPhoneBody yCode(String p1)
    {
        this.yCode = p1;
        return this;
    }
}
