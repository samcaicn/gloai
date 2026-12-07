package com.yunke.live.model;
public final class GetOptionRequest {
    private final String optionKey;

    public GetOptionRequest(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "optionKey");
        this.optionKey = p2;
        return;
    }

    public final String getOptionKey()
    {
        return this.optionKey;
    }
}
