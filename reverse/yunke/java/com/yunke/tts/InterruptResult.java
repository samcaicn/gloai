package com.yunke.tts;
public final class InterruptResult {
    public static final com.yunke.tts.InterruptResult$Companion Companion;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final long e;
    public final Throwable f;

    static InterruptResult()
    {
        com.yunke.tts.InterruptResult.Companion = new com.yunke.tts.InterruptResult$Companion(0);
        return;
    }

    public InterruptResult(boolean p1, boolean p2, boolean p3, boolean p4, long p5, Throwable p7)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p7;
        return;
    }

    public synthetic InterruptResult(boolean p2, boolean p3, boolean p4, boolean p5, long p6, Throwable p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p8 = 0;
        }
        this(p2, p3, p4, p5, p6, p8);
        return;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.tts.InterruptResult)) {
                if (this.a == ((com.yunke.tts.InterruptResult) p8).a) {
                    if (this.b == ((com.yunke.tts.InterruptResult) p8).b) {
                        if (this.c == ((com.yunke.tts.InterruptResult) p8).c) {
                            if (this.d == ((com.yunke.tts.InterruptResult) p8).d) {
                                if (this.e == ((com.yunke.tts.InterruptResult) p8).e) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.tts.InterruptResult) p8).f)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public int hashCode()
    {
        int v3_2;
        int v0_7 = (((((((((Boolean.hashCode(this.a) * 31) + Boolean.hashCode(this.b)) * 31) + Boolean.hashCode(this.c)) * 31) + Boolean.hashCode(this.d)) * 31) + Long.hashCode(this.e)) * 31);
        int v3_1 = this.f;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        return (v0_7 + v3_2);
    }

    public String toString()
    {
        String v0_0 = this.a;
        boolean v1 = this.b;
        boolean v2 = this.c;
        boolean v3 = this.d;
        long v4 = this.e;
        String v8_3 = this.f;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("InterruptResult(success=");
        v6_1.append(v0_0);
        v6_1.append(", prefixPlayed=");
        v6_1.append(v1);
        v6_1.append(", mainContentPlayed=");
        v6_1.append(v2);
        v6_1.append(", suffixPlayed=");
        v6_1.append(v3);
        v6_1.append(", totalDurationMs=");
        v6_1.append(v4);
        v6_1.append(", error=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }
}
