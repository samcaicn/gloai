package com.yunke.whats4b.bean;
public class FMessageMsgInfo {
    String chatroomName;
    String createTime;
    String isSend;
    String msgContent;
    String svrId;
    String talker;
    String type;

    public FMessageMsgInfo()
    {
        return;
    }

    public FMessageMsgInfo(String p1, String p2, String p3, String p4, String p5, String p6, String p7)
    {
        this.msgContent = p1;
        this.isSend = p2;
        this.talker = p3;
        this.svrId = p4;
        this.type = p5;
        this.createTime = p6;
        this.chatroomName = p7;
        return;
    }

    public String getChatroomName()
    {
        return this.chatroomName;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getIsSend()
    {
        return this.isSend;
    }

    public String getMsgContent()
    {
        return this.msgContent;
    }

    public String getSvrId()
    {
        return this.svrId;
    }

    public String getTalker()
    {
        return this.talker;
    }

    public String getType()
    {
        return this.type;
    }

    public void setChatroomName(String p1)
    {
        this.chatroomName = p1;
        return;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setIsSend(String p1)
    {
        this.isSend = p1;
        return;
    }

    public void setMsgContent(String p1)
    {
        this.msgContent = p1;
        return;
    }

    public void setSvrId(String p1)
    {
        this.svrId = p1;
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
