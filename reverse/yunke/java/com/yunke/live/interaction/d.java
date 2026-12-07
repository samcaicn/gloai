package com.yunke.live.interaction;
public final class d {
    public final int a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final Long h;
    public final Long i;

    public d(int p1, long p2, long p4, long p6, long p8, long p10, long p12, Long p14, Long p15)
    {
        this.a = p1;
        this.b = p2;
        this.c = p4;
        this.d = p6;
        this.e = p8;
        this.f = p10;
        this.g = p12;
        this.h = p14;
        this.i = p15;
        return;
    }

    public final long a()
    {
        return this.g;
    }

    public final long b()
    {
        return this.b;
    }

    public final int c()
    {
        return this.a;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.live.interaction.d)) {
                if (this.a == ((com.yunke.live.interaction.d) p8).a) {
                    if (this.b == ((com.yunke.live.interaction.d) p8).b) {
                        if (this.c == ((com.yunke.live.interaction.d) p8).c) {
                            if (this.d == ((com.yunke.live.interaction.d) p8).d) {
                                if (this.e == ((com.yunke.live.interaction.d) p8).e) {
                                    if (this.f == ((com.yunke.live.interaction.d) p8).f) {
                                        if (this.g == ((com.yunke.live.interaction.d) p8).g) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.live.interaction.d) p8).h)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.live.interaction.d) p8).i)) {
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
            return 1;
        }
    }

    public int hashCode()
    {
        int v2_5;
        int v0_6 = com.yunke.live.business.avsync.j.a(this.g, com.yunke.live.business.avsync.j.a(this.f, com.yunke.live.business.avsync.j.a(this.e, com.yunke.live.business.avsync.j.a(this.d, com.yunke.live.business.avsync.j.a(this.c, com.yunke.live.business.avsync.j.a(this.b, (Integer.hashCode(this.a) * 31), 31), 31), 31), 31), 31), 31);
        int v2_4 = this.h;
        int v3 = 0;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v0_8 = ((v0_6 + v2_5) * 31);
        Long v4_1 = this.i;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_8 + v3);
    }

    public String toString()
    {
        String v0_0 = this.a;
        long v1 = this.b;
        long v3 = this.c;
        long v5 = this.d;
        long v7 = this.e;
        long v9 = this.f;
        long v11 = this.g;
        String v14_2 = new StringBuilder;
        v14_2();
        v14_2.append("MetricsSummary(totalMinutes=");
        v14_2.append(v0_0);
        v14_2.append(", totalAudience=");
        v14_2.append(v1);
        v14_2.append(", totalBarrages=");
        v14_2.append(v3);
        v14_2.append(", totalLikes=");
        v14_2.append(v5);
        v14_2.append(", totalFollows=");
        v14_2.append(v7);
        v14_2.append(", avgAudience/min=");
        v14_2.append(v9);
        v14_2.append(", avgBarrages/min=");
        v14_2.append(v11);
        v14_2.append(")");
        return v14_2.toString();
    }
}
