package com.yunke.common.net.entity;
public class CustomerProfileHistoryEntity implements x2.b {
    private String createTime;
    private String id;
    private String reply;

    public CustomerProfileHistoryEntity()
    {
        return;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getId()
    {
        return this.id;
    }

    public String getReply()
    {
        return this.reply;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setReply(String p1)
    {
        this.reply = p1;
        return;
    }
}
