package com.yunke.common.net.request;
public class ScriptBody implements com.yunke.common.net.request.Body {
    private int type;
    private Long updateTimestampe;

    public ScriptBody()
    {
        return;
    }

    public int getType()
    {
        return this.type;
    }

    public Long getUpdateTimestampe()
    {
        return this.updateTimestampe;
    }

    public com.yunke.common.net.request.ScriptBody setType(int p1)
    {
        this.type = p1;
        return this;
    }

    public com.yunke.common.net.request.ScriptBody setUpdateTimestampe(Long p1)
    {
        this.updateTimestampe = p1;
        return this;
    }
}
