package com.yunke.common.net.entity;
public class FriendsEntity implements x2.b {
    private String friendNickname;
    private String friendPhone;
    private String friendWxid;
    private String id;

    public FriendsEntity()
    {
        return;
    }

    public String getFriendNickname()
    {
        return this.friendNickname;
    }

    public String getFriendPhone()
    {
        return this.friendPhone;
    }

    public String getFriendWxid()
    {
        return this.friendWxid;
    }

    public String getId()
    {
        return this.id;
    }

    public void setFriendNickname(String p1)
    {
        this.friendNickname = p1;
        return;
    }

    public void setFriendPhone(String p1)
    {
        this.friendPhone = p1;
        return;
    }

    public void setFriendWxid(String p1)
    {
        this.friendWxid = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }
}
