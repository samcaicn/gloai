package com.yunke.common.net.request;
public class InviteBindBody implements com.yunke.common.net.request.Body {
    private String inviteesAppOpenid;
    private String inviteesUnionid;

    public InviteBindBody()
    {
        return;
    }

    public String getInviteesAppOpenid()
    {
        return this.inviteesAppOpenid;
    }

    public String getInviteesUnionid()
    {
        return this.inviteesUnionid;
    }

    public com.yunke.common.net.request.InviteBindBody inviteesAppOpenid(String p1)
    {
        this.inviteesAppOpenid = p1;
        return this;
    }

    public com.yunke.common.net.request.InviteBindBody inviteesUnionid(String p1)
    {
        this.inviteesUnionid = p1;
        return this;
    }
}
