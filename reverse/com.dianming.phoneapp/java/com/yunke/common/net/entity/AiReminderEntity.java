package com.yunke.common.net.entity;
public class AiReminderEntity implements x2.b {
    private int rechargePoints;
    private int rechargePointsMust;
    private double remainingTimes;

    public AiReminderEntity()
    {
        return;
    }

    public int getRechargePoints()
    {
        return this.rechargePoints;
    }

    public int getRechargePointsMust()
    {
        return this.rechargePointsMust;
    }

    public double getRemainingTimes()
    {
        return this.remainingTimes;
    }

    public void setRechargePoints(int p1)
    {
        this.rechargePoints = p1;
        return;
    }

    public void setRechargePointsMust(int p1)
    {
        this.rechargePointsMust = p1;
        return;
    }

    public void setRemainingTimes(double p1)
    {
        this.remainingTimes = p1;
        return;
    }
}
