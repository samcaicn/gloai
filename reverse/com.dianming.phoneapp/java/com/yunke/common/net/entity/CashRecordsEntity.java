package com.yunke.common.net.entity;
public class CashRecordsEntity implements x2.b {
    private long amount;
    private String batchId;
    private String createTime;
    private String id;
    private String updateTime;
    private String wxBatchId;
    private String wxDetailId;
    private String wxErrorMsg;
    private String wxStatus;

    public CashRecordsEntity()
    {
        return;
    }

    public long getAmount()
    {
        return this.amount;
    }

    public String getBatchId()
    {
        return this.batchId;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getId()
    {
        return this.id;
    }

    public String getUpdateTime()
    {
        return this.updateTime;
    }

    public String getWxBatchId()
    {
        return this.wxBatchId;
    }

    public String getWxDetailId()
    {
        return this.wxDetailId;
    }

    public String getWxErrorMsg()
    {
        return this.wxErrorMsg;
    }

    public String getWxStatus()
    {
        return this.wxStatus;
    }

    public void setAmount(long p1)
    {
        this.amount = p1;
        return;
    }

    public void setBatchId(String p1)
    {
        this.batchId = p1;
        return;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setUpdateTime(String p1)
    {
        this.updateTime = p1;
        return;
    }

    public void setWxBatchId(String p1)
    {
        this.wxBatchId = p1;
        return;
    }

    public void setWxDetailId(String p1)
    {
        this.wxDetailId = p1;
        return;
    }

    public void setWxErrorMsg(String p1)
    {
        this.wxErrorMsg = p1;
        return;
    }

    public void setWxStatus(String p1)
    {
        this.wxStatus = p1;
        return;
    }
}
