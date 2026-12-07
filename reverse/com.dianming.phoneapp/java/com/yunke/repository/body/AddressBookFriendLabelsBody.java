package com.yunke.repository.body;
public final class AddressBookFriendLabelsBody {
    private String contactResultsId;
    private String friendWxId;
    private String remark;
    private String userWxId;

    public AddressBookFriendLabelsBody()
    {
        return;
    }

    public final String getContactResultsId()
    {
        return this.contactResultsId;
    }

    public final String getFriendWxId()
    {
        return this.friendWxId;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getUserWxId()
    {
        return this.userWxId;
    }

    public final void setContactResultsId(String p1)
    {
        this.contactResultsId = p1;
        return;
    }

    public final void setFriendWxId(String p1)
    {
        this.friendWxId = p1;
        return;
    }

    public final void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public final void setUserWxId(String p1)
    {
        this.userWxId = p1;
        return;
    }
}
