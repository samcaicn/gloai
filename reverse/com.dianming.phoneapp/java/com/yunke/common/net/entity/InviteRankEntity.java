package com.yunke.common.net.entity;
public class InviteRankEntity implements x2.b {
    private long amount;
    private int number;
    private String userAvatar;
    private String userId;
    private String userName;

    public InviteRankEntity()
    {
        return;
    }

    public long getAmount()
    {
        return this.amount;
    }

    public int getNumber()
    {
        return this.number;
    }

    public String getUserAvatar()
    {
        return this.userAvatar;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public String getUserName()
    {
        return this.userName;
    }

    public void setAmount(long p1)
    {
        this.amount = p1;
        return;
    }

    public void setNumber(int p1)
    {
        this.number = p1;
        return;
    }

    public void setUserAvatar(String p1)
    {
        this.userAvatar = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public void setUserName(String p1)
    {
        this.userName = p1;
        return;
    }
}
