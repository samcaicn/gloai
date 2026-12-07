package com.yunke.common.net.request;
public class ScriptGroupScortBody implements com.yunke.common.net.request.Body {
    private int relativeTargetPosition;
    private int sourceId;
    private int targetId;

    public ScriptGroupScortBody()
    {
        return;
    }

    public com.yunke.common.net.request.ScriptGroupScortBody relativeTargetPosition(int p1)
    {
        this.relativeTargetPosition = p1;
        return this;
    }

    public com.yunke.common.net.request.ScriptGroupScortBody sourceId(int p1)
    {
        this.sourceId = p1;
        return this;
    }

    public com.yunke.common.net.request.ScriptGroupScortBody targetId(int p1)
    {
        this.targetId = p1;
        return this;
    }
}
