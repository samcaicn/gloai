package com.yunke.helper.script.xhs;
public final class XhsPrivateMsgHistoryCacheUtil$CacheEntry {
    public static final int g = 8;
    private final String a;
    private final java.util.List b;
    private final java.util.List c;
    private int d;
    private boolean e;
    private long f;

    static XhsPrivateMsgHistoryCacheUtil$CacheEntry()
    {
        return;
    }

    public XhsPrivateMsgHistoryCacheUtil$CacheEntry(String p2, java.util.List p3, java.util.List p4, int p5, boolean p6, long p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "chatRecords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "unreads");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public synthetic XhsPrivateMsgHistoryCacheUtil$CacheEntry(String p7, java.util.List p8, java.util.List p9, int p10, boolean p11, long p12, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        java.util.List v0_1;
        if ((p14 & 2) == 0) {
            v0_1 = p8;
        } else {
            v0_1 = new java.util.ArrayList();
        }
        java.util.List v1_1;
        if ((p14 & 4) == 0) {
            v1_1 = p9;
        } else {
            v1_1 = new java.util.ArrayList();
        }
        int v2_1;
        boolean v3 = 0;
        if ((p14 & 8) == 0) {
            v2_1 = p10;
        } else {
            v2_1 = 0;
        }
        if ((p14 & 16) == 0) {
            v3 = p11;
        }
        long v14_1;
        if ((p14 & 32) == 0) {
            v14_1 = p12;
        } else {
            v14_1 = 0;
        }
        this(p7, v0_1, v1_1, v2_1, v3, v14_1);
        return;
    }

    public static synthetic com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry h(com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry p0, String p1, java.util.List p2, java.util.List p3, int p4, boolean p5, long p6, int p8, Object p9)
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
        return p0.g(p1, p2, p3, p4, p5, p6);
    }

    public final String a()
    {
        return this.a;
    }

    public final java.util.List b()
    {
        return this.b;
    }

    public final java.util.List c()
    {
        return this.c;
    }

    public final int d()
    {
        return this.d;
    }

    public final boolean e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry) p8).c)) {
                            if (this.d == ((com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry) p8).d) {
                                if (this.e == ((com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry) p8).e) {
                                    if (this.f == ((com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry) p8).f) {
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

    public final long f()
    {
        return this.f;
    }

    public final com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry g(String p10, java.util.List p11, java.util.List p12, int p13, boolean p14, long p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "chatRecords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "unreads");
        return new com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry(p10, p11, p12, p13, p14, p15);
    }

    public int hashCode()
    {
        int v0_3 = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d));
        int v1_3 = this.e;
        if (v1_3 != 0) {
            v1_3 = 1;
        }
        return ((((v0_3 * 31) + v1_3) * 31) + Long.hashCode(this.f));
    }

    public final java.util.List i()
    {
        return this.b;
    }

    public final String j()
    {
        return this.a;
    }

    public final int k()
    {
        return this.d;
    }

    public final boolean l()
    {
        return this.e;
    }

    public final java.util.List m()
    {
        return this.c;
    }

    public final long n()
    {
        return this.f;
    }

    public final void o(int p1)
    {
        this.d = p1;
        return;
    }

    public final void p(boolean p1)
    {
        this.e = p1;
        return;
    }

    public final void q(long p1)
    {
        this.f = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.List v1 = this.b;
        java.util.List v2 = this.c;
        int v3 = this.d;
        boolean v4 = this.e;
        long v5 = this.f;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("CacheEntry(key=");
        v7_1.append(v0_0);
        v7_1.append(", chatRecords=");
        v7_1.append(v1);
        v7_1.append(", unreads=");
        v7_1.append(v2);
        v7_1.append(", roundNum=");
        v7_1.append(v3);
        v7_1.append(", stable=");
        v7_1.append(v4);
        v7_1.append(", updateTime=");
        v7_1.append(v5);
        v7_1.append(")");
        return v7_1.toString();
    }
}
