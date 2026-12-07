package com.yunke.common.net.entity;
public class InvitationBoundEntity implements x2.b {
    private String inviteesName;
    private String inviteesPhone;
    private String registerTime;

    public InvitationBoundEntity()
    {
        return;
    }

    public String getInviteesName()
    {
        return this.inviteesName;
    }

    public String getInviteesPhone()
    {
        return this.inviteesPhone;
    }

    public String getRegisterTime()
    {
        return this.registerTime;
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

    public void setRegisterTime(String p1)
    {
        this.registerTime = p1;
        return;
    }
}
