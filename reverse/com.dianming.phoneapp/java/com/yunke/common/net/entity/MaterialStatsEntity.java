package com.yunke.common.net.entity;
public class MaterialStatsEntity implements x2.b {
    private int shareNum;
    private int sharePeopleNum;
    private java.util.List users;

    public MaterialStatsEntity()
    {
        return;
    }

    public int getShareNum()
    {
        return this.shareNum;
    }

    public int getSharePeopleNum()
    {
        return this.sharePeopleNum;
    }

    public java.util.List getUsers()
    {
        return this.users;
    }

    public void setShareNum(int p1)
    {
        this.shareNum = p1;
        return;
    }

    public void setSharePeopleNum(int p1)
    {
        this.sharePeopleNum = p1;
        return;
    }

    public void setUsers(java.util.List p1)
    {
        this.users = p1;
        return;
    }
}
