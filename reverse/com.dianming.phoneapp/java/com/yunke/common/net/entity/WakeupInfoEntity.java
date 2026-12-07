package com.yunke.common.net.entity;
public class WakeupInfoEntity implements x2.b {
    private int num;
    private String userWxAlias;
    private String userWxId;
    private String userWxNickName;

    public WakeupInfoEntity()
    {
        return;
    }

    public int getNum()
    {
        return this.num;
    }

    public String getUserWxAlias()
    {
        return this.userWxAlias;
    }

    public String getUserWxId()
    {
        return this.userWxId;
    }

    public String getUserWxNickName()
    {
        return this.userWxNickName;
    }

    public void setNum(int p1)
    {
        this.num = p1;
        return;
    }

    public void setUserWxAlias(String p1)
    {
        this.userWxAlias = p1;
        return;
    }

    public void setUserWxId(String p1)
    {
        this.userWxId = p1;
        return;
    }

    public void setUserWxNickName(String p1)
    {
        this.userWxNickName = p1;
        return;
    }
}
