package com.yunke.common.net.request.redenvelopes;
public class RedEnvelopesCoverListBody implements com.yunke.common.net.request.Body {
    private int pageNum;
    private int pageSize;
    private int source;

    public RedEnvelopesCoverListBody()
    {
        this.source = 1;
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

    public int getSource()
    {
        return this.source;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesCoverListBody setPageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesCoverListBody setPageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesCoverListBody setSource(int p1)
    {
        this.source = p1;
        return this;
    }
}
