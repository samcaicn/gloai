package com.yunke.whats4b.bean;
public class WeVoice {
    private String fileName;
    private String url;
    private String username;

    public WeVoice()
    {
        return;
    }

    public WeVoice(String p1, String p2, String p3)
    {
        this.username = p1;
        this.fileName = p2;
        this.url = p3;
        return;
    }

    public String getFileName()
    {
        return this.fileName;
    }

    public String getUrl()
    {
        return this.url;
    }

    public String getUsername()
    {
        return this.username;
    }

    public void setFileName(String p1)
    {
        this.fileName = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }

    public void setUsername(String p1)
    {
        this.username = p1;
        return;
    }
}
