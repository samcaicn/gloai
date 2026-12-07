package com.yunke.helper.appwidget.glance.data;
public final class WidgetMaterialSnapshot {
    public static final int $stable;
    private final java.util.List items;
    private final int totalCount;

    static WidgetMaterialSnapshot()
    {
        return;
    }

    public WidgetMaterialSnapshot()
    {
        this(0, 0, 3, 0);
        return;
    }

    public WidgetMaterialSnapshot(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "items");
        this.items = p2;
        this.totalCount = p3;
        return;
    }

    public synthetic WidgetMaterialSnapshot(java.util.List p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot copy$default(com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot p0, java.util.List p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.items;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.totalCount;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.items;
    }

    public final int component2()
    {
        return this.totalCount;
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot copy(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "items");
        return new com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.items, ((com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot) p5).items)) {
                    if (this.totalCount == ((com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot) p5).totalCount) {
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

    public final java.util.List getItems()
    {
        return this.items;
    }

    public final int getTotalCount()
    {
        return this.totalCount;
    }

    public int hashCode()
    {
        return ((this.items.hashCode() * 31) + Integer.hashCode(this.totalCount));
    }

    public String toString()
    {
        String v0_0 = this.items;
        int v1 = this.totalCount;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("WidgetMaterialSnapshot(items=");
        v2_1.append(v0_0);
        v2_1.append(", totalCount=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
