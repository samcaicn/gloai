package com.yunke.common.net.entity;
public class VoiceDateMessageEntity implements x2.b {
    private String id;
    private String isCollect;
    private String pageNum;
    private String pageSize;
    private String remark;
    private String start;
    private String userId;
    private String voiceLength;
    private String voicePath;
    private String voiceTime;
    private String voiceType;

    public VoiceDateMessageEntity()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public String getIsCollect()
    {
        return this.isCollect;
    }

    public String getPageNum()
    {
        return this.pageNum;
    }

    public String getPageSize()
    {
        return this.pageSize;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public String getStart()
    {
        return this.start;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public String getVoiceLength()
    {
        return this.voiceLength;
    }

    public String getVoicePath()
    {
        return this.voicePath;
    }

    public String getVoiceTime()
    {
        return this.voiceTime;
    }

    public String getVoiceType()
    {
        return this.voiceType;
    }
}
