package com.yunke.common.net.request;
public class PopMsgBody implements com.yunke.common.net.request.Body {
    private String friendNickName;
    private String friendRemark;
    private String msgContent;
    private int msgContentType;
    private int msgType;
    private String sendTime;

    public PopMsgBody()
    {
        return;
    }

    public String getFriendNickName()
    {
        return this.friendNickName;
    }

    public String getFriendRemark()
    {
        return this.friendRemark;
    }

    public String getMsgContent()
    {
        return this.msgContent;
    }

    public int getMsgContentType()
    {
        return this.msgContentType;
    }

    public int getMsgType()
    {
        return this.msgType;
    }

    public String getSendTime()
    {
        return this.sendTime;
    }

    public void setFriendNickName(String p1)
    {
        this.friendNickName = p1;
        return;
    }

    public void setFriendRemark(String p1)
    {
        this.friendRemark = p1;
        return;
    }

    public void setMsgContent(String p1)
    {
        this.msgContent = p1;
        return;
    }

    public void setMsgContentType(int p1)
    {
        this.msgContentType = p1;
        return;
    }

    public void setMsgType(int p1)
    {
        this.msgType = p1;
        return;
    }

    public void setSendTime(String p1)
    {
        this.sendTime = p1;
        return;
    }
}
