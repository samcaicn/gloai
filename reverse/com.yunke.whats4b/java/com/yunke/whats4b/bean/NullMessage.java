package com.yunke.whats4b.bean;
public class NullMessage {
    String content;
    String createTime;
    String databasePath;
    String isSend;
    String length;
    String msgSvrId;
    String owner;
    String talker;
    String type;

    public NullMessage()
    {
        return;
    }

    public NullMessage(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9)
    {
        this.owner = p1;
        this.msgSvrId = p2;
        this.type = p3;
        this.isSend = p4;
        this.createTime = p5;
        this.talker = p6;
        this.content = p7;
        this.length = p8;
        this.databasePath = p9;
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getDatabasePath()
    {
        return this.databasePath;
    }

    public String getIsSend()
    {
        return this.isSend;
    }

    public String getLength()
    {
        return this.length;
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

    public String getType()
    {
        return this.type;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setDatabasePath(String p1)
    {
        this.databasePath = p1;
        return;
    }

    public void setIsSend(String p1)
    {
        this.isSend = p1;
        return;
    }

    public void setLength(String p1)
    {
        this.length = p1;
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

    public void setType(String p1)
    {
        this.type = p1;
        return;
    }
}
