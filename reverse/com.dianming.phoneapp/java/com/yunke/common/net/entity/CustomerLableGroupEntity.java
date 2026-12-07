package com.yunke.common.net.entity;
public class CustomerLableGroupEntity implements x2.b {
    private String groupId;
    private String groupName;
    private java.util.List tags;

    public CustomerLableGroupEntity()
    {
        return;
    }

    public String getGroupId()
    {
        return this.groupId;
    }

    public String getGroupName()
    {
        return this.groupName;
    }

    public java.util.List getTags()
    {
        return this.tags;
    }

    public void setGroupId(String p1)
    {
        this.groupId = p1;
        return;
    }

    public void setGroupName(String p1)
    {
        this.groupName = p1;
        return;
    }

    public void setTags(java.util.List p1)
    {
        this.tags = p1;
        return;
    }
}
