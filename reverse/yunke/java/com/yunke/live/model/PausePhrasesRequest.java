package com.yunke.live.model;
public final class PausePhrasesRequest {
    private final String last_text;
    private final String next_text;

    public PausePhrasesRequest(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "last_text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "next_text");
        this.last_text = p2;
        this.next_text = p3;
        return;
    }

    public final String getLast_text()
    {
        return this.last_text;
    }

    public final String getNext_text()
    {
        return this.next_text;
    }
}
