package com.yunke.repository.body;
public final class SyncWeChatFriendsBody {
    private String friendArea;
    private String friendDesc;
    private String friendNickName;
    private String friendPhone;
    private String friendPhoneRemark;
    private String friendRemark;
    private Integer friendSex;
    private String friendWxId;
    private String id;
    private String labelNames;
    private Integer star;
    private String userWxId;

    public SyncWeChatFriendsBody()
    {
        this.userWxId = "";
        this.friendWxId = "";
        this.star = Integer.valueOf(0);
        return;
    }

    public final String getFriendArea()
    {
        return this.friendArea;
    }

    public final String getFriendDesc()
    {
        return this.friendDesc;
    }

    public final String getFriendNickName()
    {
        return this.friendNickName;
    }

    public final String getFriendPhone()
    {
        return this.friendPhone;
    }

    public final String getFriendPhoneRemark()
    {
        return this.friendPhoneRemark;
    }

    public final String getFriendRemark()
    {
        return this.friendRemark;
    }

    public final Integer getFriendSex()
    {
        return this.friendSex;
    }

    public final String getFriendWxId()
    {
        return this.friendWxId;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getLabelNames()
    {
        return this.labelNames;
    }

    public final Integer getStar()
    {
        return this.star;
    }

    public final String getUserWxId()
    {
        return this.userWxId;
    }

    public final void setFriendArea(String p1)
    {
        this.friendArea = p1;
        return;
    }

    public final void setFriendDesc(String p1)
    {
        this.friendDesc = p1;
        return;
    }

    public final void setFriendNickName(String p1)
    {
        this.friendNickName = p1;
        return;
    }

    public final void setFriendPhone(String p1)
    {
        this.friendPhone = p1;
        return;
    }

    public final void setFriendPhoneRemark(String p1)
    {
        this.friendPhoneRemark = p1;
        return;
    }

    public final void setFriendRemark(String p1)
    {
        this.friendRemark = p1;
        return;
    }

    public final void setFriendSex(Integer p1)
    {
        this.friendSex = p1;
        return;
    }

    public final void setFriendWxId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendWxId = p2;
        return;
    }

    public final void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public final void setLabelNames(String p1)
    {
        this.labelNames = p1;
        return;
    }

    public final void setStar(Integer p1)
    {
        this.star = p1;
        return;
    }

    public final void setUserWxId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userWxId = p2;
        return;
    }
}
