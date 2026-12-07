package com.yunke.whats4b.bean;
public class SnsReply {
    String clientId;
    java.util.ArrayList comment;
    String commentSvrID;
    String commentflag;
    String createTime;
    String isRead;
    String isSend;
    String isSilence;
    String owner;
    String parentID;
    java.util.Map praise;
    String snsId;
    String talker;
    String type;

    public SnsReply()
    {
        return;
    }

    public SnsReply(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, java.util.Map p13, java.util.ArrayList p14)
    {
        this.owner = p1;
        this.snsId = p2;
        this.parentID = p3;
        this.isRead = p4;
        this.createTime = p5;
        this.talker = p6;
        this.type = p7;
        this.isSend = p8;
        this.commentSvrID = p9;
        this.clientId = p10;
        this.commentflag = p11;
        this.isSilence = p12;
        this.praise = p13;
        this.comment = p14;
        return;
    }

    public String getClientId()
    {
        return this.clientId;
    }

    public java.util.ArrayList getComment()
    {
        return this.comment;
    }

    public String getCommentSvrID()
    {
        return this.commentSvrID;
    }

    public String getCommentflag()
    {
        return this.commentflag;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getIsRead()
    {
        return this.isRead;
    }

    public String getIsSend()
    {
        return this.isSend;
    }

    public String getIsSilence()
    {
        return this.isSilence;
    }

    public String getOwner()
    {
        return this.owner;
    }

    public String getParentID()
    {
        return this.parentID;
    }

    public java.util.Map getPraise()
    {
        return this.praise;
    }

    public String getSnsId()
    {
        return this.snsId;
    }

    public String getTalker()
    {
        return this.talker;
    }

    public String getType()
    {
        return this.type;
    }

    public void setClientId(String p1)
    {
        this.clientId = p1;
        return;
    }

    public void setComment(java.util.ArrayList p1)
    {
        this.comment = p1;
        return;
    }

    public void setCommentSvrID(String p1)
    {
        this.commentSvrID = p1;
        return;
    }

    public void setCommentflag(String p1)
    {
        this.commentflag = p1;
        return;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setIsRead(String p1)
    {
        this.isRead = p1;
        return;
    }

    public void setIsSend(String p1)
    {
        this.isSend = p1;
        return;
    }

    public void setIsSilence(String p1)
    {
        this.isSilence = p1;
        return;
    }

    public void setOwner(String p1)
    {
        this.owner = p1;
        return;
    }

    public void setParentID(String p1)
    {
        this.parentID = p1;
        return;
    }

    public void setPraise(java.util.Map p1)
    {
        this.praise = p1;
        return;
    }

    public void setSnsId(String p1)
    {
        this.snsId = p1;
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
