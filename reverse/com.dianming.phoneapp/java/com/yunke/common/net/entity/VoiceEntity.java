package com.yunke.common.net.entity;
public class VoiceEntity implements x2.b {
    private boolean equalTime;
    private String id;
    private String isCollect;
    private boolean isPlay;
    private int pageNum;
    private int pageSize;
    private String remark;
    private boolean toCharacter;
    private String voiceLength;
    private String voicePath;
    private String voiceText;
    private String voiceTime;
    private String voiceType;

    public VoiceEntity()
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

    public int getPageNum()
    {
        return this.pageNum;
    }

    public int getPageSize()
    {
        return this.pageSize;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public String getVoiceLength()
    {
        return this.voiceLength;
    }

    public String getVoicePath()
    {
        return this.voicePath;
    }

    public String getVoiceText()
    {
        return this.voiceText;
    }

    public String getVoiceTime()
    {
        return this.voiceTime;
    }

    public String getVoiceType()
    {
        return this.voiceType;
    }

    public boolean isEqualTime()
    {
        return this.equalTime;
    }

    public boolean isPlay()
    {
        return this.isPlay;
    }

    public boolean isToCharacter()
    {
        return this.toCharacter;
    }

    public void setEqualTime(boolean p1)
    {
        this.equalTime = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setIsCollect(String p1)
    {
        this.isCollect = p1;
        return;
    }

    public void setPageNum(int p1)
    {
        this.pageNum = p1;
        return;
    }

    public void setPageSize(int p1)
    {
        this.pageSize = p1;
        return;
    }

    public void setPlay(boolean p1)
    {
        this.isPlay = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public void setToCharacter(boolean p1)
    {
        this.toCharacter = p1;
        return;
    }

    public void setVoiceLength(String p1)
    {
        this.voiceLength = p1;
        return;
    }

    public void setVoicePath(String p1)
    {
        this.voicePath = p1;
        return;
    }

    public void setVoiceText(String p1)
    {
        this.voiceText = p1;
        return;
    }

    public void setVoiceTime(String p1)
    {
        this.voiceTime = p1;
        return;
    }

    public void setVoiceType(String p1)
    {
        this.voiceType = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("VoiceEntity{id=\'");
        v0_1.append(this.id);
        v0_1.append(39);
        v0_1.append(", voiceType=\'");
        v0_1.append(this.voiceType);
        v0_1.append(39);
        v0_1.append(", voiceTime=\'");
        v0_1.append(this.voiceTime);
        v0_1.append(39);
        v0_1.append(", voiceLength=\'");
        v0_1.append(this.voiceLength);
        v0_1.append(39);
        v0_1.append(", remark=\'");
        v0_1.append(this.remark);
        v0_1.append(39);
        v0_1.append(", voicePath=\'");
        v0_1.append(this.voicePath);
        v0_1.append(39);
        v0_1.append(", isCollect=\'");
        v0_1.append(this.isCollect);
        v0_1.append(39);
        v0_1.append(", pageNum=");
        v0_1.append(this.pageNum);
        v0_1.append(", pageSize=");
        v0_1.append(this.pageSize);
        v0_1.append(", isPlay=");
        v0_1.append(this.isPlay);
        v0_1.append(", voiceText=\'");
        v0_1.append(this.voiceText);
        v0_1.append(39);
        v0_1.append(", equalTime=");
        v0_1.append(this.equalTime);
        v0_1.append(125);
        return v0_1.toString();
    }
}
