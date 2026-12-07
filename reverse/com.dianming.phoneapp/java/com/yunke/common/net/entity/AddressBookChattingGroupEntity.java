package com.yunke.common.net.entity;
public class AddressBookChattingGroupEntity implements java.io.Serializable {
    private String friendNickName;
    private String friendWxid;

    public AddressBookChattingGroupEntity()
    {
        return;
    }

    public String getFriendNickName()
    {
        return this.friendNickName;
    }

    public String getFriendWxid()
    {
        return this.friendWxid;
    }

    public com.yunke.common.net.entity.AddressBookChattingGroupEntity setFriendNickName(String p1)
    {
        this.friendNickName = p1;
        return this;
    }

    public com.yunke.common.net.entity.AddressBookChattingGroupEntity setFriendWxid(String p1)
    {
        this.friendWxid = p1;
        return this;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AddressBookChattingGroupEntity{friendWxid=\'");
        v0_1.append(this.friendWxid);
        v0_1.append(39);
        v0_1.append(", friendNickName=\'");
        v0_1.append(this.friendNickName);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
