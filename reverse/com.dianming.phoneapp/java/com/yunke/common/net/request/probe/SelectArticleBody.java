package com.yunke.common.net.request.probe;
public class SelectArticleBody implements com.yunke.common.net.request.Body {
    private String id;

    public SelectArticleBody()
    {
        return;
    }

    public com.yunke.common.net.request.probe.SelectArticleBody setArticleId(String p1)
    {
        this.id = p1;
        return this;
    }
}
