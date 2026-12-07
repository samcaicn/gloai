package com.yunke.common.net.request.gptChatting;
public final class GptPageBody implements com.yunke.common.net.request.Body {
    private String dialogueId;
    private int pageNum;
    private int pageSize;

    public GptPageBody(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dialogueId");
        this.dialogueId = p2;
        this.pageNum = p3;
        this.pageSize = p4;
        return;
    }

    public synthetic GptPageBody(String p1, int p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 5;
        }
        this(p1, p2, p3);
        return;
    }

    public final String getDialogueId()
    {
        return this.dialogueId;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final void setDialogueId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.dialogueId = p2;
        return;
    }

    public final void setPageNum(int p1)
    {
        this.pageNum = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.pageSize = p1;
        return;
    }
}
