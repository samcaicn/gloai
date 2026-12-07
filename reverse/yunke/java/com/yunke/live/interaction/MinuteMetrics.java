package com.yunke.live.interaction;
public final class MinuteMetrics {
    public static final com.yunke.live.interaction.MinuteMetrics$Companion Companion;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    static MinuteMetrics()
    {
        com.yunke.live.interaction.MinuteMetrics.Companion = new com.yunke.live.interaction.MinuteMetrics$Companion(0);
        return;
    }

    public MinuteMetrics(long p1, long p3, long p5, long p7, long p9)
    {
        this.a = p1;
        this.b = p3;
        this.c = p5;
        this.d = p7;
        this.e = p9;
        return;
    }

    public final long a()
    {
        return this.b;
    }

    public final long b()
    {
        return this.c;
    }

    public final long c()
    {
        return this.e;
    }

    public final long d()
    {
        return this.d;
    }

    public final long e()
    {
        return this.a;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.live.interaction.MinuteMetrics)) {
                if (this.a == ((com.yunke.live.interaction.MinuteMetrics) p8).a) {
                    if (this.b == ((com.yunke.live.interaction.MinuteMetrics) p8).b) {
                        if (this.c == ((com.yunke.live.interaction.MinuteMetrics) p8).c) {
                            if (this.d == ((com.yunke.live.interaction.MinuteMetrics) p8).d) {
                                if (this.e == ((com.yunke.live.interaction.MinuteMetrics) p8).e) {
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
        return (Long.hashCode(this.e) + com.yunke.live.business.avsync.j.a(this.d, com.yunke.live.business.avsync.j.a(this.c, com.yunke.live.business.avsync.j.a(this.b, (Long.hashCode(this.a) * 31), 31), 31), 31));
    }

    public String toString()
    {
        String v0_6 = com.yunke.live.interaction.MinuteMetrics.Companion.formatTime(this.a);
        long v1_1 = this.b;
        long v3 = this.c;
        long v5 = this.d;
        long v7 = this.e;
        String v10_2 = new StringBuilder;
        v10_2();
        v10_2.append("MinuteMetrics(time=");
        v10_2.append(v0_6);
        v10_2.append(", audience=");
        v10_2.append(v1_1);
        v10_2.append(", barrages=");
        v10_2.append(v3);
        v10_2.append(", likes=");
        v10_2.append(v5);
        v10_2.append(", follows=");
        v10_2.append(v7);
        v10_2.append(")");
        return v10_2.toString();
    }
}
