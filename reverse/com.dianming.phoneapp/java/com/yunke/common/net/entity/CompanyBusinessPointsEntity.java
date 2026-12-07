package com.yunke.common.net.entity;
public class CompanyBusinessPointsEntity implements x2.b {
    private String businessId;
    private String businessName;
    private String businessShortCode;
    private String remainingPoints;

    public CompanyBusinessPointsEntity()
    {
        return;
    }

    public String getBusinessId()
    {
        return this.businessId;
    }

    public String getBusinessName()
    {
        return this.businessName;
    }

    public String getBusinessShortCode()
    {
        return this.businessShortCode;
    }

    public String getRemainingPoints()
    {
        return this.remainingPoints;
    }

    public void setBusinessId(String p1)
    {
        this.businessId = p1;
        return;
    }

    public void setBusinessName(String p1)
    {
        this.businessName = p1;
        return;
    }

    public void setBusinessShortCode(String p1)
    {
        this.businessShortCode = p1;
        return;
    }

    public void setRemainingPoints(String p1)
    {
        this.remainingPoints = p1;
        return;
    }
}
