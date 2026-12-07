package com.yunke.common.net.request.gptChatting;
public final class GptChattingAnalysisBody implements com.yunke.common.net.request.Body {
    private String analysisSubType;
    private String analysisType;
    private String batchId;
    private java.util.List chatRecords;
    private String content;
    private String dialogueId;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String thirdUserId;
    private String thirdUserNickName;

    public GptChattingAnalysisBody()
    {
        this.content = "";
        this.batchId = "";
        this.analysisSubType = "";
        return;
    }

    public final String getAnalysisSubType()
    {
        return this.analysisSubType;
    }

    public final String getAnalysisType()
    {
        return this.analysisType;
    }

    public final String getBatchId()
    {
        return this.batchId;
    }

    public final java.util.List getChatRecords()
    {
        return this.chatRecords;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getDialogueId()
    {
        return this.dialogueId;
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

    public final void setAnalysisSubType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.analysisSubType = p2;
        return;
    }

    public final void setAnalysisType(String p1)
    {
        this.analysisType = p1;
        return;
    }

    public final void setBatchId(String p1)
    {
        this.batchId = p1;
        return;
    }

    public final void setChatRecords(java.util.List p1)
    {
        this.chatRecords = p1;
        return;
    }

    public final void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public final void setDialogueId(String p1)
    {
        this.dialogueId = p1;
        return;
    }

    public final void setThirdFriendId(String p1)
    {
        this.thirdFriendId = p1;
        return;
    }

    public final void setThirdFriendNickName(String p1)
    {
        this.thirdFriendNickName = p1;
        return;
    }

    public final void setThirdUserId(String p1)
    {
        this.thirdUserId = p1;
        return;
    }

    public final void setThirdUserNickName(String p1)
    {
        this.thirdUserNickName = p1;
        return;
    }
}
