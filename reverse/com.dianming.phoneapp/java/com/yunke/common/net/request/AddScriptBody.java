package com.yunke.common.net.request;
public class AddScriptBody implements com.yunke.common.net.request.Body {
    private Integer groupId;
    private String id;
    private java.util.List keywords;
    private java.util.List msgs;

    public AddScriptBody()
    {
        return;
    }

    public com.yunke.common.net.request.AddScriptBody setGroupId(Integer p1)
    {
        this.groupId = p1;
        return this;
    }

    public com.yunke.common.net.request.AddScriptBody setId(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.AddScriptBody setKeywords(java.util.List p1)
    {
        this.keywords = p1;
        return this;
    }

    public com.yunke.common.net.request.AddScriptBody setMsgs(java.util.List p1)
    {
        this.msgs = p1;
        return this;
    }
}
