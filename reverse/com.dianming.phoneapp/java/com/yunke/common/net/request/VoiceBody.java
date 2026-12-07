package com.yunke.common.net.request;
public class VoiceBody implements com.yunke.common.net.request.Body {
    private String id;
    private int isCollect;
    private String remark;
    private int voiceLength;
    private String voicePath;
    private String voiceTime;
    private int voiceType;

    public VoiceBody()
    {
        return;
    }

    public VoiceBody(String p1, int p2, String p3, int p4, String p5, String p6, int p7)
    {
        this.id = p1;
        this.voiceType = p2;
        this.voiceTime = p3;
        this.voiceLength = p4;
        this.remark = p5;
        this.voicePath = p6;
        this.isCollect = p7;
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public int getIsCollect()
    {
        return this.isCollect;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public int getVoiceLength()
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

    public int getVoiceType()
    {
        return this.voiceType;
    }

    public com.yunke.common.net.request.VoiceBody setId(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.VoiceBody setIsCollect(int p1)
    {
        this.isCollect = p1;
        return this;
    }

    public com.yunke.common.net.request.VoiceBody setRemark(String p1)
    {
        this.remark = p1;
        return this;
    }

    public com.yunke.common.net.request.VoiceBody setVoiceLength(int p1)
    {
        this.voiceLength = p1;
        return this;
    }

    public com.yunke.common.net.request.VoiceBody setVoicePath(String p1)
    {
        this.voicePath = p1;
        return this;
    }

    public com.yunke.common.net.request.VoiceBody setVoiceTime(String p1)
    {
        this.voiceTime = p1;
        return this;
    }

    public com.yunke.common.net.request.VoiceBody setVoiceType(int p1)
    {
        this.voiceType = p1;
        return this;
    }
}
