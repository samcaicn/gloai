package com.yunke.whats4b.bean;
public class Comment {
    String content;
    String displayName;
    String wid;

    public Comment()
    {
        return;
    }

    public Comment(String p1, String p2, String p3)
    {
        this.wid = p1;
        this.displayName = p2;
        this.content = p3;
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

    public void setWid(String p1)
    {
        this.wid = p1;
        return;
    }
}
