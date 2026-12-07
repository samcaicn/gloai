package com.yunke.common.net.entity;
public class MyTeamInfoEntity implements x2.b {
    private int directOrderAmount;
    private int directOrderCount;
    private int noDirectOrderAmount;
    private int noDirectOrderCount;

    public MyTeamInfoEntity()
    {
        return;
    }

    public int getDirectOrderAmount()
    {
        return this.directOrderAmount;
    }

    public int getDirectOrderCount()
    {
        return this.directOrderCount;
    }

    public int getNoDirectOrderAmount()
    {
        return this.noDirectOrderAmount;
    }

    public int getNoDirectOrderCount()
    {
        return this.noDirectOrderCount;
    }

    public void setDirectOrderAmount(int p1)
    {
        this.directOrderAmount = p1;
        return;
    }

    public void setDirectOrderCount(int p1)
    {
        this.directOrderCount = p1;
        return;
    }

    public void setNoDirectOrderAmount(int p1)
    {
        this.noDirectOrderAmount = p1;
        return;
    }

    public void setNoDirectOrderCount(int p1)
    {
        this.noDirectOrderCount = p1;
        return;
    }
}
