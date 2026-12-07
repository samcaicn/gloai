package com.yunke.tts;
public final class ITTSClient$a {
    public final byte[] a;
    public final long b;
    public final String c;
    public final String d;
    public final java.util.List e;

    public ITTSClient$a(byte[] p2, long p3, String p5, String p6, java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "audioData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "audioParams");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "wordTimestamps");
        this.a = p2;
        this.b = p3;
        this.c = p5;
        this.d = p6;
        this.e = p7;
        return;
    }

    public final byte[] a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.c;
    }

    public final long c()
    {
        return this.b;
    }

    public final String d()
    {
        return this.d;
    }

    public final java.util.List e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            long v1_4;
            if (p8 == null) {
                v1_4 = 0;
            } else {
                v1_4 = p8.getClass();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.tts.ITTSClient$a, v1_4)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p8, "null cannot be cast to non-null type com.yunke.tts.ITTSClient.TTSResult");
                if ((!java.util.Arrays.equals(this.a, ((com.yunke.tts.ITTSClient$a) p8).a)) || ((this.b != ((com.yunke.tts.ITTSClient$a) p8).b) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.tts.ITTSClient$a) p8).c)))) {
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
        return ((((java.util.Arrays.hashCode(this.a) * 31) + Long.hashCode(this.b)) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_4 = java.util.Arrays.toString(this.a);
        long v1 = this.b;
        String v3 = this.c;
        String v4 = this.d;
        String v7_3 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("TTSResult(audioData=");
        v5_1.append(v0_4);
        v5_1.append(", durationMs=");
        v5_1.append(v1);
        v5_1.append(", audioParams=");
        v5_1.append(v3);
        v5_1.append(", timestampJson=");
        v5_1.append(v4);
        v5_1.append(", wordTimestamps=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
