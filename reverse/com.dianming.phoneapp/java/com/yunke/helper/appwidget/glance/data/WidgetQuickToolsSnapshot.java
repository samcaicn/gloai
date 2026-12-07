package com.yunke.helper.appwidget.glance.data;
public final class WidgetQuickToolsSnapshot {
    public static final int $stable;
    private final java.util.List tools;

    static WidgetQuickToolsSnapshot()
    {
        return;
    }

    public WidgetQuickToolsSnapshot()
    {
        this(0, 1, 0);
        return;
    }

    public WidgetQuickToolsSnapshot(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tools");
        this.tools = p2;
        return;
    }

    public synthetic WidgetQuickToolsSnapshot(java.util.List p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot copy$default(com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.tools;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.tools;
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot copy(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tools");
        return new com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tools, ((com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot) p4).tools)) {
                    return 1;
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

    public final java.util.List getTools()
    {
        return this.tools;
    }

    public int hashCode()
    {
        return this.tools.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.tools;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("WidgetQuickToolsSnapshot(tools=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
