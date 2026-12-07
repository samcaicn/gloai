package com.yunke.common.net.entity;
public class TaskMoneyLogEntity implements x2.b {
    private int balance;
    private String createTime;
    private int money;
    private String taskType;
    private int type;

    public TaskMoneyLogEntity()
    {
        return;
    }

    public int getBalance()
    {
        return this.balance;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public int getMoney()
    {
        return this.money;
    }

    public String getTaskType()
    {
        return this.taskType;
    }

    public int getType()
    {
        return this.type;
    }

    public void setBalance(int p1)
    {
        this.balance = p1;
        return;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setMoney(int p1)
    {
        this.money = p1;
        return;
    }

    public void setTaskType(String p1)
    {
        this.taskType = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }
}
