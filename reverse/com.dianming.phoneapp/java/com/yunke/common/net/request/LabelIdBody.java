package com.yunke.common.net.request;
public class LabelIdBody implements com.yunke.common.net.request.Body {
    private String labelId;
    private int pageNum;
    private int pageSize;
    private String title;

    public LabelIdBody()
    {
        return;
    }

    public String getLabelId()
    {
        return this.labelId;
    }

    public int getPageNum()
    {
        return this.pageNum;
    }

    public int getPageSize()
    {
        return this.pageSize;
    }

    public String getTitle()
    {
        return this.title;
    }

    public com.yunke.common.net.request.LabelIdBody setLabelId(String p1)
    {
        this.labelId = p1;
        return this;
    }

    public com.yunke.common.net.request.LabelIdBody setPageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.LabelIdBody setPageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }

    public com.yunke.common.net.request.LabelIdBody setTitle(String p1)
    {
        this.title = p1;
        return this;
    }
}
