package com.yunke.common.net.entity;
public class SnsInteractionHistoryEntity implements x2.b {
    private String content;
    private String createTime;
    private String isLike;
    private String reply;
    private String sendTime;
    private String wxNickName;

    public SnsInteractionHistoryEntity()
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

    public String getIsLike()
    {
        return this.isLike;
    }

    public String getReply()
    {
        return this.reply;
    }

    public String getSendTime()
    {
        return this.sendTime;
    }

    public String getWxNickName()
    {
        return this.wxNickName;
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

    public void setIsLike(String p1)
    {
        this.isLike = p1;
        return;
    }

    public void setReply(String p1)
    {
        this.reply = p1;
        return;
    }

    public void setSendTime(String p1)
    {
        this.sendTime = p1;
        return;
    }

    public void setWxNickName(String p1)
    {
        this.wxNickName = p1;
        return;
    }
}
