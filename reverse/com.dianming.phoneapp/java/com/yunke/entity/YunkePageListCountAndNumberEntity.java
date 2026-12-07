package com.yunke.entity;
public class YunkePageListCountAndNumberEntity implements x2.b {
    private int count;
    private String cumulative;
    private java.util.ArrayList pageList;
    private int pages;
    private String today;

    public YunkePageListCountAndNumberEntity()
    {
        return;
    }

    public int getCount()
    {
        return this.count;
    }

    public String getCumulative()
    {
        return this.cumulative;
    }

    public java.util.ArrayList getPageList()
    {
        return this.pageList;
    }

    public int getPages()
    {
        return this.pages;
    }

    public String getToday()
    {
        return this.today;
    }

    public void setCount(int p1)
    {
        this.count = p1;
        return;
    }

    public void setCumulative(String p1)
    {
        this.cumulative = p1;
        return;
    }

    public void setPageList(java.util.ArrayList p1)
    {
        this.pageList = p1;
        return;
    }

    public void setPages(int p1)
    {
        this.pages = p1;
        return;
    }

    public void setToday(String p1)
    {
        this.today = p1;
        return;
    }
}
