package com.yunke.common.net.entity;
public class MsgNotReadEntity implements x2.b {
    private int browseNum;
    private int sysNum;
    private int taskNum;

    public MsgNotReadEntity()
    {
        return;
    }

    public int getBrowseNum()
    {
        return this.browseNum;
    }

    public int getNotReadCount()
    {
        return ((this.taskNum + this.sysNum) + this.browseNum);
    }

    public int getSysNum()
    {
        return this.sysNum;
    }

    public int getTaskNum()
    {
        return this.taskNum;
    }

    public void setBrowseNum(int p1)
    {
        this.browseNum = p1;
        return;
    }

    public void setSysNum(int p1)
    {
        this.sysNum = p1;
        return;
    }

    public void setTaskNum(int p1)
    {
        this.taskNum = p1;
        return;
    }
}
