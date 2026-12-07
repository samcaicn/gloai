package com.yunke.common.net.request;
public class IsPagingBody implements com.yunke.common.net.request.Body {
    private Boolean isPage;
    private int pageNum;
    private int pageSize;

    public IsPagingBody()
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

    public com.yunke.common.net.request.IsPagingBody isPage(Boolean p1)
    {
        this.isPage = p1;
        return this;
    }

    public com.yunke.common.net.request.IsPagingBody pageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.IsPagingBody pageSize(int p1)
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
