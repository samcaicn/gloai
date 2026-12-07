package com.yunke.common.net.entity.redenvelopes;
public class RedEnvelopeMoneyEntity implements x2.b {
    private long amount;
    private long balance;
    private long createTime;
    private String extendId;
    private int flowingType;
    private String id;
    private String mobile;
    private long updateTime;
    private String userId;

    public RedEnvelopeMoneyEntity()
    {
        return;
    }

    public long getAmount()
    {
        return this.amount;
    }

    public long getBalance()
    {
        return this.balance;
    }

    public long getCreateTime()
    {
        return this.createTime;
    }

    public String getExtendId()
    {
        return this.extendId;
    }

    public int getFlowingType()
    {
        return this.flowingType;
    }

    public String getId()
    {
        return this.id;
    }

    public String getMobile()
    {
        return this.mobile;
    }

    public long getUpdateTime()
    {
        return this.updateTime;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public void setAmount(long p1)
    {
        this.amount = p1;
        return;
    }

    public void setBalance(long p1)
    {
        this.balance = p1;
        return;
    }

    public void setCreateTime(long p1)
    {
        this.createTime = p1;
        return;
    }

    public void setExtendId(String p1)
    {
        this.extendId = p1;
        return;
    }

    public void setFlowingType(int p1)
    {
        this.flowingType = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setMobile(String p1)
    {
        this.mobile = p1;
        return;
    }

    public void setUpdateTime(long p1)
    {
        this.updateTime = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }
}
