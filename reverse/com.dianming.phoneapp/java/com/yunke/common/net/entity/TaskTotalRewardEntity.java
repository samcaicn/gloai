package com.yunke.common.net.entity;
public class TaskTotalRewardEntity implements x2.b {
    private Integer count;
    private Integer withdrawable;

    public TaskTotalRewardEntity()
    {
        return;
    }

    public Integer getCount()
    {
        return this.count;
    }

    public Integer getWithdrawable()
    {
        return this.withdrawable;
    }

    public void setCount(Integer p1)
    {
        this.count = p1;
        return;
    }

    public void setWithdrawable(Integer p1)
    {
        this.withdrawable = p1;
        return;
    }
}
