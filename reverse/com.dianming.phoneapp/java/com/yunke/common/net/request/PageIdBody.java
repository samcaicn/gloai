package com.yunke.common.net.request;
public class PageIdBody implements com.yunke.common.net.request.Body {
    private String id;
    private int pageNum;
    private int pageSize;

    public PageIdBody()
    {
        return;
    }

    public com.yunke.common.net.request.PageIdBody id(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.PageIdBody pageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.PageIdBody pageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }
}
