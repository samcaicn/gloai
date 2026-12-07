package com.yunke.tts;
public final class c$d extends com.yunke.tts.c {
    public final String a;
    public final int b;
    public final long c;
    public final int d;
    public final com.yunke.tts.InterruptRequest e;

    public c$d(String p2, int p3, long p4, int p6, com.yunke.tts.InterruptRequest p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "pausedSegmentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "interruptRequest");
        super(0);
        super.a = p2;
        super.b = p3;
        super.c = p4;
        super.d = p6;
        super.e = p7;
        return;
    }

    public final long a()
    {
        return this.c;
    }

    public final String b()
    {
        return this.a;
    }

    public final int c()
    {
        return this.b;
    }

    public final int d()
    {
        return this.d;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.tts.c$d)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.c$d) p8).a)) {
                    if (this.b == ((com.yunke.tts.c$d) p8).b) {
                        if (this.c == ((com.yunke.tts.c$d) p8).c) {
                            if (this.d == ((com.yunke.tts.c$d) p8).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.tts.c$d) p8).e)) {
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
        return ((((((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + Long.hashCode(this.c)) * 31) + Integer.hashCode(this.d)) * 31) + this.e.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        long v2 = this.c;
        int v4 = this.d;
        String v7_3 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("Interrupted(pausedSegmentId=");
        v5_1.append(v0_0);
        v5_1.append(", pausedSegmentIndex=");
        v5_1.append(v1);
        v5_1.append(", pausedPositionMs=");
        v5_1.append(v2);
        v5_1.append(", pausedWordIndex=");
        v5_1.append(v4);
        v5_1.append(", interruptRequest=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
