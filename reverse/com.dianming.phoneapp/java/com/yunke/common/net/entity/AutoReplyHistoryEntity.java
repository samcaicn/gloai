package com.yunke.common.net.entity;
public class AutoReplyHistoryEntity implements x2.b {
    private String content;
    private String createTime;
    private String exactKeywords;
    private String fuzzyKeywords;
    private String id;
    private int msgCount;
    private java.util.List msgs;
    private String nickName;
    private String sendReason;
    private int sendStatus;
    private String source;
    private String userId;

    public AutoReplyHistoryEntity()
    {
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

    public java.util.List getMsgs()
    {
        return this.msgs;
    }

    public String getNickName()
    {
        return this.nickName;
    }

    public String getSendReason()
    {
        return this.sendReason;
    }

    public int getSendStatus()
    {
        return this.sendStatus;
    }

    public String getSource()
    {
        return this.source;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public boolean isTiktokType()
    {
        return "3".equals(this.source);
    }

    public boolean isXHSType()
    {
        return "2".equals(this.source);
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

    public void setSource(String p1)
    {
        this.source = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }
}
