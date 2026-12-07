package com.yunke.repository.db.table;
public final class AutoReplyKeysModel {
    private java.util.Date createTime;
    private int groupId;
    private int id;
    private String key;
    private int matchModel;
    private java.util.Date updateTime;
    private String userId;

    public AutoReplyKeysModel()
    {
        this.userId = "";
        this.key = "";
        return;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final int getGroupId()
    {
        return this.groupId;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final int getMatchModel()
    {
        return this.matchModel;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setGroupId(int p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.key = p2;
        return;
    }

    public final void setMatchModel(int p1)
    {
        this.matchModel = p1;
        return;
    }

    public final void setUpdateTime(java.util.Date p1)
    {
        this.updateTime = p1;
        return;
    }

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }
}
