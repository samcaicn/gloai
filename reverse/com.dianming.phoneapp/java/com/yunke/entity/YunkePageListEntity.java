package com.yunke.entity;
public class YunkePageListEntity implements x2.b {
    private boolean isHidePhone;
    private java.util.ArrayList page;
    private int pageCount;
    private int totalCount;

    public YunkePageListEntity()
    {
        return;
    }

    public java.util.ArrayList getPage()
    {
        return this.page;
    }

    public int getPageCount()
    {
        return this.pageCount;
    }

    public int getTotalCount()
    {
        return this.totalCount;
    }

    public boolean isHidePhone()
    {
        return this.isHidePhone;
    }

    public void setHidePhone(boolean p1)
    {
        this.isHidePhone = p1;
        return;
    }

    public void setPage(java.util.ArrayList p1)
    {
        this.page = p1;
        return;
    }

    public void setPageCount(int p1)
    {
        this.pageCount = p1;
        return;
    }

    public void setTotalCount(int p1)
    {
        this.totalCount = p1;
        return;
    }
}
