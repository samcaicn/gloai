package com.yunke.common.net.entity;
public class BindCompanyEntity implements x2.b {
    private String bindState;
    private String company;
    private String companyCode;
    private String userId;

    public BindCompanyEntity()
    {
        return;
    }

    public String getBindState()
    {
        return this.bindState;
    }

    public String getCompany()
    {
        return this.company;
    }

    public String getCompanyCode()
    {
        return this.companyCode;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public void setBindState(String p1)
    {
        this.bindState = p1;
        return;
    }

    public void setCompany(String p1)
    {
        this.company = p1;
        return;
    }

    public void setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }
}
