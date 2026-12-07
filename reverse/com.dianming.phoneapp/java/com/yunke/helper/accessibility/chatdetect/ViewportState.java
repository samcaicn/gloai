package com.yunke.helper.accessibility.chatdetect;
public final class ViewportState {
    public static final int f;
    private final int a;
    private final int b;
    private final int c;
    private final com.yunke.helper.accessibility.chatdetect.ViewportMode d;
    private final long e;

    static ViewportState()
    {
        return;
    }

    public ViewportState(int p2, int p3, int p4, com.yunke.helper.accessibility.chatdetect.ViewportMode p5, long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mode");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public synthetic ViewportState(int p8, int p9, int p10, com.yunke.helper.accessibility.chatdetect.ViewportMode p11, long p12, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 16) != 0) {
            p12 = System.currentTimeMillis();
        }
        this(p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.helper.accessibility.chatdetect.ViewportState g(com.yunke.helper.accessibility.chatdetect.ViewportState p0, int p1, int p2, int p3, com.yunke.helper.accessibility.chatdetect.ViewportMode p4, long p5, int p7, Object p8)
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
        return p0.f(p1, p2, p3, p4, p5);
    }

    public final int a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public final int c()
    {
        return this.c;
    }

    public final com.yunke.helper.accessibility.chatdetect.ViewportMode d()
    {
        return this.d;
    }

    public final long e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.accessibility.chatdetect.ViewportState)) {
                if (this.a == ((com.yunke.helper.accessibility.chatdetect.ViewportState) p8).a) {
                    if (this.b == ((com.yunke.helper.accessibility.chatdetect.ViewportState) p8).b) {
                        if (this.c == ((com.yunke.helper.accessibility.chatdetect.ViewportState) p8).c) {
                            if (this.d == ((com.yunke.helper.accessibility.chatdetect.ViewportState) p8).d) {
                                if (this.e == ((com.yunke.helper.accessibility.chatdetect.ViewportState) p8).e) {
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

    public final com.yunke.helper.accessibility.chatdetect.ViewportState f(int p9, int p10, int p11, com.yunke.helper.accessibility.chatdetect.ViewportMode p12, long p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "mode");
        return new com.yunke.helper.accessibility.chatdetect.ViewportState(p9, p10, p11, p12, p13);
    }

    public final int h()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((((((((Integer.hashCode(this.a) * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + this.d.hashCode()) * 31) + Long.hashCode(this.e));
    }

    public final int i()
    {
        return this.c;
    }

    public final com.yunke.helper.accessibility.chatdetect.ViewportMode j()
    {
        return this.d;
    }

    public final long k()
    {
        return this.e;
    }

    public final int l()
    {
        return this.b;
    }

    public final boolean m()
    {
        int v0_0 = this.c;
        if ((v0_0 <= 0) || (this.b < (v0_0 - 1))) {
            return 0;
        } else {
            return 1;
        }
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        int v2 = this.c;
        com.yunke.helper.accessibility.chatdetect.ViewportMode v3 = this.d;
        long v4 = this.e;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("ViewportState(fromIndex=");
        v6_1.append(v0_0);
        v6_1.append(", toIndex=");
        v6_1.append(v1);
        v6_1.append(", itemCount=");
        v6_1.append(v2);
        v6_1.append(", mode=");
        v6_1.append(v3);
        v6_1.append(", timestamp=");
        v6_1.append(v4);
        v6_1.append(")");
        return v6_1.toString();
    }
}
