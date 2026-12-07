package com.yunke.common.net.entity;
public class ApplyBindCompanyEntity implements x2.b {
    private String applyId;
    private String applyTime;
    private String applyType;
    private String bindState;
    private String companyCode;
    private int isSyncCustomer;
    private String remark;
    private String userId;

    public ApplyBindCompanyEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.ApplyBindCompanyEntity applyId(String p1)
    {
        this.applyId = p1;
        return this;
    }

    public com.yunke.common.net.entity.ApplyBindCompanyEntity applyTime(String p1)
    {
        this.applyTime = p1;
        return this;
    }

    public com.yunke.common.net.entity.ApplyBindCompanyEntity bindState(String p1)
    {
        this.bindState = p1;
        return this;
    }

    public com.yunke.common.net.entity.ApplyBindCompanyEntity companyCode(String p1)
    {
        this.companyCode = p1;
        return this;
    }

    public String getApplyId()
    {
        return this.applyId;
    }

    public String getApplyTime()
    {
        return this.applyTime;
    }

    public String getApplyType()
    {
        return this.applyType;
    }

    public String getBindState()
    {
        return this.bindState;
    }

    public String getCompanyCode()
    {
        return this.companyCode;
    }

    public int getIsSyncCustomer()
    {
        return this.isSyncCustomer;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public com.yunke.common.net.entity.ApplyBindCompanyEntity isSyncCustomer(int p1)
    {
        this.isSyncCustomer = p1;
        return this;
    }

    public com.yunke.common.net.entity.ApplyBindCompanyEntity remark(String p1)
    {
        this.remark = p1;
        return this;
    }

    public void setApplyId(String p1)
    {
        this.applyId = p1;
        return;
    }

    public void setApplyTime(String p1)
    {
        this.applyTime = p1;
        return;
    }

    public void setApplyType(String p1)
    {
        this.applyType = p1;
        return;
    }

    public void setBindState(String p1)
    {
        this.bindState = p1;
        return;
    }

    public void setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return;
    }

    public void setIsSyncCustomer(int p1)
    {
        this.isSyncCustomer = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public com.yunke.common.net.entity.ApplyBindCompanyEntity userId(String p1)
    {
        this.userId = p1;
        return this;
    }
}
