package com.yunke.helper.script.xhs;
final class XhsCombinedPrivateMsgGetStage$a {
    private final boolean a;
    private final boolean b;
    private final java.util.Set c;
    private final java.util.List d;
    private boolean e;
    private int f;
    private int g;

    public XhsCombinedPrivateMsgGetStage$a(boolean p2, boolean p3, java.util.Set p4, java.util.List p5, boolean p6, int p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "jointContentSet");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "currentItems");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public synthetic XhsCombinedPrivateMsgGetStage$a(boolean p9, boolean p10, java.util.Set p11, java.util.List p12, boolean p13, int p14, int p15, int p16, kotlin.jvm.internal.DefaultConstructorMarker p17)
    {
        if ((p16 & 4) != 0) {
            p11 = kotlin.collections.SetsKt.emptySet();
        }
        if ((p16 & 8) != 0) {
            p12 = new java.util.ArrayList();
        }
        boolean v5;
        if ((p16 & 16) == 0) {
            v5 = p13;
        } else {
            v5 = 0;
        }
        int v6;
        if ((p16 & 32) == 0) {
            v6 = p14;
        } else {
            v6 = 0;
        }
        int v7;
        if ((p16 & 64) == 0) {
            v7 = p15;
        } else {
            v7 = 0;
        }
        this(p9, p10, p11, p12, v5, v6, v7);
        return;
    }

    public static synthetic com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a i(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a p0, boolean p1, boolean p2, java.util.Set p3, java.util.List p4, boolean p5, int p6, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.g;
        }
        return p0.h(p1, p2, p3, p4, p5, p6, p7);
    }

    public final boolean a()
    {
        return this.a;
    }

    public final boolean b()
    {
        return this.b;
    }

    public final java.util.Set c()
    {
        return this.c;
    }

    public final java.util.List d()
    {
        return this.d;
    }

    public final boolean e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a)) {
                if (this.a == ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) p5).a) {
                    if (this.b == ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) p5).d)) {
                                if (this.e == ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) p5).e) {
                                    if (this.f == ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) p5).f) {
                                        if (this.g == ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) p5).g) {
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
            return 1;
        }
    }

    public final int f()
    {
        return this.f;
    }

    public final int g()
    {
        return this.g;
    }

    public final com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a h(boolean p10, boolean p11, java.util.Set p12, java.util.List p13, boolean p14, int p15, int p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "jointContentSet");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "currentItems");
        return new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a(p10, p11, p12, p13, p14, p15, p16);
    }

    public int hashCode()
    {
        int v0_0 = this.a;
        int v1_0 = 1;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        boolean v2_5 = this.b;
        if (v2_5) {
            v2_5 = 1;
        }
        int v0_3 = ((((((v0_0 * 31) + v2_5) * 31) + this.c.hashCode()) * 31) + this.d.hashCode());
        boolean v2_4 = this.e;
        if (!v2_4) {
            v1_0 = v2_4;
        }
        return ((((((v0_3 * 31) + v1_0) * 31) + Integer.hashCode(this.f)) * 31) + Integer.hashCode(this.g));
    }

    public final java.util.List j()
    {
        return this.d;
    }

    public final boolean k()
    {
        return this.b;
    }

    public final java.util.Set l()
    {
        return this.c;
    }

    public final int m()
    {
        return this.f;
    }

    public final boolean n()
    {
        return this.e;
    }

    public final boolean o()
    {
        return this.a;
    }

    public final int p()
    {
        return this.g;
    }

    public final void q(int p1)
    {
        this.f = p1;
        return;
    }

    public final void r(boolean p1)
    {
        this.e = p1;
        return;
    }

    public final void s(int p1)
    {
        this.g = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        boolean v1 = this.b;
        java.util.Set v2 = this.c;
        java.util.List v3 = this.d;
        boolean v4 = this.e;
        int v5 = this.f;
        int v6 = this.g;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("FetchContext(tokerSuccess=");
        v7_1.append(v0_0);
        v7_1.append(", fetchAll=");
        v7_1.append(v1);
        v7_1.append(", jointContentSet=");
        v7_1.append(v2);
        v7_1.append(", currentItems=");
        v7_1.append(v3);
        v7_1.append(", metJoint=");
        v7_1.append(v4);
        v7_1.append(", jointStreak=");
        v7_1.append(v5);
        v7_1.append(", unreadCount=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
