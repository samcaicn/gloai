package com.yunke.common.net.request.probe;
public class ArticleFansBody implements com.yunke.common.net.request.Body {
    private String articleId;
    private int pageNum;
    private int pageSize;

    public ArticleFansBody()
    {
        return;
    }

    public com.yunke.common.net.request.probe.ArticleFansBody setArticleId(String p1)
    {
        this.articleId = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.ArticleFansBody setPageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.ArticleFansBody setPageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }
}
