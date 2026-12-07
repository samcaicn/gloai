package com.yunke.whats4b.bean;
public class WeMessage {
    private String content;
    private int type;
    private String url;

    public WeMessage()
    {
        return;
    }

    public WeMessage(String p1, int p2, String p3)
    {
        this.content = p1;
        this.type = p2;
        this.url = p3;
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public int getType()
    {
        return this.type;
    }

    public String getUrl()
    {
        return this.url;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }
}
