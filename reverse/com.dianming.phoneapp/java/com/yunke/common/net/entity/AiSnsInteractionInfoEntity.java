package com.yunke.common.net.entity;
public class AiSnsInteractionInfoEntity implements x2.b {
    private int frequency;
    private String labels;
    private int like;
    private int limit;
    private String noReplyIds;
    private int range;

    public AiSnsInteractionInfoEntity()
    {
        return;
    }

    public int getFrequency()
    {
        return this.frequency;
    }

    public String getLabels()
    {
        return this.labels;
    }

    public int getLike()
    {
        return this.like;
    }

    public int getLimit()
    {
        return this.limit;
    }

    public String getNoReplyIds()
    {
        return this.noReplyIds;
    }

    public int getRange()
    {
        return this.range;
    }

    public void setFrequency(int p1)
    {
        this.frequency = p1;
        return;
    }

    public void setLabels(String p1)
    {
        this.labels = p1;
        return;
    }

    public void setLike(int p1)
    {
        this.like = p1;
        return;
    }

    public void setLimit(int p1)
    {
        this.limit = p1;
        return;
    }

    public void setNoReplyIds(String p1)
    {
        this.noReplyIds = p1;
        return;
    }

    public void setRange(int p1)
    {
        this.range = p1;
        return;
    }
}
