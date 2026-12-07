package com.yunke.live.model;
public final class SpeakDetailRequest {
    private final String speakerId;

    public SpeakDetailRequest(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "speakerId");
        this.speakerId = p2;
        return;
    }

    public final String getSpeakerId()
    {
        return this.speakerId;
    }
}
