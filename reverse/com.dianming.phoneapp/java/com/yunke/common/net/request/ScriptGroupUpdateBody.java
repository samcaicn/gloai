package com.yunke.common.net.request;
public class ScriptGroupUpdateBody implements com.yunke.common.net.request.Body {
    private Integer id;
    private String name;

    public ScriptGroupUpdateBody()
    {
        return;
    }

    public com.yunke.common.net.request.ScriptGroupUpdateBody setId(Integer p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.ScriptGroupUpdateBody setName(String p1)
    {
        this.name = p1;
        return this;
    }
}
