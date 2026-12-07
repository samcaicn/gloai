package com.yunke.whats4b.bean;
public class QQMicroVideo {
    private String title;
    private String url;

    public QQMicroVideo()
    {
        return;
    }

    public QQMicroVideo(String p1, String p2)
    {
        this.title = p1;
        this.url = p2;
        return;
    }

    public String getTitle()
    {
        return this.title;
    }

    public String getUrl()
    {
        return this.url;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }
}
