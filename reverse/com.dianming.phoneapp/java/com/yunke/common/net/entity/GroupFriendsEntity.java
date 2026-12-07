package com.yunke.common.net.entity;
public class GroupFriendsEntity implements x2.b {
    private int action;
    private int id;
    private String nickname;
    private int type;

    public GroupFriendsEntity()
    {
        return;
    }

    public int getAction()
    {
        return this.action;
    }

    public int getId()
    {
        return this.id;
    }

    public String getNickname()
    {
        return this.nickname;
    }

    public int getType()
    {
        return this.type;
    }

    public void setAction(int p1)
    {
        this.action = p1;
        return;
    }

    public void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public void setNickname(String p1)
    {
        this.nickname = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }
}
