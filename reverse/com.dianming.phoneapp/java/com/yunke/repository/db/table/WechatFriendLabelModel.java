package com.yunke.repository.db.table;
public final class WechatFriendLabelModel {
    private String backgroundColor;
    private java.util.Date createTime;
    private String friendWxId;
    private String labelName;
    private Boolean startLabel;
    private java.util.Date updateTime;
    private String userId;
    private String userWxId;

    public WechatFriendLabelModel()
    {
        this.userId = "";
        this.userWxId = "";
        this.friendWxId = "";
        this.labelName = "";
        this.startLabel = Boolean.FALSE;
        this.backgroundColor = "";
        return;
    }

    public final String getBackgroundColor()
    {
        return this.backgroundColor;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final String getFriendWxId()
    {
        return this.friendWxId;
    }

    public final String getLabelName()
    {
        return this.labelName;
    }

    public final Boolean getStartLabel()
    {
        return this.startLabel;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getUserWxId()
    {
        return this.userWxId;
    }

    public final void setBackgroundColor(String p1)
    {
        this.backgroundColor = p1;
        return;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setFriendWxId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendWxId = p2;
        return;
    }

    public final void setLabelName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.labelName = p2;
        return;
    }

    public final void setStartLabel(Boolean p1)
    {
        this.startLabel = p1;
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

    public final void setUserWxId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userWxId = p2;
        return;
    }
}
