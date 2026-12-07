package com.yunke.common.net.entity;
public class InvitationInformationEntity implements x2.b {
    private long balance;
    private String inviteNewUrl;
    private String inviteUrl;
    private java.util.List memberPercent;
    private long withdrawal;

    public InvitationInformationEntity()
    {
        return;
    }

    public long getBalance()
    {
        return this.balance;
    }

    public String getInviteNewUrl()
    {
        return this.inviteNewUrl;
    }

    public String getInviteUrl()
    {
        return this.inviteUrl;
    }

    public java.util.List getMemberPercent()
    {
        return this.memberPercent;
    }

    public long getWithdrawal()
    {
        return this.withdrawal;
    }

    public void setBalance(long p1)
    {
        this.balance = p1;
        return;
    }

    public void setInviteNewUrl(String p1)
    {
        this.inviteNewUrl = p1;
        return;
    }

    public void setInviteUrl(String p1)
    {
        this.inviteUrl = p1;
        return;
    }

    public void setMemberPercent(java.util.List p1)
    {
        this.memberPercent = p1;
        return;
    }

    public void setWithdrawal(long p1)
    {
        this.withdrawal = p1;
        return;
    }
}
