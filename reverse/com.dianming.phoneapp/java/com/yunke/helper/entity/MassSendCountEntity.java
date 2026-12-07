package com.yunke.helper.entity;
public class MassSendCountEntity implements x2.b {
    private int end;
    private int start;

    public MassSendCountEntity()
    {
        this.start = -1;
        this.end = -1;
        return;
    }

    public com.yunke.helper.entity.MassSendCountEntity end(int p1)
    {
        this.end = p1;
        return this;
    }

    public int getEnd()
    {
        return this.end;
    }

    public int getStart()
    {
        return this.start;
    }

    public void setEnd(int p1)
    {
        this.end = p1;
        return;
    }

    public void setStart(int p1)
    {
        this.start = p1;
        return;
    }

    public com.yunke.helper.entity.MassSendCountEntity start(int p1)
    {
        this.start = p1;
        return this;
    }
}
