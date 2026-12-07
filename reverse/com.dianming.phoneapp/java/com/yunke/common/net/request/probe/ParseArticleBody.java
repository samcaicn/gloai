package com.yunke.common.net.request.probe;
public class ParseArticleBody implements com.yunke.common.net.request.Body {
    private String originUrl;

    public ParseArticleBody()
    {
        return;
    }

    public com.yunke.common.net.request.probe.ParseArticleBody setOriginUrl(String p1)
    {
        this.originUrl = p1;
        return this;
    }
}
