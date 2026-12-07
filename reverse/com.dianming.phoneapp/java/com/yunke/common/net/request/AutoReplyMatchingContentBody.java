package com.yunke.common.net.request;
public class AutoReplyMatchingContentBody implements com.yunke.common.net.request.Body {
    private String appLocalityId;
    private String content;
    private String exactKeywords;
    private String fuzzyKeywords;
    private String id;
    private int msgCount;
    private java.util.List msgStatus;
    private java.util.List msgs;
    private String nickName;
    private String replyId;
    private String sendReason;
    private int sendStatus;
    private int source;

    public AutoReplyMatchingContentBody()
    {
        this.source = 1;
        return;
    }

    public String getAppLocalityId()
    {
        return this.appLocalityId;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getExactKeywords()
    {
        return this.exactKeywords;
    }

    public String getFuzzyKeywords()
    {
        return this.fuzzyKeywords;
    }

    public String getId()
    {
        return this.id;
    }

    public int getMsgCount()
    {
        return this.msgCount;
    }

    public java.util.List getMsgStatus()
    {
        return this.msgStatus;
    }

    public java.util.List getMsgs()
    {
        return this.msgs;
    }

    public String getNickName()
    {
        return this.nickName;
    }

    public String getReplyId()
    {
        return this.replyId;
    }

    public String getSendReason()
    {
        return this.sendReason;
    }

    public int getSendStatus()
    {
        return this.sendStatus;
    }

    public int getSource()
    {
        return this.source;
    }

    public void setAppLocalityId(String p1)
    {
        this.appLocalityId = p1;
        return;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setExactKeywords(String p1)
    {
        this.exactKeywords = p1;
        return;
    }

    public void setFuzzyKeywords(String p1)
    {
        this.fuzzyKeywords = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setMsgCount(int p1)
    {
        this.msgCount = p1;
        return;
    }

    public void setMsgStatus(java.util.List p1)
    {
        this.msgStatus = p1;
        return;
    }

    public void setMsgs(java.util.List p1)
    {
        this.msgs = p1;
        return;
    }

    public void setNickName(String p1)
    {
        this.nickName = p1;
        return;
    }

    public void setReplyId(String p1)
    {
        this.replyId = p1;
        return;
    }

    public void setSendReason(String p1)
    {
        this.sendReason = p1;
        return;
    }

    public void setSendStatus(int p1)
    {
        this.sendStatus = p1;
        return;
    }

    public void setSource(int p1)
    {
        this.source = p1;
        return;
    }
}
