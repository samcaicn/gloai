package com.yunke.repository.db.table;
public final class WechatFriendOperationRecordModel {
    private java.util.Date communicationTime;
    private Integer companyWechat;
    private String contactResultsId;
    private String friendWxId;
    private Integer id;
    private String remark;
    private String salesProgressId;
    private java.util.Date syncTime;
    private Integer type;
    private String userId;
    private String userWxId;

    public WechatFriendOperationRecordModel()
    {
        this.userId = "";
        this.userWxId = "";
        this.friendWxId = "";
        return;
    }

    public final java.util.Date getCommunicationTime()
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

    public final Integer getId()
    {
        return this.id;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getSalesProgressId()
    {
        return this.salesProgressId;
    }

    public final java.util.Date getSyncTime()
    {
        return this.syncTime;
    }

    public final Integer getType()
    {
        return this.type;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getUserWxId()
    {
        return this.userWxId;
    }

    public final void setCommunicationTime(java.util.Date p1)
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

    public final void setFriendWxId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendWxId = p2;
        return;
    }

    public final void setId(Integer p1)
    {
        this.id = p1;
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

    public final void setSyncTime(java.util.Date p1)
    {
        this.syncTime = p1;
        return;
    }

    public final void setType(Integer p1)
    {
        this.type = p1;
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
