package com.yunke.common.net.entity;
public class StatsInfoEntity implements x2.b {
    private int count;
    private int remainingTimes;
    private boolean todayIsShare;
    private int userType;

    public StatsInfoEntity()
    {
        return;
    }

    public int getCount()
    {
        return this.count;
    }

    public int getRemainingTimes()
    {
        return this.remainingTimes;
    }

    public int getUserType()
    {
        return this.userType;
    }

    public boolean isTodayIsShare()
    {
        return this.todayIsShare;
    }

    public void setTodayIsShare(boolean p1)
    {
        this.todayIsShare = p1;
        return;
    }
}
