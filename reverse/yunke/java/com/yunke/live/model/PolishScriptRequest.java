package com.yunke.live.model;
public final class PolishScriptRequest {
    private final String content;

    public PolishScriptRequest(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        this.content = p2;
        return;
    }

    public final String getContent()
    {
        return this.content;
    }
}
