package com.yunke.common.net.request;
public class SwitchUserBody implements com.yunke.common.net.request.Body {
    private String companyCode;
    private String loginType;
    private String targetUseId;
    private boolean updateDefaultSubject;

    public SwitchUserBody()
    {
        return;
    }

    public com.yunke.common.net.request.SwitchUserBody companyCode(String p1)
    {
        this.companyCode = p1;
        return this;
    }

    public com.yunke.common.net.request.SwitchUserBody loginType(String p1)
    {
        this.loginType = p1;
        return this;
    }

    public com.yunke.common.net.request.SwitchUserBody targetUseId(String p1)
    {
        this.targetUseId = p1;
        return this;
    }

    public com.yunke.common.net.request.SwitchUserBody updateDefaultSubject(boolean p1)
    {
        this.updateDefaultSubject = p1;
        return this;
    }
}
