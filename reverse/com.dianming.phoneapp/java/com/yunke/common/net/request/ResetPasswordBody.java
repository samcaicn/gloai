package com.yunke.common.net.request;
public class ResetPasswordBody implements com.yunke.common.net.request.Body {
    private String companyCode;
    private String newPassword;
    private String oldPassword;
    private String userId;

    public ResetPasswordBody()
    {
        return;
    }

    public com.yunke.common.net.request.ResetPasswordBody companyCode(String p1)
    {
        this.companyCode = p1;
        return this;
    }

    public com.yunke.common.net.request.ResetPasswordBody newPassword(String p1)
    {
        this.newPassword = p1;
        return this;
    }

    public com.yunke.common.net.request.ResetPasswordBody oldPassword(String p1)
    {
        this.oldPassword = p1;
        return this;
    }

    public com.yunke.common.net.request.ResetPasswordBody userId(String p1)
    {
        this.userId = p1;
        return this;
    }
}
