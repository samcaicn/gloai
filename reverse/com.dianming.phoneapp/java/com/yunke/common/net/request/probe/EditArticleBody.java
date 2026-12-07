package com.yunke.common.net.request.probe;
public class EditArticleBody implements com.yunke.common.net.request.Body {
    private String cover;
    private String id;
    private String labelId;
    private java.util.List labels;
    private String newUrl;
    private String originUrl;
    private String title;

    public EditArticleBody()
    {
        return;
    }

    public java.util.List getLabels()
    {
        return this.labels;
    }

    public com.yunke.common.net.request.probe.EditArticleBody setCover(String p1)
    {
        this.cover = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.EditArticleBody setId(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.EditArticleBody setLabelId(String p1)
    {
        this.labelId = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.EditArticleBody setLabels(java.util.List p1)
    {
        this.labels = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.EditArticleBody setNewUrl(String p1)
    {
        this.newUrl = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.EditArticleBody setOriginUrl(String p1)
    {
        this.originUrl = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.EditArticleBody setTitle(String p1)
    {
        this.title = p1;
        return this;
    }
}
