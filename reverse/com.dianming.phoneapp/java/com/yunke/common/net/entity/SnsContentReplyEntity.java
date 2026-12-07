package com.yunke.common.net.entity;
public class SnsContentReplyEntity implements x2.b {
    private String content;
    private int isLike;
    private String otherId;
    private String reply;
    private String status;
    private String wxNickName;

    public SnsContentReplyEntity()
    {
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public int getLike()
    {
        return this.isLike;
    }

    public String getOtherId()
    {
        return this.otherId;
    }

    public String getReply()
    {
        return this.reply;
    }

    public String getStatus()
    {
        return this.status;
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

    public void setLike(int p1)
    {
        this.isLike = p1;
        return;
    }

    public void setOtherId(String p1)
    {
        this.otherId = p1;
        return;
    }

    public void setReply(String p1)
    {
        this.reply = p1;
        return;
    }

    public void setStatus(String p1)
    {
        this.status = p1;
        return;
    }

    public void setWxNickName(String p1)
    {
        this.wxNickName = p1;
        return;
    }
}
