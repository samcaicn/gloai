package com.yunke.common.net.request;
public class MaterialLabelPagingBody {
    private String name;
    private int pageNum;
    private int pageSize;

    public MaterialLabelPagingBody()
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

    public com.yunke.common.net.request.MaterialLabelPagingBody name(String p1)
    {
        this.name = p1;
        return this;
    }

    public com.yunke.common.net.request.MaterialLabelPagingBody pageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.MaterialLabelPagingBody pageSize(int p1)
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
