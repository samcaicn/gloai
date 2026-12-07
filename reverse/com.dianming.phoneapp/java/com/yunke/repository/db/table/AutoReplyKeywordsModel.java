package com.yunke.repository.db.table;
public final class AutoReplyKeywordsModel {
    private String accurateWords;
    private java.util.Date createTime;
    private String fuzzyWords;
    private int groupId;
    private int id;
    private java.util.Date updateTime;
    private String userId;

    public AutoReplyKeywordsModel()
    {
        this.userId = "";
        this.accurateWords = "";
        this.fuzzyWords = "";
        return;
    }

    public final String getAccurateWords()
    {
        return this.accurateWords;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final String getFuzzyWords()
    {
        return this.fuzzyWords;
    }

    public final int getGroupId()
    {
        return this.groupId;
    }

    public final int getId()
    {
        return this.id;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final void setAccurateWords(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.accurateWords = p2;
        return;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setFuzzyWords(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fuzzyWords = p2;
        return;
    }

    public final void setGroupId(int p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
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
}
