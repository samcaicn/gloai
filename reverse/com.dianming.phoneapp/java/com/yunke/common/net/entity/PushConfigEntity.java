package com.yunke.common.net.entity;
public class PushConfigEntity implements x2.b {
    private Integer browse;
    private Integer taskExpire;
    private Integer taskNew;
    private Integer taskReward;

    public PushConfigEntity()
    {
        return;
    }

    public Integer getBrowse()
    {
        return this.browse;
    }

    public Integer getTaskExpire()
    {
        return this.taskExpire;
    }

    public Integer getTaskNew()
    {
        return this.taskNew;
    }

    public Integer getTaskReward()
    {
        return this.taskReward;
    }

    public void setBrowse(Integer p1)
    {
        this.browse = p1;
        return;
    }

    public void setTaskExpire(Integer p1)
    {
        this.taskExpire = p1;
        return;
    }

    public void setTaskNew(Integer p1)
    {
        this.taskNew = p1;
        return;
    }

    public void setTaskReward(Integer p1)
    {
        this.taskReward = p1;
        return;
    }
}
