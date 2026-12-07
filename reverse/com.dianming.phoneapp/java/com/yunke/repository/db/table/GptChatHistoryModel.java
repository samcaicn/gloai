package com.yunke.repository.db.table;
public final class GptChatHistoryModel {
    private String chat;
    private String id;
    private java.util.Date updateDate;
    private String userId;

    public GptChatHistoryModel()
    {
        this.id = "";
        this.userId = "";
        this.chat = "";
        this.updateDate = new java.util.Date();
        return;
    }

    public final String getChat()
    {
        return this.chat;
    }

    public final String getId()
    {
        return this.id;
    }

    public final java.util.Date getUpdateDate()
    {
        return this.updateDate;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final void setChat(String p1)
    {
        this.chat = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setUpdateDate(java.util.Date p1)
    {
        this.updateDate = p1;
        return;
    }

    public final void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }
}
