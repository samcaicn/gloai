package com.yunke.common.net.entity;
public class ArticleParseEntity implements x2.b {
    private String cover;
    private String newUrl;
    private String originUrl;
    private String title;

    public ArticleParseEntity()
    {
        return;
    }

    public String getCover()
    {
        return this.cover;
    }

    public String getNewUrl()
    {
        return this.newUrl;
    }

    public String getOriginUrl()
    {
        return this.originUrl;
    }

    public String getTitle()
    {
        return this.title;
    }

    public void setCover(String p1)
    {
        this.cover = p1;
        return;
    }

    public void setNewUrl(String p1)
    {
        this.newUrl = p1;
        return;
    }

    public void setOriginUrl(String p1)
    {
        this.originUrl = p1;
        return;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }
}
