package com.yunke.common.net.request.probe;
public class ArticleDetailsBody implements com.yunke.common.net.request.Body {
    private String articleId;
    private int forwardType;

    public ArticleDetailsBody()
    {
        this.forwardType = 1;
        return;
    }

    public com.yunke.common.net.request.probe.ArticleDetailsBody setArticleId(String p1)
    {
        this.articleId = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.ArticleDetailsBody setForwardType(int p1)
    {
        this.forwardType = p1;
        return this;
    }
}
