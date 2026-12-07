package com.yunke.common.net.entity;
public class VoiceCharacterEntity implements x2.b {
    private String Text;
    private long begin_time;
    private double emotion_value;
    private long end_time;

    public VoiceCharacterEntity()
    {
        return;
    }

    public long getBegin_time()
    {
        return this.begin_time;
    }

    public double getEmotion_value()
    {
        return this.emotion_value;
    }

    public long getEnd_time()
    {
        return this.end_time;
    }

    public String getText()
    {
        return this.Text;
    }

    public void setBegin_time(long p1)
    {
        this.begin_time = p1;
        return;
    }

    public void setEmotion_value(double p1)
    {
        this.emotion_value = p1;
        return;
    }

    public void setEnd_time(long p1)
    {
        this.end_time = p1;
        return;
    }

    public void setText(String p1)
    {
        this.Text = p1;
        return;
    }
}
