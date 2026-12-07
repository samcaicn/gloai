package com.yunke.live.model;
public final class PausePhrasesResponse {
    private final java.util.List post_phrases;
    private final java.util.List pre_phrases;

    public PausePhrasesResponse(java.util.List p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "pre_phrases");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "post_phrases");
        this.pre_phrases = p2;
        this.post_phrases = p3;
        return;
    }

    public final java.util.List getPost_phrases()
    {
        return this.post_phrases;
    }

    public final java.util.List getPre_phrases()
    {
        return this.pre_phrases;
    }
}
