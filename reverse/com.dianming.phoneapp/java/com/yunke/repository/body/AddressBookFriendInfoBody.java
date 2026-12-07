package com.yunke.repository.body;
public final class AddressBookFriendInfoBody {
    private String communicationTime;
    private Integer companyWechat;
    private String contactResultsId;
    private String friendWxId;
    private String remark;
    private String salesProgressId;
    private Integer star;
    private String userWxId;

    public AddressBookFriendInfoBody()
    {
        this.star = Integer.valueOf(0);
        return;
    }

    public final String getCommunicationTime()
    {
        return this.communicationTime;
    }

    public final Integer getCompanyWechat()
    {
        return this.companyWechat;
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

    public final String getSalesProgressId()
    {
        return this.salesProgressId;
    }

    public final Integer getStar()
    {
        return this.star;
    }

    public final String getUserWxId()
    {
        return this.userWxId;
    }

    public final void setCommunicationTime(String p1)
    {
        this.communicationTime = p1;
        return;
    }

    public final void setCompanyWechat(Integer p1)
    {
        this.companyWechat = p1;
        return;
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

    public final void setSalesProgressId(String p1)
    {
        this.salesProgressId = p1;
        return;
    }

    public final void setStar(Integer p1)
    {
        this.star = p1;
        return;
    }

    public final void setUserWxId(String p1)
    {
        this.userWxId = p1;
        return;
    }
}
