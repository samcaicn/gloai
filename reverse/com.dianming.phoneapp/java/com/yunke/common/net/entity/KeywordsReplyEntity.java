package com.yunke.common.net.entity;
public class KeywordsReplyEntity implements x2.b {
    private String keyword;
    private int matchMode;

    public KeywordsReplyEntity()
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
