package com.yunke.tts;
public final class TTSSynthesisScheduler$b {
    public final com.yunke.tts.TextSegmenter$b a;
    public final int b;
    public final String c;
    public final String d;
    public final com.yunke.tts.ITTSClient$TTSConfig e;

    public TTSSynthesisScheduler$b(com.yunke.tts.TextSegmenter$b p2, int p3, String p4, String p5, com.yunke.tts.ITTSClient$TTSConfig p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "segment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "speakerVersion");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public final com.yunke.tts.ITTSClient$TTSConfig a()
    {
        return this.e;
    }

    public final com.yunke.tts.TextSegmenter$b b()
    {
        return this.a;
    }

    public final String c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.tts.TTSSynthesisScheduler$b)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.TTSSynthesisScheduler$b) p5).a)) {
                    if (this.b == ((com.yunke.tts.TTSSynthesisScheduler$b) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.tts.TTSSynthesisScheduler$b) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.tts.TTSSynthesisScheduler$b) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.tts.TTSSynthesisScheduler$b) p5).e)) {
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

    public int hashCode()
    {
        int v2_2;
        int v0_4 = (((((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31);
        int v2_1 = this.e;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        return (v0_4 + v2_2);
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v6_3 = this.e;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("PreloadTask(segment=");
        v4_1.append(v0_0);
        v4_1.append(", priority=");
        v4_1.append(v1);
        v4_1.append(", speakerId=");
        v4_1.append(v2);
        v4_1.append(", speakerVersion=");
        v4_1.append(v3);
        v4_1.append(", config=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
