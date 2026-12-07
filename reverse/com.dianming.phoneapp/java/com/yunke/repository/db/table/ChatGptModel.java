package com.yunke.repository.db.table;
public final class ChatGptModel {
    private java.util.Date createTime;
    private Integer id;
    private String key;
    private String message;
    private int type;
    private String userId;

    public ChatGptModel()
    {
        this.message = "";
        this.userId = "";
        this.key = "";
        return;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final Integer getId()
    {
        return this.id;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final int getType()
    {
        return this.type;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setId(Integer p1)
    {
        this.id = p1;
        return;
    }

    public final void setKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.key = p2;
        return;
    }

    public final void setMessage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.message = p2;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public final void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }
}
