package com.yunke.common.net.entity;
public class InvitationInfoEntity implements x2.b {
    private long amount;
    private String bindTime;
    private String createTime;
    private boolean evenNumber;
    private String inviteesId;
    private String inviteesName;
    private String inviteesPhone;

    public InvitationInfoEntity()
    {
        return;
    }

    public long getAmount()
    {
        return this.amount;
    }

    public String getBindTime()
    {
        return this.bindTime;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getInviteesId()
    {
        return this.inviteesId;
    }

    public String getInviteesName()
    {
        return this.inviteesName;
    }

    public String getInviteesPhone()
    {
        return this.inviteesPhone;
    }

    public boolean isEvenNumber()
    {
        return this.evenNumber;
    }

    public void setAmount(long p1)
    {
        this.amount = p1;
        return;
    }

    public void setBindTime(String p1)
    {
        this.bindTime = p1;
        return;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setEvenNumber(boolean p1)
    {
        this.evenNumber = p1;
        return;
    }

    public void setInviteesId(String p1)
    {
        this.inviteesId = p1;
        return;
    }

    public void setInviteesName(String p1)
    {
        this.inviteesName = p1;
        return;
    }

    public void setInviteesPhone(String p1)
    {
        this.inviteesPhone = p1;
        return;
    }
}
