package com.yunke.helper.appwidget.glance.data;
public final class WidgetHostingSnapshot {
    public static final int $stable;
    private final int idleMinutes;
    private final String lastRefreshTime;
    private final String robotName;
    private final Boolean running;
    private final String workTimeText;

    static WidgetHostingSnapshot()
    {
        return;
    }

    public WidgetHostingSnapshot()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public WidgetHostingSnapshot(Boolean p2, String p3, int p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "workTimeText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "lastRefreshTime");
        this.running = p2;
        this.workTimeText = p3;
        this.idleMinutes = p4;
        this.robotName = p5;
        this.lastRefreshTime = p6;
        return;
    }

    public synthetic WidgetHostingSnapshot(Boolean p2, String p3, int p4, String p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = "";
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = "";
        }
        int v8_2;
        com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot v3_1;
        String v7_2;
        int v4_1;
        com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot v5_1;
        int v6_1;
        if ((p7 & 16) == 0) {
            v8_2 = p6;
            v7_2 = p5;
            v5_1 = p3;
            v6_1 = p4;
            v3_1 = this;
            v4_1 = p2;
        } else {
            v8_2 = "";
            v6_1 = p4;
            v7_2 = p5;
            v4_1 = p2;
            v5_1 = p3;
            v3_1 = this;
        }
        v3_1(v4_1, v5_1, v6_1, v7_2, v8_2);
        return;
    }

    public static synthetic com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot copy$default(com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot p0, Boolean p1, String p2, int p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.running;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.workTimeText;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.idleMinutes;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.robotName;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.lastRefreshTime;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final Boolean component1()
    {
        return this.running;
    }

    public final String component2()
    {
        return this.workTimeText;
    }

    public final int component3()
    {
        return this.idleMinutes;
    }

    public final String component4()
    {
        return this.robotName;
    }

    public final String component5()
    {
        return this.lastRefreshTime;
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot copy(Boolean p8, String p9, int p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "workTimeText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "lastRefreshTime");
        return new com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.running, ((com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot) p5).running)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.workTimeText, ((com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot) p5).workTimeText)) {
                        if (this.idleMinutes == ((com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot) p5).idleMinutes) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotName, ((com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot) p5).robotName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastRefreshTime, ((com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot) p5).lastRefreshTime)) {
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

    public final int getIdleMinutes()
    {
        return this.idleMinutes;
    }

    public final String getLastRefreshTime()
    {
        return this.lastRefreshTime;
    }

    public final String getRobotName()
    {
        return this.robotName;
    }

    public final Boolean getRunning()
    {
        return this.running;
    }

    public final String getWorkTimeText()
    {
        return this.workTimeText;
    }

    public int hashCode()
    {
        int v0_7;
        int v0_0 = this.running;
        if (v0_0 != 0) {
            v0_7 = v0_0.hashCode();
        } else {
            v0_7 = 0;
        }
        return ((((((((v0_7 * 31) + this.workTimeText.hashCode()) * 31) + Integer.hashCode(this.idleMinutes)) * 31) + this.robotName.hashCode()) * 31) + this.lastRefreshTime.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.running;
        String v1 = this.workTimeText;
        int v2 = this.idleMinutes;
        String v3 = this.robotName;
        String v4 = this.lastRefreshTime;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("WidgetHostingSnapshot(running=");
        v5_1.append(v0_0);
        v5_1.append(", workTimeText=");
        v5_1.append(v1);
        v5_1.append(", idleMinutes=");
        v5_1.append(v2);
        v5_1.append(", robotName=");
        v5_1.append(v3);
        v5_1.append(", lastRefreshTime=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
