package com.yunke.common.net.entity;
public class TeamActiveDay implements x2.b {
    private int day;
    private Long operationTime;
    private String userId;

    public TeamActiveDay()
    {
        return;
    }

    public int getDay()
    {
        return this.day;
    }

    public Long getOperationTime()
    {
        return this.operationTime;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public void setDay(int p1)
    {
        this.day = p1;
        return;
    }

    public void setOperationTime(Long p1)
    {
        this.operationTime = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }
}
