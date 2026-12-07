package com.yunke.repository.db.table;
public final class WechatFriendInformationModel implements java.io.Serializable {
    private String avatarLocalPath;
    private java.util.Date avatarSyncTime;
    private java.util.Date avatarUpdateTime;
    private Integer channel;
    private Integer communicationStatus;
    private String communicationTime;
    private Integer companyWechat;
    private String contactResultsStr;
    private java.util.Date createTime;
    private String friendArea;
    private String friendDesc;
    private String friendHeaderUrl;
    private String friendNickName;
    private String friendPhone;
    private String friendPhoneRemark;
    private String friendRemark;
    private Integer friendSex;
    private String friendWxId;
    private String id;
    private String labelNames;
    private java.util.Date localCommunicationTime;
    private String personalWechat;
    private String remark;
    private String salesProgressStr;
    private boolean select;
    private Integer source;
    private Integer star;
    private java.util.Date syncTime;
    private boolean top;
    private java.util.Date updateTime;
    private String userId;
    private String userWxId;

    public WechatFriendInformationModel()
    {
        this.userId = "";
        this.userWxId = "";
        this.friendWxId = "";
        this.star = Integer.valueOf(0);
        return;
    }

    public final String getAvatarLocalPath()
    {
        return this.avatarLocalPath;
    }

    public final java.util.Date getAvatarSyncTime()
    {
        return this.avatarSyncTime;
    }

    public final java.util.Date getAvatarUpdateTime()
    {
        return this.avatarUpdateTime;
    }

    public final Integer getChannel()
    {
        return this.channel;
    }

    public final Integer getCommunicationStatus()
    {
        return this.communicationStatus;
    }

    public final String getCommunicationTime()
    {
        return this.communicationTime;
    }

    public final Integer getCompanyWechat()
    {
        return this.companyWechat;
    }

    public final String getContactResultsStr()
    {
        return this.contactResultsStr;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final String getFriendArea()
    {
        return this.friendArea;
    }

    public final String getFriendDesc()
    {
        return this.friendDesc;
    }

    public final String getFriendHeaderUrl()
    {
        return this.friendHeaderUrl;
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

    public final java.util.Date getLocalCommunicationTime()
    {
        return this.localCommunicationTime;
    }

    public final String getPersonalWechat()
    {
        return this.personalWechat;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getSalesProgressStr()
    {
        return this.salesProgressStr;
    }

    public final boolean getSelect()
    {
        return this.select;
    }

    public final Integer getSource()
    {
        return this.source;
    }

    public final Integer getStar()
    {
        return this.star;
    }

    public final java.util.Date getSyncTime()
    {
        return this.syncTime;
    }

    public final boolean getTop()
    {
        return this.top;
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

    public final void setAvatarLocalPath(String p1)
    {
        this.avatarLocalPath = p1;
        return;
    }

    public final void setAvatarSyncTime(java.util.Date p1)
    {
        this.avatarSyncTime = p1;
        return;
    }

    public final void setAvatarUpdateTime(java.util.Date p1)
    {
        this.avatarUpdateTime = p1;
        return;
    }

    public final void setChannel(Integer p1)
    {
        this.channel = p1;
        return;
    }

    public final void setCommunicationStatus(Integer p1)
    {
        this.communicationStatus = p1;
        return;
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

    public final void setContactResultsStr(String p1)
    {
        this.contactResultsStr = p1;
        return;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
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

    public final void setFriendHeaderUrl(String p1)
    {
        this.friendHeaderUrl = p1;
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

    public final void setLocalCommunicationTime(java.util.Date p1)
    {
        this.localCommunicationTime = p1;
        return;
    }

    public final void setPersonalWechat(String p1)
    {
        this.personalWechat = p1;
        return;
    }

    public final void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public final void setSalesProgressStr(String p1)
    {
        this.salesProgressStr = p1;
        return;
    }

    public final void setSelect(boolean p1)
    {
        this.select = p1;
        return;
    }

    public final void setSource(Integer p1)
    {
        this.source = p1;
        return;
    }

    public final void setStar(Integer p1)
    {
        this.star = p1;
        return;
    }

    public final void setSyncTime(java.util.Date p1)
    {
        this.syncTime = p1;
        return;
    }

    public final void setTop(boolean p1)
    {
        this.top = p1;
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
