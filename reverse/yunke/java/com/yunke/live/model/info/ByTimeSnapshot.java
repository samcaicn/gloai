package com.yunke.live.model.info;
public final class ByTimeSnapshot {
    private final com.yunke.api.rpa.model.ShopCarByTime byTime;
    private int currentIndex;
    private long showTimestamp;

    public ByTimeSnapshot(com.yunke.api.rpa.model.ShopCarByTime p2, int p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "byTime");
        this.byTime = p2;
        this.currentIndex = p3;
        this.showTimestamp = p4;
        return;
    }

    public static synthetic com.yunke.live.model.info.ByTimeSnapshot copy$default(com.yunke.live.model.info.ByTimeSnapshot p0, com.yunke.api.rpa.model.ShopCarByTime p1, int p2, long p3, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.byTime;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.currentIndex;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.showTimestamp;
        }
        return p0.copy(p1, p2, p3);
    }

    public final com.yunke.api.rpa.model.ShopCarByTime component1()
    {
        return this.byTime;
    }

    public final int component2()
    {
        return this.currentIndex;
    }

    public final long component3()
    {
        return this.showTimestamp;
    }

    public final com.yunke.live.model.info.ByTimeSnapshot copy(com.yunke.api.rpa.model.ShopCarByTime p1, int p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "byTime");
        com.yunke.live.model.info.ByTimeSnapshot v0_1 = new com.yunke.live.model.info.ByTimeSnapshot;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.live.model.info.ByTimeSnapshot)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.byTime, ((com.yunke.live.model.info.ByTimeSnapshot) p6).byTime)) {
                    if (this.currentIndex == ((com.yunke.live.model.info.ByTimeSnapshot) p6).currentIndex) {
                        if (this.showTimestamp == ((com.yunke.live.model.info.ByTimeSnapshot) p6).showTimestamp) {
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

    public final com.yunke.api.rpa.model.ShopCarByTime getByTime()
    {
        return this.byTime;
    }

    public final int getCurrentIndex()
    {
        return this.currentIndex;
    }

    public final long getShowTimestamp()
    {
        return this.showTimestamp;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.showTimestamp) + com.yunke.live.business.avsync.i.a(this.currentIndex, (this.byTime.hashCode() * 31), 31));
    }

    public final void setCurrentIndex(int p1)
    {
        this.currentIndex = p1;
        return;
    }

    public final void setShowTimestamp(long p1)
    {
        this.showTimestamp = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.byTime;
        int v1 = this.currentIndex;
        long v2 = this.showTimestamp;
        String v5_2 = new StringBuilder;
        v5_2();
        v5_2.append("ByTimeSnapshot(byTime=");
        v5_2.append(v0_0);
        v5_2.append(", currentIndex=");
        v5_2.append(v1);
        v5_2.append(", showTimestamp=");
        v5_2.append(v2);
        v5_2.append(")");
        return v5_2.toString();
    }
}
