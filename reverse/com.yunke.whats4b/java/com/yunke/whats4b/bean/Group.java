package com.yunke.whats4b.bean;
public class Group {
    String groupFriendCount;
    String groupId;
    String groupName;
    String seqId;

    public Group()
    {
        return;
    }

    public Group(String p1, String p2, String p3, String p4)
    {
        this.groupId = p1;
        this.groupName = p2;
        this.groupFriendCount = p3;
        this.seqId = p4;
        return;
    }

    public String getGroupFriendCount()
    {
        return this.groupFriendCount;
    }

    public String getGroupId()
    {
        return this.groupId;
    }

    public String getGroupName()
    {
        return this.groupName;
    }

    public String getSeqId()
    {
        return this.seqId;
    }

    public void setGroupFriendCount(String p1)
    {
        this.groupFriendCount = p1;
        return;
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

    public void setSeqId(String p1)
    {
        this.seqId = p1;
        return;
    }
}
