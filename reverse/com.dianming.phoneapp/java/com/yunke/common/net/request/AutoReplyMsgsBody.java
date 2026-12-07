package com.yunke.common.net.request;
public class AutoReplyMsgsBody implements com.yunke.common.net.request.Body {
    private String keyword;
    private int matchMode;
    private String replyId;

    public AutoReplyMsgsBody()
    {
        return;
    }

    public String getKeyword()
    {
        return this.keyword;
    }

    public int getMatchMode()
    {
        return this.matchMode;
    }

    public String getReplyId()
    {
        return this.replyId;
    }

    public void setKeyword(String p1)
    {
        this.keyword = p1;
        return;
    }

    public void setMatchMode(int p1)
    {
        this.matchMode = p1;
        return;
    }

    public void setReplyId(String p1)
    {
        this.replyId = p1;
        return;
    }
}
