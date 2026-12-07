package com.yunke.entity;
public class YunkePageListCountEntity implements x2.b {
    private int count;
    private java.util.ArrayList pageList;
    private int pages;

    public YunkePageListCountEntity()
    {
        return;
    }

    public int getCount()
    {
        return this.count;
    }

    public java.util.ArrayList getPageList()
    {
        return this.pageList;
    }

    public int getPages()
    {
        return this.pages;
    }

    public void setCount(int p1)
    {
        this.count = p1;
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
}
