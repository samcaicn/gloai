package com.yunke.common.net.entity;
public class TaskReadInfoDataEntity extends com.yunke.entity.YunkeStatusEntity implements x2.b {
    private int count;
    private java.util.List data;
    private int pageNum;
    private int pages;
    private int readCount;

    public TaskReadInfoDataEntity()
    {
        return;
    }

    public int getCount()
    {
        return this.count;
    }

    public java.util.List getData()
    {
        return this.data;
    }

    public int getPageNum()
    {
        return this.pageNum;
    }

    public int getPages()
    {
        return this.pages;
    }

    public int getReadCount()
    {
        return this.readCount;
    }

    public void setCount(int p1)
    {
        this.count = p1;
        return;
    }

    public void setData(java.util.List p1)
    {
        this.data = p1;
        return;
    }

    public void setPageNum(int p1)
    {
        this.pageNum = p1;
        return;
    }

    public void setPages(int p1)
    {
        this.pages = p1;
        return;
    }

    public void setReadCount(int p1)
    {
        this.readCount = p1;
        return;
    }
}
