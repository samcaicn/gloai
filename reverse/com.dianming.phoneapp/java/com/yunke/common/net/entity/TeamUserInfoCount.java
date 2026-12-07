package com.yunke.common.net.entity;
public class TeamUserInfoCount implements x2.b {
    private String lastMonthCont;
    private String nowDayCount;
    private String nowMonthCount;
    private String total;

    public TeamUserInfoCount()
    {
        return;
    }

    public String getLastMonthCont()
    {
        return this.lastMonthCont;
    }

    public String getNowDayCount()
    {
        return this.nowDayCount;
    }

    public String getNowMonthCount()
    {
        return this.nowMonthCount;
    }

    public String getTotal()
    {
        return this.total;
    }

    public void setLastMonthCont(String p1)
    {
        this.lastMonthCont = p1;
        return;
    }

    public void setNowDayCount(String p1)
    {
        this.nowDayCount = p1;
        return;
    }

    public void setNowMonthCount(String p1)
    {
        this.nowMonthCount = p1;
        return;
    }

    public void setTotal(String p1)
    {
        this.total = p1;
        return;
    }
}
