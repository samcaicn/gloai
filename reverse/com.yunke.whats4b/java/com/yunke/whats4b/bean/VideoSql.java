package com.yunke.whats4b.bean;
public class VideoSql {
    private String createTime;
    private String filename;
    private String msgSvrId;
    private String owner;
    private String talker;
    private String url;

    public VideoSql()
    {
        return;
    }

    public VideoSql(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        this.owner = p1;
        this.filename = p2;
        this.msgSvrId = p3;
        this.createTime = p4;
        this.talker = p5;
        this.url = p6;
        return;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getFilename()
    {
        return this.filename;
    }

    public String getMsgSvrId()
    {
        return this.msgSvrId;
    }

    public String getOwner()
    {
        return this.owner;
    }

    public String getTalker()
    {
        return this.talker;
    }

    public String getUrl()
    {
        return this.url;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setFilename(String p1)
    {
        this.filename = p1;
        return;
    }

    public void setMsgSvrId(String p1)
    {
        this.msgSvrId = p1;
        return;
    }

    public void setOwner(String p1)
    {
        this.owner = p1;
        return;
    }

    public void setTalker(String p1)
    {
        this.talker = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }
}
