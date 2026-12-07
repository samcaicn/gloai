package com.yunke.whats4b.net.request;
public class PageBody implements com.yunke.whats4b.net.request.Body {
    private int pageIndex;
    private int pageSize;

    public PageBody()
    {
        return;
    }

    public com.yunke.whats4b.net.request.PageBody pageIndex(int p1)
    {
        this.pageIndex = p1;
        return this;
    }

    public com.yunke.whats4b.net.request.PageBody pageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }
}
