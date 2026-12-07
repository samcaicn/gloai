package com.yunke.whats4b.bean;
public class FMessageConversation {
    String addScene;
    String contentVerifyContent;
    String displayName;
    String fmsgIsSend;
    String fmsgSysRowId;
    String fmsgType;
    String isNew;
    String lastModifiedTime;
    String recvFmsgType;
    String state;
    String talker;

    public FMessageConversation()
    {
        return;
    }

    public FMessageConversation(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11)
    {
        this.talker = p1;
        this.displayName = p2;
        this.state = p3;
        this.lastModifiedTime = p4;
        this.isNew = p5;
        this.addScene = p6;
        this.fmsgSysRowId = p7;
        this.fmsgIsSend = p8;
        this.fmsgType = p9;
        this.recvFmsgType = p10;
        this.contentVerifyContent = p11;
        return;
    }

    public String getAddScene()
    {
        return this.addScene;
    }

    public String getContentVerifyContent()
    {
        return this.contentVerifyContent;
    }

    public String getDisplayName()
    {
        return this.displayName;
    }

    public String getFmsgIsSend()
    {
        return this.fmsgIsSend;
    }

    public String getFmsgSysRowId()
    {
        return this.fmsgSysRowId;
    }

    public String getFmsgType()
    {
        return this.fmsgType;
    }

    public String getIsNew()
    {
        return this.isNew;
    }

    public String getLastModifiedTime()
    {
        return this.lastModifiedTime;
    }

    public String getRecvFmsgType()
    {
        return this.recvFmsgType;
    }

    public String getState()
    {
        return this.state;
    }

    public String getTalker()
    {
        return this.talker;
    }

    public void setAddScene(String p1)
    {
        this.addScene = p1;
        return;
    }

    public void setContentVerifyContent(String p1)
    {
        this.contentVerifyContent = p1;
        return;
    }

    public void setDisplayName(String p1)
    {
        this.displayName = p1;
        return;
    }

    public void setFmsgIsSend(String p1)
    {
        this.fmsgIsSend = p1;
        return;
    }

    public void setFmsgSysRowId(String p1)
    {
        this.fmsgSysRowId = p1;
        return;
    }

    public void setFmsgType(String p1)
    {
        this.fmsgType = p1;
        return;
    }

    public void setIsNew(String p1)
    {
        this.isNew = p1;
        return;
    }

    public void setLastModifiedTime(String p1)
    {
        this.lastModifiedTime = p1;
        return;
    }

    public void setRecvFmsgType(String p1)
    {
        this.recvFmsgType = p1;
        return;
    }

    public void setState(String p1)
    {
        this.state = p1;
        return;
    }

    public void setTalker(String p1)
    {
        this.talker = p1;
        return;
    }
}
