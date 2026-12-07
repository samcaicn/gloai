package com.yunke.whats4b.bean;
public class Message_V1 {
    String bizChatId;
    String bizChatUserId;
    String bizClientMsgId;
    String content;
    String createTime;
    String flag;
    String imgPath;
    String isSend;
    String lvbuffer;
    String msgSeq;
    String msgSvrId;
    String owner;
    String reserved;
    String status;
    String talker;
    String talkerId;
    String transBrandWording;
    String transContent;
    String type;

    public Message_V1()
    {
        return;
    }

    public Message_V1(String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21)
    {
        this.owner = p3;
        this.msgSvrId = p4;
        this.type = p5;
        this.status = p6;
        this.isSend = p7;
        this.createTime = p8;
        this.talker = p9;
        this.content = p10;
        this.imgPath = p11;
        this.reserved = p12;
        this.lvbuffer = p13;
        this.transContent = p14;
        this.transBrandWording = p15;
        this.talkerId = p16;
        this.bizClientMsgId = p17;
        this.bizChatId = p18;
        this.bizChatUserId = p19;
        this.msgSeq = p20;
        this.flag = p21;
        return;
    }

    public String getBizChatId()
    {
        return this.bizChatId;
    }

    public String getBizChatUserId()
    {
        return this.bizChatUserId;
    }

    public String getBizClientMsgId()
    {
        return this.bizClientMsgId;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getFlag()
    {
        return this.flag;
    }

    public String getImgPath()
    {
        return this.imgPath;
    }

    public String getIsSend()
    {
        return this.isSend;
    }

    public String getLvbuffer()
    {
        return this.lvbuffer;
    }

    public String getMsgSeq()
    {
        return this.msgSeq;
    }

    public String getMsgSvrId()
    {
        return this.msgSvrId;
    }

    public String getOwner()
    {
        return this.owner;
    }

    public String getReserved()
    {
        return this.reserved;
    }

    public String getStatus()
    {
        return this.status;
    }

    public String getTalker()
    {
        return this.talker;
    }

    public String getTalkerId()
    {
        return this.talkerId;
    }

    public String getTransBrandWording()
    {
        return this.transBrandWording;
    }

    public String getTransContent()
    {
        return this.transContent;
    }

    public String getType()
    {
        return this.type;
    }

    public void setBizChatId(String p1)
    {
        this.bizChatId = p1;
        return;
    }

    public void setBizChatUserId(String p1)
    {
        this.bizChatUserId = p1;
        return;
    }

    public void setBizClientMsgId(String p1)
    {
        this.bizClientMsgId = p1;
        return;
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

    public void setFlag(String p1)
    {
        this.flag = p1;
        return;
    }

    public void setImgPath(String p1)
    {
        this.imgPath = p1;
        return;
    }

    public void setIsSend(String p1)
    {
        this.isSend = p1;
        return;
    }

    public void setLvbuffer(String p1)
    {
        this.lvbuffer = p1;
        return;
    }

    public void setMsgSeq(String p1)
    {
        this.msgSeq = p1;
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

    public void setReserved(String p1)
    {
        this.reserved = p1;
        return;
    }

    public void setStatus(String p1)
    {
        this.status = p1;
        return;
    }

    public void setTalker(String p1)
    {
        this.talker = p1;
        return;
    }

    public void setTalkerId(String p1)
    {
        this.talkerId = p1;
        return;
    }

    public void setTransBrandWording(String p1)
    {
        this.transBrandWording = p1;
        return;
    }

    public void setTransContent(String p1)
    {
        this.transContent = p1;
        return;
    }

    public void setType(String p1)
    {
        this.type = p1;
        return;
    }
}
