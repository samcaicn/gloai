package com.yunke.helper.appwidget.glance.ui;
public final class WidgetDayNight {
    public static final int $stable;
    private final long day;
    private final long night;

    static WidgetDayNight()
    {
        return;
    }

    private WidgetDayNight(long p1, long p3)
    {
        this.day = p1;
        this.night = p3;
        return;
    }

    public synthetic WidgetDayNight(long p1, long p3, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        this(p1, p3);
        return;
    }

    public static synthetic com.yunke.helper.appwidget.glance.ui.WidgetDayNight copy--OWjLjI$default(com.yunke.helper.appwidget.glance.ui.WidgetDayNight p0, long p1, long p3, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.day;
        }
        if ((p5 & 2) != 0) {
            p3 = p0.night;
        }
        return p0.copy--OWjLjI(p1, p3);
    }

    public final long component1-0d7_KjU()
    {
        return this.day;
    }

    public final long component2-0d7_KjU()
    {
        return this.night;
    }

    public final com.yunke.helper.appwidget.glance.ui.WidgetDayNight copy--OWjLjI(long p7, long p9)
    {
        return new com.yunke.helper.appwidget.glance.ui.WidgetDayNight(p7, p9, 0);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.appwidget.glance.ui.WidgetDayNight)) {
                if (androidx.compose.ui.graphics.Color.equals-impl0(this.day, ((com.yunke.helper.appwidget.glance.ui.WidgetDayNight) p8).day)) {
                    if (androidx.compose.ui.graphics.Color.equals-impl0(this.night, ((com.yunke.helper.appwidget.glance.ui.WidgetDayNight) p8).night)) {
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
            return 1;
        }
    }

    public final long getDay-0d7_KjU()
    {
        return this.day;
    }

    public final long getNight-0d7_KjU()
    {
        return this.night;
    }

    public final androidx.glance.unit.ColorProvider getProvider()
    {
        return androidx.glance.color.DayNightColorProvidersKt.ColorProvider--OWjLjI(this.day, this.night);
    }

    public int hashCode()
    {
        return ((androidx.compose.ui.graphics.Color.hashCode-impl(this.day) * 31) + androidx.compose.ui.graphics.Color.hashCode-impl(this.night));
    }

    public String toString()
    {
        String v0_4 = androidx.compose.ui.graphics.Color.toString-impl(this.day);
        String v1_1 = androidx.compose.ui.graphics.Color.toString-impl(this.night);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("WidgetDayNight(day=");
        v2_1.append(v0_4);
        v2_1.append(", night=");
        v2_1.append(v1_1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
