package com.yunke.home.model.request;
public final class UpdateSpeakRequest {
    private final String name;
    private final String speakerId;

    public UpdateSpeakRequest(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.speakerId = p2;
        this.name = p3;
        return;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getSpeakerId()
    {
        return this.speakerId;
    }
}
