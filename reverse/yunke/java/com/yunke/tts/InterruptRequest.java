package com.yunke.tts;
public final class InterruptRequest {
    public static final com.yunke.tts.InterruptRequest$Companion Companion;
    public final String a;
    public final String b;
    public final com.yunke.tts.InterruptPriority c;
    public final String d;
    public final com.yunke.tts.e e;
    public final com.yunke.tts.f f;
    public final Long g;
    public final Long h;
    public final com.yunke.tts.d i;
    public final j4.l j;

    static InterruptRequest()
    {
        com.yunke.tts.InterruptRequest.Companion = new com.yunke.tts.InterruptRequest$Companion(0);
        return;
    }

    public InterruptRequest(String p2, String p3, com.yunke.tts.InterruptPriority p4, String p5, com.yunke.tts.e p6, com.yunke.tts.f p7, Long p8, Long p9, com.yunke.tts.d p10, j4.l p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "priority");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "speakerId");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        this.j = p11;
        return;
    }

    public synthetic InterruptRequest(String p2, String p3, com.yunke.tts.InterruptPriority p4, String p5, com.yunke.tts.e p6, com.yunke.tts.f p7, Long p8, Long p9, com.yunke.tts.d p10, j4.l p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 16) != 0) {
            p6 = 0;
        }
        if ((p12 & 32) != 0) {
            p7 = 0;
        }
        if ((p12 & 64) != 0) {
            p8 = 0;
        }
        if ((p12 & 128) != 0) {
            p9 = 0;
        }
        if ((p12 & 256) != 0) {
            p10 = 0;
        }
        if ((p12 & 512) != 0) {
            p11 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.tts.InterruptRequest b(com.yunke.tts.InterruptRequest p0, String p1, String p2, com.yunke.tts.InterruptPriority p3, String p4, com.yunke.tts.e p5, com.yunke.tts.f p6, Long p7, Long p8, com.yunke.tts.d p9, j4.l p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.h;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.i;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.j;
        }
        return p0.a(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final com.yunke.tts.InterruptRequest a(String p12, String p13, com.yunke.tts.InterruptPriority p14, String p15, com.yunke.tts.e p16, com.yunke.tts.f p17, Long p18, Long p19, com.yunke.tts.d p20, j4.l p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "priority");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "speakerId");
        return new com.yunke.tts.InterruptRequest(p12, p13, p14, p15, p16, p17, p18, p19, p20, p21);
    }

    public final j4.l c()
    {
        return this.j;
    }

    public final Long d()
    {
        return this.h;
    }

    public final Long e()
    {
        return this.g;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.tts.InterruptRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.InterruptRequest) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.tts.InterruptRequest) p5).b)) {
                        if (this.c == ((com.yunke.tts.InterruptRequest) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.tts.InterruptRequest) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.tts.InterruptRequest) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.tts.InterruptRequest) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.tts.InterruptRequest) p5).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.tts.InterruptRequest) p5).h)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.tts.InterruptRequest) p5).i)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.tts.InterruptRequest) p5).j)) {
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

    public final com.yunke.tts.d f()
    {
        return this.i;
    }

    public final com.yunke.tts.e g()
    {
        return this.e;
    }

    public final com.yunke.tts.InterruptPriority h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int v1_4;
        int v0_4 = (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31);
        int v1_3 = this.e;
        int v2 = 0;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_6;
        int v0_7 = ((v0_4 + v1_4) * 31);
        int v1_5 = this.f;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        int v1_7 = this.g;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v1_11;
        int v0_12 = ((v0_10 + v1_8) * 31);
        int v1_10 = this.h;
        if (v1_10 != 0) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        int v1_13;
        int v0_14 = ((v0_12 + v1_11) * 31);
        int v1_12 = this.i;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v0_16 = ((v0_14 + v1_13) * 31);
        j4.l v3_1 = this.j;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_16 + v2);
    }

    public final String i()
    {
        return this.d;
    }

    public final com.yunke.tts.f j()
    {
        return this.f;
    }

    public final String k()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        com.yunke.tts.InterruptPriority v2 = this.c;
        String v3 = this.d;
        com.yunke.tts.e v4 = this.e;
        com.yunke.tts.f v5 = this.f;
        Long v6 = this.g;
        Long v7 = this.h;
        com.yunke.tts.d v8 = this.i;
        String v11_3 = this.j;
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append("InterruptRequest(id=");
        v9_1.append(v0_0);
        v9_1.append(", text=");
        v9_1.append(v1);
        v9_1.append(", priority=");
        v9_1.append(v2);
        v9_1.append(", speakerId=");
        v9_1.append(v3);
        v9_1.append(", prefix=");
        v9_1.append(v4);
        v9_1.append(", suffix=");
        v9_1.append(v5);
        v9_1.append(", pauseBeforeMs=");
        v9_1.append(v6);
        v9_1.append(", pauseAfterMs=");
        v9_1.append(v7);
        v9_1.append(", preSynthesized=");
        v9_1.append(v8);
        v9_1.append(", callback=");
        v9_1.append(v11_3);
        v9_1.append(")");
        return v9_1.toString();
    }
}
