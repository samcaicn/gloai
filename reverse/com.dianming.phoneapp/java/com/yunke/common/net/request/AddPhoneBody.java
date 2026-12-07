package com.yunke.common.net.request;
public class AddPhoneBody implements com.yunke.common.net.request.Body {
    private String phone;

    public AddPhoneBody()
    {
        return;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public com.yunke.common.net.request.AddPhoneBody setPhone(String p1)
    {
        this.phone = p1;
        return this;
    }
}
