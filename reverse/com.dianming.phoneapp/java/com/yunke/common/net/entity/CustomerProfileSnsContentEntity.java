package com.yunke.common.net.entity;
public class CustomerProfileSnsContentEntity implements x2.b {
    private String content;
    private String sendTime;
    private String wxAvatar;
    private String wxId;
    private String wxNickName;

    public CustomerProfileSnsContentEntity()
    {
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getSendTime()
    {
        return this.sendTime;
    }

    public String getWxAvatar()
    {
        return this.wxAvatar;
    }

    public String getWxId()
    {
        return this.wxId;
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

    public void setSendTime(String p1)
    {
        this.sendTime = p1;
        return;
    }

    public void setWxAvatar(String p1)
    {
        this.wxAvatar = p1;
        return;
    }

    public void setWxId(String p1)
    {
        this.wxId = p1;
        return;
    }

    public void setWxNickName(String p1)
    {
        this.wxNickName = p1;
        return;
    }
}
