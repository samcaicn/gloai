package com.yunke.common.net.entity;
public class RewardListEntity implements x2.b {
    private String companyCode;
    private String companyName;
    private long createTime;
    private int money;
    private String remark;
    private int status;
    private String taskKey;
    private int taskType;
    private String userId;

    public RewardListEntity()
    {
        return;
    }

    public String getCompanyCode()
    {
        return this.companyCode;
    }

    public String getCompanyName()
    {
        return this.companyName;
    }

    public long getCreateTime()
    {
        return this.createTime;
    }

    public int getMoney()
    {
        return this.money;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public int getStatus()
    {
        return this.status;
    }

    public String getTaskKey()
    {
        return this.taskKey;
    }

    public int getTaskType()
    {
        return this.taskType;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public void setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return;
    }

    public void setCompanyName(String p1)
    {
        this.companyName = p1;
        return;
    }

    public void setCreateTime(long p1)
    {
        this.createTime = p1;
        return;
    }

    public void setMoney(int p1)
    {
        this.money = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public void setTaskKey(String p1)
    {
        this.taskKey = p1;
        return;
    }

    public void setTaskType(int p1)
    {
        this.taskType = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }
}
