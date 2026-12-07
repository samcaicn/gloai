package com.yunke.repository.db.table;
public final class AutoSendFriendsModel {
    private String friendName;
    private int id;
    private java.util.Date sendDate;
    private String userId;

    public AutoSendFriendsModel()
    {
        this.userId = "";
        this.friendName = "";
        return;
    }

    public final String getFriendName()
    {
        return this.friendName;
    }

    public final int getId()
    {
        return this.id;
    }

    public final java.util.Date getSendDate()
    {
        return this.sendDate;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final void setFriendName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendName = p2;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setSendDate(java.util.Date p1)
    {
        this.sendDate = p1;
        return;
    }

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }
}
