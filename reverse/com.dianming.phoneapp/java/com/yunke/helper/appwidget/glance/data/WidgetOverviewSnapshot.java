package com.yunke.helper.appwidget.glance.data;
public final class WidgetOverviewSnapshot {
    public static final int $stable;
    private final long needHandleCount;
    private final long pendingCount;
    private final long reachCount;
    private final long wakeupCount;

    static WidgetOverviewSnapshot()
    {
        return;
    }

    public WidgetOverviewSnapshot()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public WidgetOverviewSnapshot(long p1, long p3, long p5, long p7)
    {
        this.pendingCount = p1;
        this.wakeupCount = p3;
        this.reachCount = p5;
        this.needHandleCount = p7;
        return;
    }

    public synthetic WidgetOverviewSnapshot(long p3, long p5, long p7, long p9, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p3 = 0;
        }
        if ((p11 & 2) != 0) {
            p5 = 0;
        }
        if ((p11 & 4) != 0) {
            p7 = 0;
        }
        long v10;
        if ((p11 & 8) == 0) {
            v10 = p9;
        } else {
            v10 = 0;
        }
        this(p3, p5, p7, v10);
        return;
    }

    public static synthetic com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot copy$default(com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot p9, long p10, long p12, long p14, long p16, int p18, Object p19)
    {
        if ((p18 & 1) != 0) {
            p10 = p9.pendingCount;
        }
        if ((p18 & 2) != 0) {
            p12 = p9.wakeupCount;
        }
        if ((p18 & 4) != 0) {
            p14 = p9.reachCount;
        }
        long v7;
        if ((p18 & 8) == 0) {
            v7 = p16;
        } else {
            v7 = p9.needHandleCount;
        }
        return p9.copy(p10, p12, p14, v7);
    }

    public final long component1()
    {
        return this.pendingCount;
    }

    public final long component2()
    {
        return this.wakeupCount;
    }

    public final long component3()
    {
        return this.reachCount;
    }

    public final long component4()
    {
        return this.needHandleCount;
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot copy(long p10, long p12, long p14, long p16)
    {
        return new com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot(p10, p12, p14, p16);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot)) {
                if (this.pendingCount == ((com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot) p8).pendingCount) {
                    if (this.wakeupCount == ((com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot) p8).wakeupCount) {
                        if (this.reachCount == ((com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot) p8).reachCount) {
                            if (this.needHandleCount == ((com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot) p8).needHandleCount) {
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
            return 1;
        }
    }

    public final long getNeedHandleCount()
    {
        return this.needHandleCount;
    }

    public final long getPendingCount()
    {
        return this.pendingCount;
    }

    public final long getReachCount()
    {
        return this.reachCount;
    }

    public final long getWakeupCount()
    {
        return this.wakeupCount;
    }

    public int hashCode()
    {
        return ((((((Long.hashCode(this.pendingCount) * 31) + Long.hashCode(this.wakeupCount)) * 31) + Long.hashCode(this.reachCount)) * 31) + Long.hashCode(this.needHandleCount));
    }

    public String toString()
    {
        String v0_0 = this.pendingCount;
        long v2 = this.wakeupCount;
        long v4 = this.reachCount;
        long v6 = this.needHandleCount;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("WidgetOverviewSnapshot(pendingCount=");
        v8_1.append(v0_0);
        v8_1.append(", wakeupCount=");
        v8_1.append(v2);
        v8_1.append(", reachCount=");
        v8_1.append(v4);
        v8_1.append(", needHandleCount=");
        v8_1.append(v6);
        v8_1.append(")");
        return v8_1.toString();
    }
}
