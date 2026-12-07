package com.yunke.common.net.entity;
public class ScriptLibraryDetailsEntity implements x2.b {
    private int groupId;
    private String id;
    private java.util.List keywords;
    private java.util.List msgs;

    public ScriptLibraryDetailsEntity()
    {
        return;
    }

    public int getGroupId()
    {
        return this.groupId;
    }

    public String getId()
    {
        return this.id;
    }

    public java.util.List getKeywords()
    {
        return this.keywords;
    }

    public java.util.List getMsgs()
    {
        return this.msgs;
    }

    public void setGroupId(int p1)
    {
        this.groupId = p1;
        return;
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

    public void setMsgs(java.util.List p1)
    {
        this.msgs = p1;
        return;
    }
}
