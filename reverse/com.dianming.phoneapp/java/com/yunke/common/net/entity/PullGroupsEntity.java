package com.yunke.common.net.entity;
public class PullGroupsEntity implements x2.b {
    private java.util.List friends;
    private String groupName;
    private String taskKey;
    private String userId;

    public PullGroupsEntity()
    {
        return;
    }

    public java.util.List getFriends()
    {
        return this.friends;
    }

    public String getGroupName()
    {
        return this.groupName;
    }

    public String getTaskKey()
    {
        return this.taskKey;
    }

    public String getUserId()
    {
        return this.userId;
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
