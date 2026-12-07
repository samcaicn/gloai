package com.yunke.common.net.entity;
public class ArticleFansDataEntity implements x2.b {
    private java.util.List pageList;
    private int pages;
    private int total;

    public ArticleFansDataEntity()
    {
        return;
    }

    public java.util.List getPageList()
    {
        return this.pageList;
    }

    public int getPages()
    {
        return this.pages;
    }

    public int getTotal()
    {
        return this.total;
    }

    public void setPageList(java.util.List p1)
    {
        this.pageList = p1;
        return;
    }

    public void setPages(int p1)
    {
        this.pages = p1;
        return;
    }

    public void setTotal(int p1)
    {
        this.total = p1;
        return;
    }
}
