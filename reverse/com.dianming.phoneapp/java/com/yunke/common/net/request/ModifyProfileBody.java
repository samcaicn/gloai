package com.yunke.common.net.request;
public class ModifyProfileBody implements com.yunke.common.net.request.Body {
    private String companyCode;
    private String newPassword;
    private String oldPassword;
    private String userId;

    public ModifyProfileBody()
    {
        return;
    }

    public com.yunke.common.net.request.ModifyProfileBody companyCode(String p1)
    {
        this.companyCode = p1;
        return this;
    }

    public com.yunke.common.net.request.ModifyProfileBody newPassword(String p1)
    {
        this.newPassword = p1;
        return this;
    }

    public com.yunke.common.net.request.ModifyProfileBody oldPassword(String p1)
    {
        this.oldPassword = p1;
        return this;
    }

    public com.yunke.common.net.request.ModifyProfileBody userId(String p1)
    {
        this.userId = p1;
        return this;
    }
}
