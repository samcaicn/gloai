package com.yunke.common.net.entity;
public class TaskCalendarEntity implements x2.b {
    private String date;
    private String day;
    private String month;
    private int num;
    private String year;

    public TaskCalendarEntity()
    {
        return;
    }

    public String getDate()
    {
        return this.date;
    }

    public String getDay()
    {
        return this.day;
    }

    public String getMonth()
    {
        return this.month;
    }

    public int getNum()
    {
        return this.num;
    }

    public String getYear()
    {
        return this.year;
    }

    public void setDate(String p1)
    {
        this.date = p1;
        return;
    }

    public void setDay(String p1)
    {
        this.day = p1;
        return;
    }

    public void setMonth(String p1)
    {
        this.month = p1;
        return;
    }

    public void setNum(int p1)
    {
        this.num = p1;
        return;
    }

    public void setYear(String p1)
    {
        this.year = p1;
        return;
    }
}
