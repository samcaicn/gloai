package com.yunke.common.net.entity;
public class EditRemarkEntity implements x2.b {
    private String friendNickname;
    private String friendPhone;
    private String friendWxid;
    private String id;
    private int method;
    private String remark;
    private String taskKey;
    private String userId;

    public EditRemarkEntity()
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

    public int getMethod()
    {
        return this.method;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public String getTaskKey()
    {
        return this.taskKey;
    }

    public String getUserId()
    {
        return this.userId;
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

    public void setMethod(int p1)
    {
        this.method = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public void setTaskKey(String p1)
    {
        this.taskKey = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }
}
