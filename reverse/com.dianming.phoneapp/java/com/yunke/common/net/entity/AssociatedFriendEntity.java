package com.yunke.common.net.entity;
public class AssociatedFriendEntity implements x2.b {
    private String createTime;
    private String cwxAlias;
    private String cwxNickname;
    private String headImg;
    private String phone;

    public AssociatedFriendEntity()
    {
        return;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getCwxAlias()
    {
        return this.cwxAlias;
    }

    public String getCwxNickname()
    {
        return this.cwxNickname;
    }

    public String getHeadImg()
    {
        return this.headImg;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setCwxAlias(String p1)
    {
        this.cwxAlias = p1;
        return;
    }

    public void setCwxNickname(String p1)
    {
        this.cwxNickname = p1;
        return;
    }

    public void setHeadImg(String p1)
    {
        this.headImg = p1;
        return;
    }

    public void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }
}
