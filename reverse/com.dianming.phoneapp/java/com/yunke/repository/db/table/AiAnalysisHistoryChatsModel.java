package com.yunke.repository.db.table;
public final class AiAnalysisHistoryChatsModel {
    private String content;
    private int id;
    private String msgType;
    private String role;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String thirdUserId;
    private String thirdUserNickName;
    private long time;
    private String type;
    private int uploadStatus;
    private String userId;

    public AiAnalysisHistoryChatsModel()
    {
        this.userId = "";
        this.type = "";
        this.thirdUserId = "";
        this.thirdUserNickName = "";
        this.thirdFriendId = "";
        this.thirdFriendNickName = "";
        this.msgType = "1";
        this.content = "";
        this.role = "friend";
        return;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getMsgType()
    {
        return this.msgType;
    }

    public final String getRole()
    {
        return this.role;
    }

    public final String getThirdFriendId()
    {
        return this.thirdFriendId;
    }

    public final String getThirdFriendNickName()
    {
        return this.thirdFriendNickName;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public final String getThirdUserNickName()
    {
        return this.thirdUserNickName;
    }

    public final long getTime()
    {
        return this.time;
    }

    public final String getType()
    {
        return this.type;
    }

    public final int getUploadStatus()
    {
        return this.uploadStatus;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setMsgType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgType = p2;
        return;
    }

    public final void setRole(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.role = p2;
        return;
    }

    public final void setThirdFriendId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendId = p2;
        return;
    }

    public final void setThirdFriendNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendNickName = p2;
        return;
    }

    public final void setThirdUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserId = p2;
        return;
    }

    public final void setThirdUserNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserNickName = p2;
        return;
    }

    public final void setTime(long p1)
    {
        this.time = p1;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public final void setUploadStatus(int p1)
    {
        this.uploadStatus = p1;
        return;
    }

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }
}
