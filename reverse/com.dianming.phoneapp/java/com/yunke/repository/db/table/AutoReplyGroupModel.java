package com.yunke.repository.db.table;
public final class AutoReplyGroupModel {
    private long count;
    private java.util.Date createTime;
    private long endTime;
    private String groupName;
    private int id;
    private Integer largeLanguageModel;
    private Integer library;
    private Boolean messageSwitch;
    private String pid;
    private Integer sendTime;
    private String source;
    private long startTime;
    private String suffix;
    private java.util.Date updateTime;
    private String userId;
    private String wechatLabel;

    public AutoReplyGroupModel()
    {
        this.userId = "";
        this.groupName = "";
        this.wechatLabel = "";
        this.suffix = "";
        this.messageSwitch = Boolean.FALSE;
        Integer v1_0 = Integer.valueOf(0);
        this.sendTime = v1_0;
        this.library = v1_0;
        this.largeLanguageModel = v1_0;
        this.pid = "";
        this.source = "";
        return;
    }

    public final long getCount()
    {
        return this.count;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final String getGroupName()
    {
        return this.groupName;
    }

    public final int getId()
    {
        return this.id;
    }

    public final Integer getLargeLanguageModel()
    {
        return this.largeLanguageModel;
    }

    public final Integer getLibrary()
    {
        return this.library;
    }

    public final Boolean getMessageSwitch()
    {
        return this.messageSwitch;
    }

    public final String getPid()
    {
        return this.pid;
    }

    public final Integer getSendTime()
    {
        return this.sendTime;
    }

    public final String getSource()
    {
        return this.source;
    }

    public final long getStartTime()
    {
        return this.startTime;
    }

    public final String getSuffix()
    {
        return this.suffix;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getWechatLabel()
    {
        return this.wechatLabel;
    }

    public final void setCount(long p1)
    {
        this.count = p1;
        return;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setEndTime(long p1)
    {
        this.endTime = p1;
        return;
    }

    public final void setGroupName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupName = p2;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setLargeLanguageModel(Integer p1)
    {
        this.largeLanguageModel = p1;
        return;
    }

    public final void setLibrary(Integer p1)
    {
        this.library = p1;
        return;
    }

    public final void setMessageSwitch(Boolean p1)
    {
        this.messageSwitch = p1;
        return;
    }

    public final void setPid(String p1)
    {
        this.pid = p1;
        return;
    }

    public final void setSendTime(Integer p1)
    {
        this.sendTime = p1;
        return;
    }

    public final void setSource(String p1)
    {
        this.source = p1;
        return;
    }

    public final void setStartTime(long p1)
    {
        this.startTime = p1;
        return;
    }

    public final void setSuffix(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.suffix = p2;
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

    public final void setWechatLabel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wechatLabel = p2;
        return;
    }
}
