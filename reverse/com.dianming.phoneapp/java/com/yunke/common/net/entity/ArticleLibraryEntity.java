package com.yunke.common.net.entity;
public class ArticleLibraryEntity implements x2.b {
    private java.util.List pageList;
    private int pages;
    private int total;

    public ArticleLibraryEntity(int p1, int p2, java.util.List p3)
    {
        this.total = p1;
        this.pages = p2;
        this.pageList = p3;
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
