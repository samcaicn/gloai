package com.yunke.repository.db.table;
public final class AddressBookFriendModel implements java.io.Serializable {
    private String avatarLocalPath;
    private String friendArea;
    private String friendNickName;
    private String friendPhoneRemark;
    private String friendRemark;
    private int friendSex;
    private int id;

    public AddressBookFriendModel()
    {
        return;
    }

    public final String getAvatarLocalPath()
    {
        return this.avatarLocalPath;
    }

    public final String getFriendArea()
    {
        return this.friendArea;
    }

    public final String getFriendNickName()
    {
        return this.friendNickName;
    }

    public final String getFriendPhoneRemark()
    {
        return this.friendPhoneRemark;
    }

    public final String getFriendRemark()
    {
        return this.friendRemark;
    }

    public final int getFriendSex()
    {
        return this.friendSex;
    }

    public final int getId()
    {
        return this.id;
    }

    public final void setAvatarLocalPath(String p1)
    {
        this.avatarLocalPath = p1;
        return;
    }

    public final void setFriendArea(String p1)
    {
        this.friendArea = p1;
        return;
    }

    public final void setFriendNickName(String p1)
    {
        this.friendNickName = p1;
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

    public final void setFriendSex(int p1)
    {
        this.friendSex = p1;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }
}
