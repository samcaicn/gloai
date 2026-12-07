package com.yunke.common.net.entity;
public class LzhAddFriendInfo implements x2.b {
    private String cusPhone;
    private Long id;

    public LzhAddFriendInfo()
    {
        return;
    }

    public String getCusPhone()
    {
        return this.cusPhone;
    }

    public Long getId()
    {
        return this.id;
    }

    public void setCusPhone(String p1)
    {
        this.cusPhone = p1;
        return;
    }

    public void setId(Long p1)
    {
        this.id = p1;
        return;
    }
}
