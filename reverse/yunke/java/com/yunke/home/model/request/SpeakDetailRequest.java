package com.yunke.home.model.request;
public final class SpeakDetailRequest {
    private final String speakerId;

    public SpeakDetailRequest(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "speakerId");
        this.speakerId = p2;
        return;
    }

    public static synthetic com.yunke.home.model.request.SpeakDetailRequest copy$default(com.yunke.home.model.request.SpeakDetailRequest p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.speakerId;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.speakerId;
    }

    public final com.yunke.home.model.request.SpeakDetailRequest copy(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "speakerId");
        com.yunke.home.model.request.SpeakDetailRequest v0_1 = new com.yunke.home.model.request.SpeakDetailRequest;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.model.request.SpeakDetailRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.speakerId, ((com.yunke.home.model.request.SpeakDetailRequest) p4).speakerId)) {
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getSpeakerId()
    {
        return this.speakerId;
    }

    public int hashCode()
    {
        return this.speakerId.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.speakerId;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("SpeakDetailRequest(speakerId=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
