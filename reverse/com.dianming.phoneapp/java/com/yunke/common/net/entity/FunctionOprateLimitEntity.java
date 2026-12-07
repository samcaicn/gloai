package com.yunke.common.net.entity;
public class FunctionOprateLimitEntity implements x2.b {
    private int addFirendIntervalTime;
    private int addFriendActiveCountPerDay;
    private int addFriendActiveCountPerTime;
    private int addFriendPassiveCountPerDay;
    private int addFriendPassiveCountPerTime;
    private int addGroupFriendActiveCountPerDay;
    private int addGroupFriendActiveCountPerTime;
    private int addNearFriendActiveCountPerDay;
    private int assFriendIntervalTime;
    private int assFriendNum;
    private int batchSendMsgCountPerHourMax;
    private int batchSendMsgDurationMax;
    private int batchSendMsgDurationMin;
    private int massSendFriendCountPerDay;
    private int massSendGroupCountPerDay;
    private int wwAddFriendActiveCountPerDay;

    public FunctionOprateLimitEntity()
    {
        this.addFriendActiveCountPerDay = 2147483647;
        this.addFriendActiveCountPerTime = 2147483647;
        this.addFriendPassiveCountPerDay = 300;
        this.batchSendMsgDurationMin = 0;
        this.addFirendIntervalTime = 0;
        this.batchSendMsgDurationMax = 0;
        this.batchSendMsgCountPerHourMax = 2147483647;
        this.wwAddFriendActiveCountPerDay = 500;
        this.assFriendNum = 100;
        this.assFriendIntervalTime = 60;
        this.addGroupFriendActiveCountPerDay = 2147483647;
        this.addGroupFriendActiveCountPerTime = 2147483647;
        this.addNearFriendActiveCountPerDay = 2147483647;
        this.addFriendPassiveCountPerTime = 2147483647;
        this.massSendFriendCountPerDay = 2147483647;
        this.massSendGroupCountPerDay = 2147483647;
        return;
    }

    public com.yunke.common.net.entity.FunctionOprateLimitEntity addFriendActiveCountPerDay(int p1)
    {
        this.addFriendActiveCountPerDay = p1;
        return this;
    }

    public com.yunke.common.net.entity.FunctionOprateLimitEntity addFriendActiveCountPerTime(int p1)
    {
        this.addFriendActiveCountPerTime = p1;
        return this;
    }

    public com.yunke.common.net.entity.FunctionOprateLimitEntity addFriendPassiveCountPerDay(int p1)
    {
        this.addFriendPassiveCountPerDay = p1;
        return this;
    }

    public com.yunke.common.net.entity.FunctionOprateLimitEntity batchSendMsgCountPerHourMax(int p1)
    {
        this.batchSendMsgCountPerHourMax = p1;
        return this;
    }

    public com.yunke.common.net.entity.FunctionOprateLimitEntity batchSendMsgDurationMax(int p1)
    {
        this.batchSendMsgDurationMax = p1;
        return this;
    }

    public com.yunke.common.net.entity.FunctionOprateLimitEntity batchSendMsgDurationMin(int p1)
    {
        this.batchSendMsgDurationMin = p1;
        return this;
    }

    public int getAddFirendIntervalTime()
    {
        return this.addFirendIntervalTime;
    }

    public int getAddFriendActiveCountPerDay()
    {
        return this.addFriendActiveCountPerDay;
    }

    public int getAddFriendActiveCountPerTime()
    {
        return this.addFriendActiveCountPerTime;
    }

    public int getAddFriendPassiveCountPerDay()
    {
        return this.addFriendPassiveCountPerDay;
    }

    public int getAssFriendIntervalTime()
    {
        return this.assFriendIntervalTime;
    }

    public int getAssFriendNum()
    {
        return this.assFriendNum;
    }

    public int getBatchSendMsgCountPerHourMax()
    {
        return this.batchSendMsgCountPerHourMax;
    }

    public int getBatchSendMsgDurationMax()
    {
        return this.batchSendMsgDurationMax;
    }

    public int getBatchSendMsgDurationMin()
    {
        return this.batchSendMsgDurationMin;
    }

    public int getWwAddFriendActiveCountPerDay()
    {
        return this.wwAddFriendActiveCountPerDay;
    }

    public void setAddFirendIntervalTime(int p1)
    {
        this.addFirendIntervalTime = p1;
        return;
    }

    public void setAddFriendActiveCountPerDay(int p1)
    {
        this.addFriendActiveCountPerDay = p1;
        return;
    }

    public void setAddFriendActiveCountPerTime(int p1)
    {
        this.addFriendActiveCountPerTime = p1;
        return;
    }

    public void setAddFriendPassiveCountPerDay(int p1)
    {
        this.addFriendPassiveCountPerDay = p1;
        return;
    }

    public void setAssFriendIntervalTime(int p1)
    {
        this.assFriendIntervalTime = p1;
        return;
    }

    public void setAssFriendNum(int p1)
    {
        this.assFriendNum = p1;
        return;
    }

    public void setBatchSendMsgCountPerHourMax(int p1)
    {
        this.batchSendMsgCountPerHourMax = p1;
        return;
    }

    public void setBatchSendMsgDurationMax(int p1)
    {
        this.batchSendMsgDurationMax = p1;
        return;
    }

    public void setBatchSendMsgDurationMin(int p1)
    {
        this.batchSendMsgDurationMin = p1;
        return;
    }

    public void setWwAddFriendActiveCountPerDay(int p1)
    {
        this.wwAddFriendActiveCountPerDay = p1;
        return;
    }
}
