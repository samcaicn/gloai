package com.yunke.common.net.request;
public class AuFriendBody implements com.yunke.common.net.request.Body {
    private String friendName;
    private String friendPhone;

    public AuFriendBody()
    {
        return;
    }

    public String getFriendName()
    {
        return this.friendName;
    }

    public String getFriendPhone()
    {
        return this.friendPhone;
    }

    public com.yunke.common.net.request.AuFriendBody setFriendName(String p1)
    {
        this.friendName = p1;
        return this;
    }

    public com.yunke.common.net.request.AuFriendBody setFriendPhone(String p1)
    {
        this.friendPhone = p1;
        return this;
    }
}
