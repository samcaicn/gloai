package com.yunke.whats4b.bean;
public class Comment1 {
    String content;
    String displayName;
    String to;
    String wid;

    public Comment1()
    {
        return;
    }

    public Comment1(String p1, String p2, String p3, String p4)
    {
        this.wid = p1;
        this.displayName = p2;
        this.content = p3;
        this.to = p4;
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getDisplayName()
    {
        return this.displayName;
    }

    public String getTo()
    {
        return this.to;
    }

    public String getWid()
    {
        return this.wid;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setDisplayName(String p1)
    {
        this.displayName = p1;
        return;
    }

    public void setTo(String p1)
    {
        this.to = p1;
        return;
    }

    public void setWid(String p1)
    {
        this.wid = p1;
        return;
    }
}
