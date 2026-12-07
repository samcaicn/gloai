package com.yunke.common.net.request;
public class ScriptGroupIdBody implements com.yunke.common.net.request.Body {
    private int groupId;
    private String id;

    public ScriptGroupIdBody()
    {
        return;
    }

    public com.yunke.common.net.request.ScriptGroupIdBody setGroupId(int p1)
    {
        this.groupId = p1;
        return this;
    }

    public com.yunke.common.net.request.ScriptGroupIdBody setId(String p1)
    {
        this.id = p1;
        return this;
    }
}
