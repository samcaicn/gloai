package com.yunke.helper.appwidget.glance.data;
public final class WidgetTodoSnapshot {
    public static final int $stable;
    private final java.util.List items;
    private final String lastRefreshTime;
    private final int totalCount;

    static WidgetTodoSnapshot()
    {
        return;
    }

    public WidgetTodoSnapshot()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public WidgetTodoSnapshot(java.util.List p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "items");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "lastRefreshTime");
        this.items = p2;
        this.totalCount = p3;
        this.lastRefreshTime = p4;
        return;
    }

    public synthetic WidgetTodoSnapshot(java.util.List p1, int p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot copy$default(com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot p0, java.util.List p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.items;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.totalCount;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.lastRefreshTime;
        }
        return p0.copy(p1, p2, p3);
    }

    public final java.util.List component1()
    {
        return this.items;
    }

    public final int component2()
    {
        return this.totalCount;
    }

    public final String component3()
    {
        return this.lastRefreshTime;
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot copy(java.util.List p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "items");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "lastRefreshTime");
        return new com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.items, ((com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot) p5).items)) {
                    if (this.totalCount == ((com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot) p5).totalCount) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastRefreshTime, ((com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot) p5).lastRefreshTime)) {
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

    public final java.util.List getItems()
    {
        return this.items;
    }

    public final String getLastRefreshTime()
    {
        return this.lastRefreshTime;
    }

    public final int getTotalCount()
    {
        return this.totalCount;
    }

    public int hashCode()
    {
        return ((((this.items.hashCode() * 31) + Integer.hashCode(this.totalCount)) * 31) + this.lastRefreshTime.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.items;
        int v1 = this.totalCount;
        String v2 = this.lastRefreshTime;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("WidgetTodoSnapshot(items=");
        v3_1.append(v0_0);
        v3_1.append(", totalCount=");
        v3_1.append(v1);
        v3_1.append(", lastRefreshTime=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
