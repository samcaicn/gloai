package com.yunke.common.net.request;
public class AutoReplyKeys implements com.yunke.common.net.request.Body {
    private String keyword;
    private int matchMode;

    public AutoReplyKeys()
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
}
