package com.yunke.common.net.request;
public class AssociatedBody implements com.yunke.common.net.request.Body {
    private int pageNum;
    private int pageSize;
    private String taskKey;

    public AssociatedBody()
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

    public String getTaskKey()
    {
        return this.taskKey;
    }

    public com.yunke.common.net.request.AssociatedBody setPageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.AssociatedBody setPageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }

    public com.yunke.common.net.request.AssociatedBody setTaskKey(String p1)
    {
        this.taskKey = p1;
        return this;
    }
}
