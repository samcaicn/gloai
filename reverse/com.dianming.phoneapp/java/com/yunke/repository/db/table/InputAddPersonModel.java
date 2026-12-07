package com.yunke.repository.db.table;
public final class InputAddPersonModel {
    private java.util.Date createTime;
    private String friendKey;
    private boolean select;
    private int state;
    private String userId;

    public InputAddPersonModel()
    {
        this.userId = "";
        this.friendKey = "";
        return;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final String getFriendKey()
    {
        return this.friendKey;
    }

    public final boolean getSelect()
    {
        return this.select;
    }

    public final int getState()
    {
        return this.state;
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

    public final void setFriendKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendKey = p2;
        return;
    }

    public final void setSelect(boolean p1)
    {
        this.select = p1;
        return;
    }

    public final void setState(int p1)
    {
        this.state = p1;
        return;
    }

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }
}
