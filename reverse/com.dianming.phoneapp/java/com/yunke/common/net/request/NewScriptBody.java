package com.yunke.common.net.request;
public class NewScriptBody implements com.yunke.common.net.request.Body {
    private String identifier;
    private int version;

    public NewScriptBody()
    {
        return;
    }

    public String getIdentifier()
    {
        return this.identifier;
    }

    public int getVersion()
    {
        return this.version;
    }

    public com.yunke.common.net.request.NewScriptBody setIdentifier(String p1)
    {
        this.identifier = p1;
        return this;
    }

    public com.yunke.common.net.request.NewScriptBody setVersion(int p1)
    {
        this.version = p1;
        return this;
    }
}
