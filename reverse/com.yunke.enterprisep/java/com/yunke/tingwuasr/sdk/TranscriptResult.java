package com.yunke.tingwuasr.sdk;
public final class TranscriptResult {
    private final long endTime;
    private final String speakerId;
    private final long startTime;
    private final String streamTaskId;
    private final String text;

    public TranscriptResult(String p2, String p3, long p4, long p6, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "streamTaskId");
        this.text = p2;
        this.speakerId = p3;
        this.startTime = p4;
        this.endTime = p6;
        this.streamTaskId = p8;
        return;
    }

    public synthetic TranscriptResult(String p12, String p13, long p14, long p16, String p18, int p19, kotlin.jvm.internal.DefaultConstructorMarker p20)
    {
        long v6;
        if ((p19 & 4) == 0) {
            v6 = p14;
        } else {
            v6 = 0;
        }
        long v8;
        if ((p19 & 8) == 0) {
            v8 = p16;
        } else {
            v8 = 0;
        }
        String v10;
        if ((p19 & 16) == 0) {
            v10 = p18;
        } else {
            v10 = "";
        }
        this(p12, p13, v6, v8, v10);
        return;
    }

    public static synthetic com.yunke.tingwuasr.sdk.TranscriptResult copy$default(com.yunke.tingwuasr.sdk.TranscriptResult p5, String p6, String p7, long p8, long p10, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p6 = p5.text;
        }
        if ((p13 & 2) != 0) {
            p7 = p5.speakerId;
        }
        if ((p13 & 4) != 0) {
            p8 = p5.startTime;
        }
        if ((p13 & 8) != 0) {
            p10 = p5.endTime;
        }
        if ((p13 & 16) != 0) {
            p12 = p5.streamTaskId;
        }
        return p5.copy(p6, p7, p8, p10, p12);
    }

    public final String component1()
    {
        return this.text;
    }

    public final String component2()
    {
        return this.speakerId;
    }

    public final long component3()
    {
        return this.startTime;
    }

    public final long component4()
    {
        return this.endTime;
    }

    public final String component5()
    {
        return this.streamTaskId;
    }

    public final com.yunke.tingwuasr.sdk.TranscriptResult copy(String p10, String p11, long p12, long p14, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "streamTaskId");
        com.yunke.tingwuasr.sdk.TranscriptResult v0_3 = new com.yunke.tingwuasr.sdk.TranscriptResult;
        v0_3(p10, p11, p12, p14, p16);
        return v0_3;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.tingwuasr.sdk.TranscriptResult)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.tingwuasr.sdk.TranscriptResult) p8).text)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.speakerId, ((com.yunke.tingwuasr.sdk.TranscriptResult) p8).speakerId)) {
                        if (this.startTime == ((com.yunke.tingwuasr.sdk.TranscriptResult) p8).startTime) {
                            if (this.endTime == ((com.yunke.tingwuasr.sdk.TranscriptResult) p8).endTime) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.streamTaskId, ((com.yunke.tingwuasr.sdk.TranscriptResult) p8).streamTaskId)) {
                                    return 1;
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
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

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final String getSpeakerId()
    {
        return this.speakerId;
    }

    public final long getStartTime()
    {
        return this.startTime;
    }

    public final String getStreamTaskId()
    {
        return this.streamTaskId;
    }

    public final String getText()
    {
        return this.text;
    }

    public int hashCode()
    {
        return (this.streamTaskId.hashCode() + ((Long.hashCode(this.endTime) + ((Long.hashCode(this.startTime) + androidx.constraintlayout.core.motion.utils.a.d(this.speakerId, (this.text.hashCode() * 31), 31)) * 31)) * 31));
    }

    public String toString()
    {
        String v2_1 = this.startTime;
        long v4 = this.endTime;
        String v6 = this.streamTaskId;
        String v0_2 = androidx.constraintlayout.core.motion.utils.a.u("TranscriptResult(text=", this.text, ", speakerId=", this.speakerId, ", startTime=");
        v0_2.append(v2_1);
        androidx.constraintlayout.core.motion.utils.a.y(v0_2, ", endTime=", v4, ", streamTaskId=");
        return g.q(v0_2, v6, ")");
    }
}
