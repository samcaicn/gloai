package com.yunke.home.model.request;
public final class VoiceTrainRequest {
    private final int language;
    private final String speakerId;
    private final String voiceUrl;

    public VoiceTrainRequest(String p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "voiceUrl");
        this.speakerId = p2;
        this.voiceUrl = p3;
        this.language = p4;
        return;
    }

    public synthetic VoiceTrainRequest(String p1, String p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public final int getLanguage()
    {
        return this.language;
    }

    public final String getSpeakerId()
    {
        return this.speakerId;
    }

    public final String getVoiceUrl()
    {
        return this.voiceUrl;
    }
}
