package com.yunke.common.net.entity;
public class AppletInfoEntity implements x2.b {
    private String inviteTeamCardUrl;
    private String inviteTeamText;

    public AppletInfoEntity()
    {
        return;
    }

    public String getInviteTeamCardUrl()
    {
        return this.inviteTeamCardUrl;
    }

    public String getInviteTeamText()
    {
        return this.inviteTeamText;
    }

    public void setInviteTeamCardUrl(String p1)
    {
        this.inviteTeamCardUrl = p1;
        return;
    }

    public void setInviteTeamText(String p1)
    {
        this.inviteTeamText = p1;
        return;
    }
}
