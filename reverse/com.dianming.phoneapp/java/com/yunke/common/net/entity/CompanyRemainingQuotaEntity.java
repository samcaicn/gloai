package com.yunke.common.net.entity;
public class CompanyRemainingQuotaEntity implements x2.b {
    private java.util.List businessPoints;
    private String companyCode;
    private String companyId;
    private String companyName;
    private int companyType;
    private String lastRechargeTime;
    private String totalRemainingPoints;

    public CompanyRemainingQuotaEntity()
    {
        return;
    }

    public java.util.List getBusinessPoints()
    {
        return this.businessPoints;
    }

    public String getCompanyCode()
    {
        return this.companyCode;
    }

    public String getCompanyId()
    {
        return this.companyId;
    }

    public String getCompanyName()
    {
        return this.companyName;
    }

    public int getCompanyType()
    {
        return this.companyType;
    }

    public String getLastRechargeTime()
    {
        return this.lastRechargeTime;
    }

    public String getTotalRemainingPoints()
    {
        return this.totalRemainingPoints;
    }

    public void setBusinessPoints(java.util.List p1)
    {
        this.businessPoints = p1;
        return;
    }

    public void setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return;
    }

    public void setCompanyId(String p1)
    {
        this.companyId = p1;
        return;
    }

    public void setCompanyName(String p1)
    {
        this.companyName = p1;
        return;
    }

    public void setCompanyType(int p1)
    {
        this.companyType = p1;
        return;
    }

    public void setLastRechargeTime(String p1)
    {
        this.lastRechargeTime = p1;
        return;
    }

    public void setTotalRemainingPoints(String p1)
    {
        this.totalRemainingPoints = p1;
        return;
    }
}
