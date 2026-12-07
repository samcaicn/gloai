package com.yunke.home.model.request;
public final class HBScriptDetailRequest {
    private final long script_id;

    public HBScriptDetailRequest(long p1)
    {
        this.script_id = p1;
        return;
    }

    public final long getScript_id()
    {
        return this.script_id;
    }
}
