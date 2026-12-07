package com.yunke.common.net.entity;
public class WxgVoiceTaskEntity implements x2.b {
    private String answerInfo;
    private String friendNickName;
    private String friendRemark;
    private String friendWechatId;
    private String friendWechatNum;
    private String id;
    private int voiceDuration;
    private String voicePath;

    public WxgVoiceTaskEntity()
    {
        return;
    }

    public String getAnswerInfo()
    {
        return this.answerInfo;
    }

    public String getFriendNickName()
    {
        return this.friendNickName;
    }

    public String getFriendRemark()
    {
        return this.friendRemark;
    }

    public String getFriendWechatId()
    {
        return this.friendWechatId;
    }

    public String getFriendWechatNum()
    {
        return this.friendWechatNum;
    }

    public String getId()
    {
        return this.id;
    }

    public int getVoiceDuration()
    {
        return this.voiceDuration;
    }

    public String getVoicePath()
    {
        return this.voicePath;
    }

    public void setAnswerInfo(String p1)
    {
        this.answerInfo = p1;
        return;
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

    public void setFriendWechatId(String p1)
    {
        this.friendWechatId = p1;
        return;
    }

    public void setFriendWechatNum(String p1)
    {
        this.friendWechatNum = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setVoiceDuration(int p1)
    {
        this.voiceDuration = p1;
        return;
    }

    public void setVoicePath(String p1)
    {
        this.voicePath = p1;
        return;
    }
}
