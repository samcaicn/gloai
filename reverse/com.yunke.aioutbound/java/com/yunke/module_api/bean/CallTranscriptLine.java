package com.yunke.module_api.bean;
public final class CallTranscriptLine implements java.io.Serializable {
    private final long beginTime;
    private final int channelId;
    private final long endTime;
    private final String text;

    public CallTranscriptLine()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public CallTranscriptLine(String p1, int p2, long p3, long p5)
    {
        this.text = p1;
        this.channelId = p2;
        this.beginTime = p3;
        this.endTime = p5;
        return;
    }

    public synthetic CallTranscriptLine(String p3, int p4, long p5, long p7, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p3 = 0;
        }
        if ((p9 & 2) != 0) {
            p4 = 0;
        }
        if ((p9 & 4) != 0) {
            p5 = 0;
        }
        long v9_2;
        if ((p9 & 8) == 0) {
            v9_2 = p7;
        } else {
            v9_2 = 0;
        }
        this(p3, p4, p5, v9_2);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallTranscriptLine copy$default(com.yunke.module_api.bean.CallTranscriptLine p0, String p1, int p2, long p3, long p5, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.text;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.channelId;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.beginTime;
        }
        if ((p7 & 8) != 0) {
            p5 = p0.endTime;
        }
        return p0.copy(p1, p2, p3, p5);
    }

    public final String component1()
    {
        return this.text;
    }

    public final int component2()
    {
        return this.channelId;
    }

    public final long component3()
    {
        return this.beginTime;
    }

    public final long component4()
    {
        return this.endTime;
    }

    public final com.yunke.module_api.bean.CallTranscriptLine copy(String p1, int p2, long p3, long p5)
    {
        return new com.yunke.module_api.bean.CallTranscriptLine(p1, p2, p3, p5);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.CallTranscriptLine)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.module_api.bean.CallTranscriptLine) p8).text)) {
                    if (this.channelId == ((com.yunke.module_api.bean.CallTranscriptLine) p8).channelId) {
                        if (this.beginTime == ((com.yunke.module_api.bean.CallTranscriptLine) p8).beginTime) {
                            if (this.endTime == ((com.yunke.module_api.bean.CallTranscriptLine) p8).endTime) {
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
            return 1;
        }
    }

    public final long getBeginTime()
    {
        return this.beginTime;
    }

    public final int getChannelId()
    {
        return this.channelId;
    }

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final String getText()
    {
        return this.text;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.text;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        return (Long.hashCode(this.endTime) + ee.b(s12.c(this.channelId, (v0_2 * 31), 31), 31, this.beginTime));
    }

    public String toString()
    {
        long v2 = this.beginTime;
        long v4 = this.endTime;
        String v8_3 = ec4.h("CallTranscriptLine(text=", this.channelId, this.text, ", channelId=", ", beginTime=");
        v8_3.append(v2);
        v8_3.append(", endTime=");
        v8_3.append(v4);
        v8_3.append(")");
        return v8_3.toString();
    }
}
