package com.yunke.tts;
public final class c$e extends com.yunke.tts.c {
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public c$e(String p2, int p3, long p4, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "segmentId");
        super(0);
        super.a = p2;
        super.b = p3;
        super.c = p4;
        super.d = p6;
        return;
    }

    public final boolean a()
    {
        return this.d;
    }

    public final long b()
    {
        return this.c;
    }

    public final String c()
    {
        return this.a;
    }

    public final int d()
    {
        return this.b;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.tts.c$e)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.c$e) p8).a)) {
                    if (this.b == ((com.yunke.tts.c$e) p8).b) {
                        if (this.c == ((com.yunke.tts.c$e) p8).c) {
                            if (this.d == ((com.yunke.tts.c$e) p8).d) {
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

    public int hashCode()
    {
        return ((((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + Long.hashCode(this.c)) * 31) + Boolean.hashCode(this.d));
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        long v2 = this.c;
        String v6_3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("Paused(segmentId=");
        v4_1.append(v0_0);
        v4_1.append(", segmentIndex=");
        v4_1.append(v1);
        v4_1.append(", positionMs=");
        v4_1.append(v2);
        v4_1.append(", pauseAtSentenceBoundary=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
