package com.yunke.whats4b.bean;
public class QQNews {
    private String desc;
    private String jumpUrl;
    private String preview;
    private String tag;
    private String title;

    public QQNews()
    {
        return;
    }

    public QQNews(String p1, String p2, String p3, String p4, String p5)
    {
        this.tag = p1;
        this.title = p2;
        this.desc = p3;
        this.preview = p4;
        this.jumpUrl = p5;
        return;
    }

    public String getDesc()
    {
        return this.desc;
    }

    public String getJumpUrl()
    {
        return this.jumpUrl;
    }

    public String getPreview()
    {
        return this.preview;
    }

    public String getTag()
    {
        return this.tag;
    }

    public String getTitle()
    {
        return this.title;
    }

    public void setDesc(String p1)
    {
        this.desc = p1;
        return;
    }

    public void setJumpUrl(String p1)
    {
        this.jumpUrl = p1;
        return;
    }

    public void setPreview(String p1)
    {
        this.preview = p1;
        return;
    }

    public void setTag(String p1)
    {
        this.tag = p1;
        return;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }
}
