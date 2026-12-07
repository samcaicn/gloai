package com.yunke.common.net.entity;
public class ObtainCashEntity implements x2.b {
    private long amount;
    private String createdTime;
    private String payStatus;

    public ObtainCashEntity()
    {
        return;
    }

    public long getAmount()
    {
        return this.amount;
    }

    public String getCreatedTime()
    {
        return this.createdTime;
    }

    public String getPayStatus()
    {
        return this.payStatus;
    }

    public void setAmount(long p1)
    {
        this.amount = p1;
        return;
    }

    public void setCreatedTime(String p1)
    {
        this.createdTime = p1;
        return;
    }

    public void setPayStatus(String p1)
    {
        this.payStatus = p1;
        return;
    }
}
