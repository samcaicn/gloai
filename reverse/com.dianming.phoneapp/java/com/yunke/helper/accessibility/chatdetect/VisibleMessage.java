package com.yunke.helper.accessibility.chatdetect;
public final class VisibleMessage {
    public static final int g;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final Long e;
    private final Boolean f;

    static VisibleMessage()
    {
        return;
    }

    public VisibleMessage(String p2, String p3, String p4, String p5, Long p6, Boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public synthetic VisibleMessage(String p2, String p3, String p4, String p5, Long p6, Boolean p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        Long v7_1;
        int v8_2;
        if ((p8 & 16) == 0) {
            v8_2 = p7;
            v7_1 = p6;
        } else {
            v8_2 = p7;
            v7_1 = 0;
        }
        this(p2, p3, p4, p5, v7_1, v8_2);
        return;
    }

    public static synthetic com.yunke.helper.accessibility.chatdetect.VisibleMessage h(com.yunke.helper.accessibility.chatdetect.VisibleMessage p0, String p1, String p2, String p3, String p4, Long p5, Boolean p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.f;
        }
        return p0.g(p1, p2, p3, p4, p5, p6);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final Long e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.accessibility.chatdetect.VisibleMessage)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) p5).f)) {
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

    public final Boolean f()
    {
        return this.f;
    }

    public final com.yunke.helper.accessibility.chatdetect.VisibleMessage g(String p9, String p10, String p11, String p12, Long p13, Boolean p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "key");
        return new com.yunke.helper.accessibility.chatdetect.VisibleMessage(p9, p10, p11, p12, p13, p14);
    }

    public int hashCode()
    {
        Boolean v1_8;
        int v0_8 = (this.a.hashCode() * 31);
        Boolean v1_7 = this.b;
        int v2 = 0;
        if (v1_7 != null) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        Boolean v1_1;
        int v0_2 = ((v0_8 + v1_8) * 31);
        Boolean v1_0 = this.c;
        if (v1_0 != null) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        Boolean v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        Boolean v1_2 = this.d;
        if (v1_2 != null) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        Boolean v1_5;
        int v0_7 = ((v0_4 + v1_3) * 31);
        Boolean v1_4 = this.e;
        if (v1_4 != null) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v0_10 = ((v0_7 + v1_5) * 31);
        Boolean v1_6 = this.f;
        if (v1_6 != null) {
            v2 = v1_6.hashCode();
        }
        return (v0_10 + v2);
    }

    public final String i()
    {
        return this.d;
    }

    public final String j()
    {
        return this.c;
    }

    public final String k()
    {
        return this.a;
    }

    public final String l()
    {
        return this.b;
    }

    public final Long m()
    {
        return this.e;
    }

    public final Boolean n()
    {
        return this.f;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        Long v4 = this.e;
        Boolean v5 = this.f;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("VisibleMessage(key=");
        v6_1.append(v0_0);
        v6_1.append(", sender=");
        v6_1.append(v1);
        v6_1.append(", content=");
        v6_1.append(v2);
        v6_1.append(", avatarDesc=");
        v6_1.append(v3);
        v6_1.append(", timestamp=");
        v6_1.append(v4);
        v6_1.append(", isIncoming=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
