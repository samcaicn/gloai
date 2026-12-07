package com.yunke.common.net.entity;
public class TaskMassFriendsEntity implements x2.b {
    private boolean isAddFriend;
    private String message;
    private String nickName;
    private String phone;
    private boolean preferContactsSearch;
    private String remark;
    private String userAdditionalField1;
    private String wechat;

    public TaskMassFriendsEntity()
    {
        return;
    }

    public String getMessage()
    {
        return this.message;
    }

    public String getNickName()
    {
        return this.nickName;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public String getUserAdditionalField1()
    {
        return this.userAdditionalField1;
    }

    public String getWechat()
    {
        return this.wechat;
    }

    public boolean isAddFriend()
    {
        return this.isAddFriend;
    }

    public boolean isPreferContactsSearch()
    {
        return this.preferContactsSearch;
    }

    public void setAddFriend(boolean p1)
    {
        this.isAddFriend = p1;
        return;
    }

    public void setMessage(String p1)
    {
        this.message = p1;
        return;
    }

    public void setNickName(String p1)
    {
        this.nickName = p1;
        return;
    }

    public void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }

    public void setPreferContactsSearch(boolean p1)
    {
        this.preferContactsSearch = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public void setUserAdditionalField1(String p1)
    {
        this.userAdditionalField1 = p1;
        return;
    }

    public void setWechat(String p1)
    {
        this.wechat = p1;
        return;
    }
}
