package com.yunke.repository.db.table;
public final class AiSnsInteractionModel {
    private String content;
    private java.util.Date createTime;
    private int id;
    private String like;
    private String md5;
    private String reply;
    private java.util.Date replyTime;
    private String status;
    private String userId;
    private String wxNickName;

    public AiSnsInteractionModel()
    {
        this.userId = "";
        this.md5 = "";
        this.wxNickName = "";
        this.content = "";
        this.reply = "";
        this.like = "";
        this.status = "";
        return;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getLike()
    {
        return this.like;
    }

    public final String getMd5()
    {
        return this.md5;
    }

    public final String getReply()
    {
        return this.reply;
    }

    public final java.util.Date getReplyTime()
    {
        return this.replyTime;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getWxNickName()
    {
        return this.wxNickName;
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setLike(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.like = p2;
        return;
    }

    public final void setMd5(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.md5 = p2;
        return;
    }

    public final void setReply(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.reply = p2;
        return;
    }

    public final void setReplyTime(java.util.Date p1)
    {
        this.replyTime = p1;
        return;
    }

    public final void setStatus(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.status = p2;
        return;
    }

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }

    public final void setWxNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wxNickName = p2;
        return;
    }
}
