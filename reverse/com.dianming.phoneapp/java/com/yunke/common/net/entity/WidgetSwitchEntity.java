package com.yunke.common.net.entity;
public final class WidgetSwitchEntity implements x2.b {
    private final boolean widgetEnabled;

    public WidgetSwitchEntity()
    {
        this(0, 1, 0);
        return;
    }

    public WidgetSwitchEntity(boolean p1)
    {
        this.widgetEnabled = p1;
        return;
    }

    public synthetic WidgetSwitchEntity(boolean p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.common.net.entity.WidgetSwitchEntity copy$default(com.yunke.common.net.entity.WidgetSwitchEntity p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.widgetEnabled;
        }
        return p0.copy(p1);
    }

    public final boolean component1()
    {
        return this.widgetEnabled;
    }

    public final com.yunke.common.net.entity.WidgetSwitchEntity copy(boolean p2)
    {
        return new com.yunke.common.net.entity.WidgetSwitchEntity(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.common.net.entity.WidgetSwitchEntity)) {
                if (this.widgetEnabled == ((com.yunke.common.net.entity.WidgetSwitchEntity) p4).widgetEnabled) {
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

    public final boolean getWidgetEnabled()
    {
        return this.widgetEnabled;
    }

    public int hashCode()
    {
        int v0 = this.widgetEnabled;
        if (v0 != 0) {
            v0 = 1;
        }
        return v0;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("WidgetSwitchEntity(widgetEnabled=");
        v0_1.append(this.widgetEnabled);
        v0_1.append(41);
        return v0_1.toString();
    }
}
