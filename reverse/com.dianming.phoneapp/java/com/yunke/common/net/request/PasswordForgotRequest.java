package com.yunke.common.net.request;
public class PasswordForgotRequest implements com.yunke.common.net.request.Body {
    String password;
    String phone;
    String ycode;

    public PasswordForgotRequest(String p1, String p2, String p3)
    {
        this.phone = p1;
        this.ycode = p2;
        this.password = p3;
        return;
    }
}
