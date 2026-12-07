package com.yunke.common.net.entity;
public class VoiceKeyWordListEntity implements x2.b {
    private String id;
    private java.util.List keywords;
    private int matchMode;
    private java.util.List msgs;

    public VoiceKeyWordListEntity()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public java.util.List getKeywords()
    {
        return this.keywords;
    }

    public int getMatchMode()
    {
        return this.matchMode;
    }

    public java.util.List getMsgs()
    {
        return this.msgs;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setKeywords(java.util.List p1)
    {
        this.keywords = p1;
        return;
    }

    public void setMatchMode(int p1)
    {
        this.matchMode = p1;
        return;
    }

    public void setMsgs(java.util.List p1)
    {
        this.msgs = p1;
        return;
    }
}
