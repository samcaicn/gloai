package com.yunke.live.interaction.filter;
public final class a {
    public final String a;
    public final com.yunke.live.interaction.LiveContentType b;
    public final long c;
    public int d;
    public int e;
    public long f;
    public final java.util.Set g;

    public a(String p2, com.yunke.live.interaction.LiveContentType p3, long p4, int p6, int p7, long p8, java.util.Set p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "contentType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "violationUsers");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p6;
        this.e = p7;
        this.f = p8;
        this.g = p10;
        return;
    }

    public synthetic a(String p2, com.yunke.live.interaction.LiveContentType p3, long p4, int p6, int p7, long p8, java.util.Set p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 8) != 0) {
            p6 = 0;
        }
        if ((p11 & 16) != 0) {
            p7 = 0;
        }
        if ((p11 & 32) != 0) {
            p8 = 0;
        }
        if ((p11 & 64) != 0) {
            p10 = new java.util.LinkedHashSet();
        }
        this(p2, p3, p4, p6, p7, p8, p10);
        return;
    }

    public final int a()
    {
        return this.d;
    }

    public final int b()
    {
        return this.e;
    }

    public final java.util.Set c()
    {
        return this.g;
    }

    public final void d(long p1)
    {
        this.f = p1;
        return;
    }

    public final void e(int p1)
    {
        this.d = p1;
        return;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.live.interaction.filter.a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.live.interaction.filter.a) p8).a)) {
                    if (this.b == ((com.yunke.live.interaction.filter.a) p8).b) {
                        if (this.c == ((com.yunke.live.interaction.filter.a) p8).c) {
                            if (this.d == ((com.yunke.live.interaction.filter.a) p8).d) {
                                if (this.e == ((com.yunke.live.interaction.filter.a) p8).e) {
                                    if (this.f == ((com.yunke.live.interaction.filter.a) p8).f) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.live.interaction.filter.a) p8).g)) {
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

    public int hashCode()
    {
        int v1 = 31;
        return (this.g.hashCode() + com.yunke.live.business.avsync.j.a(this.f, com.yunke.live.business.avsync.i.a(this.e, com.yunke.live.business.avsync.i.a(this.d, com.yunke.live.business.avsync.j.a(this.c, ((this.b.hashCode() + (this.a.hashCode() * 31)) * v1), v1), 31), 31), 31));
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.live.interaction.LiveContentType v1 = this.b;
        long v2 = this.c;
        int v4 = this.d;
        int v5 = this.e;
        long v6 = this.f;
        String v10_3 = this.g;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("FilterStatistics(liveTaskId=");
        v8_1.append(v0_0);
        v8_1.append(", contentType=");
        v8_1.append(v1);
        v8_1.append(", startTime=");
        v8_1.append(v2);
        v8_1.append(", totalBlocked=");
        v8_1.append(v4);
        v8_1.append(", totalPassed=");
        v8_1.append(v5);
        v8_1.append(", lastViolationTime=");
        v8_1.append(v6);
        v8_1.append(", violationUsers=");
        v8_1.append(v10_3);
        v8_1.append(")");
        return v8_1.toString();
    }
}
