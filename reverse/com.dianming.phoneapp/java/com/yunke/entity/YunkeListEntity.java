package com.yunke.entity;
public class YunkeListEntity implements x2.b {
    private java.util.ArrayList page;
    private int pageCount;
    private int pageIndex;
    private int pageSize;
    private int totalCount;

    public YunkeListEntity()
    {
        return;
    }

    public java.util.ArrayList getDataDataList()
    {
        return this.page;
    }

    public int getPageCount()
    {
        return this.pageCount;
    }

    public int getPageIndex()
    {
        return this.pageIndex;
    }

    public int getPageSize()
    {
        return this.pageSize;
    }

    public int getTotalCount()
    {
        return this.totalCount;
    }

    public void setPage(java.util.ArrayList p1)
    {
        this.page = p1;
        return;
    }
}
