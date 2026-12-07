package com.yunke.tts;
public final class TTSSynthesisScheduler$c {
    public final String a;
    public final byte[] b;
    public final long c;
    public final java.util.List d;
    public final boolean e;
    public final String f;

    public TTSSynthesisScheduler$c(String p2, byte[] p3, long p4, java.util.List p6, boolean p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "segmentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "audioData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "timestamps");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "cacheKey");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p6;
        this.e = p7;
        this.f = p8;
        return;
    }

    public final byte[] a()
    {
        return this.b;
    }

    public final long b()
    {
        return this.c;
    }

    public final java.util.List c()
    {
        return this.d;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            boolean v1_3;
            if (p5 == null) {
                v1_3 = 0;
            } else {
                v1_3 = p5.getClass();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.tts.TTSSynthesisScheduler$c, v1_3)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p5, "null cannot be cast to non-null type com.yunke.tts.TTSSynthesisScheduler.SynthesisResult");
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.TTSSynthesisScheduler$c) p5).a)) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.tts.TTSSynthesisScheduler$c) p5).f))) {
                    return 0;
                } else {
                    return 1;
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
        return ((this.a.hashCode() * 31) + this.f.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1_1 = java.util.Arrays.toString(this.b);
        long v2 = this.c;
        java.util.List v4 = this.d;
        boolean v5 = this.e;
        String v8_3 = this.f;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("SynthesisResult(segmentId=");
        v6_1.append(v0_0);
        v6_1.append(", audioData=");
        v6_1.append(v1_1);
        v6_1.append(", durationMs=");
        v6_1.append(v2);
        v6_1.append(", timestamps=");
        v6_1.append(v4);
        v6_1.append(", fromCache=");
        v6_1.append(v5);
        v6_1.append(", cacheKey=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }
}
