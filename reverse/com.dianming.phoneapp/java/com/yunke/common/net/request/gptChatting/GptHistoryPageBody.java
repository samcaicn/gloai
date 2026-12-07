package com.yunke.common.net.request.gptChatting;
public final class GptHistoryPageBody implements com.yunke.common.net.request.Body {
    private int pageNum;
    private int pageSize;
    private String thirdFriendId;

    public GptHistoryPageBody(String p1, int p2, int p3)
    {
        this.thirdFriendId = p1;
        this.pageNum = p2;
        this.pageSize = p3;
        return;
    }

    public synthetic GptHistoryPageBody(String p1, int p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 5;
        }
        this(p1, p2, p3);
        return;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final String getThirdFriendId()
    {
        return this.thirdFriendId;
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

    public final void setThirdFriendId(String p1)
    {
        this.thirdFriendId = p1;
        return;
    }
}
