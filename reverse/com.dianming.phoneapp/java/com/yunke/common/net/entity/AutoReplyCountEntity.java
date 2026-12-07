package com.yunke.common.net.entity;
public class AutoReplyCountEntity implements x2.b {
    private double consumedPoints;
    private com.yunke.common.net.entity.AutoReplyEntity customReply;
    private com.yunke.common.net.entity.AutoReplyEntity defaultReply;
    private int today;
    private int total;

    public AutoReplyCountEntity()
    {
        return;
    }

    public double getConsumedPoints()
    {
        return this.consumedPoints;
    }

    public com.yunke.common.net.entity.AutoReplyEntity getCustomReply()
    {
        return this.customReply;
    }

    public com.yunke.common.net.entity.AutoReplyEntity getDefaultReply()
    {
        return this.defaultReply;
    }

    public int getToday()
    {
        return this.today;
    }

    public int getTotal()
    {
        return this.total;
    }

    public void setConsumedPoints(double p1)
    {
        this.consumedPoints = p1;
        return;
    }

    public void setCustomReply(com.yunke.common.net.entity.AutoReplyEntity p1)
    {
        this.customReply = p1;
        return;
    }

    public void setDefaultReply(com.yunke.common.net.entity.AutoReplyEntity p1)
    {
        this.defaultReply = p1;
        return;
    }

    public void setToday(int p1)
    {
        this.today = p1;
        return;
    }

    public void setTotal(int p1)
    {
        this.total = p1;
        return;
    }
}
