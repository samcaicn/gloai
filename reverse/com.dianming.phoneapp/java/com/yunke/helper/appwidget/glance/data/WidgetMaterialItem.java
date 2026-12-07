package com.yunke.helper.appwidget.glance.data;
public final class WidgetMaterialItem {
    public static final int $stable;
    private final com.yunke.helper.appwidget.glance.data.WidgetMaterialTag tag;
    private final String title;

    static WidgetMaterialItem()
    {
        return;
    }

    public WidgetMaterialItem(String p2, com.yunke.helper.appwidget.glance.data.WidgetMaterialTag p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tag");
        this.title = p2;
        this.tag = p3;
        return;
    }

    public synthetic WidgetMaterialItem(String p1, com.yunke.helper.appwidget.glance.data.WidgetMaterialTag p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.NONE;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialItem copy$default(com.yunke.helper.appwidget.glance.data.WidgetMaterialItem p0, String p1, com.yunke.helper.appwidget.glance.data.WidgetMaterialTag p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.tag;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.title;
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetMaterialTag component2()
    {
        return this.tag;
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetMaterialItem copy(String p2, com.yunke.helper.appwidget.glance.data.WidgetMaterialTag p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tag");
        return new com.yunke.helper.appwidget.glance.data.WidgetMaterialItem(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.appwidget.glance.data.WidgetMaterialItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.helper.appwidget.glance.data.WidgetMaterialItem) p5).title)) {
                    if (this.tag == ((com.yunke.helper.appwidget.glance.data.WidgetMaterialItem) p5).tag) {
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

    public final com.yunke.helper.appwidget.glance.data.WidgetMaterialTag getTag()
    {
        return this.tag;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        return ((this.title.hashCode() * 31) + this.tag.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.title;
        com.yunke.helper.appwidget.glance.data.WidgetMaterialTag v1 = this.tag;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("WidgetMaterialItem(title=");
        v2_1.append(v0_0);
        v2_1.append(", tag=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
