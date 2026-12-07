package com.yunke.common.net.request;
public class PagingBody {
    private int pageNum;
    private int pageSize;

    public PagingBody()
    {
        return;
    }

    public int getPageNum()
    {
        return this.pageNum;
    }

    public int getPageSize()
    {
        return this.pageSize;
    }

    public com.yunke.common.net.request.PagingBody pageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.PagingBody pageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }

    public void setPageNum(int p1)
    {
        this.pageNum = p1;
        return;
    }

    public void setPageSize(int p1)
    {
        this.pageSize = p1;
        return;
    }
}
