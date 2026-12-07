package com.yunke.helper.ui.newMain.repository;
public final class TodayReachSummary {
    public static final int d;
    private final long a;
    private final long b;
    private final long c;

    static TodayReachSummary()
    {
        return;
    }

    public TodayReachSummary(long p1, long p3, long p5)
    {
        this.a = p1;
        this.b = p3;
        this.c = p5;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.repository.TodayReachSummary e(com.yunke.helper.ui.newMain.repository.TodayReachSummary p7, long p8, long p10, long p12, int p14, Object p15)
    {
        if ((p14 & 1) != 0) {
            p8 = p7.a;
        }
        if ((p14 & 2) != 0) {
            p10 = p7.b;
        }
        if ((p14 & 4) != 0) {
            p12 = p7.c;
        }
        return p7.d(p8, p10, p12);
    }

    public final long a()
    {
        return this.a;
    }

    public final long b()
    {
        return this.b;
    }

    public final long c()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.newMain.repository.TodayReachSummary d(long p8, long p10, long p12)
    {
        return new com.yunke.helper.ui.newMain.repository.TodayReachSummary(p8, p10, p12);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.ui.newMain.repository.TodayReachSummary)) {
                if (this.a == ((com.yunke.helper.ui.newMain.repository.TodayReachSummary) p8).a) {
                    if (this.b == ((com.yunke.helper.ui.newMain.repository.TodayReachSummary) p8).b) {
                        if (this.c == ((com.yunke.helper.ui.newMain.repository.TodayReachSummary) p8).c) {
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
            return 1;
        }
    }

    public final long f()
    {
        return this.b;
    }

    public final long g()
    {
        return this.c;
    }

    public final long h()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((((Long.hashCode(this.a) * 31) + Long.hashCode(this.b)) * 31) + Long.hashCode(this.c));
    }

    public String toString()
    {
        String v0_0 = this.a;
        long v2 = this.b;
        long v4 = this.c;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("TodayReachSummary(pendingReach=");
        v6_1.append(v0_0);
        v6_1.append(", communicate=");
        v6_1.append(v2);
        v6_1.append(", newFriend=");
        v6_1.append(v4);
        v6_1.append(")");
        return v6_1.toString();
    }
}
