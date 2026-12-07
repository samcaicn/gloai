package com.yunke.common.net.request;
public class SourcePagingBody implements com.yunke.common.net.request.Body {
    private int pageNum;
    private int pageSize;
    private String source;
    private int type;

    public SourcePagingBody()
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

    public com.yunke.common.net.request.SourcePagingBody pageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.SourcePagingBody pageSize(int p1)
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

    public com.yunke.common.net.request.SourcePagingBody source(String p1)
    {
        this.source = p1;
        return this;
    }

    public com.yunke.common.net.request.SourcePagingBody type(int p1)
    {
        this.type = p1;
        return this;
    }
}
