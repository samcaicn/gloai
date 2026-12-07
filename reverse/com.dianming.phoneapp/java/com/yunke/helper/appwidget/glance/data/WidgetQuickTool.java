package com.yunke.helper.appwidget.glance.data;
public final class WidgetQuickTool {
    public static final int $stable;
    private final int iconRes;
    private final String name;
    private final String targetClassName;
    private final int taskId;

    static WidgetQuickTool()
    {
        return;
    }

    public WidgetQuickTool(String p2, int p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "targetClassName");
        this.name = p2;
        this.iconRes = p3;
        this.targetClassName = p4;
        this.taskId = p5;
        return;
    }

    public static synthetic com.yunke.helper.appwidget.glance.data.WidgetQuickTool copy$default(com.yunke.helper.appwidget.glance.data.WidgetQuickTool p0, String p1, int p2, String p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.iconRes;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.targetClassName;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.taskId;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.name;
    }

    public final int component2()
    {
        return this.iconRes;
    }

    public final String component3()
    {
        return this.targetClassName;
    }

    public final int component4()
    {
        return this.taskId;
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetQuickTool copy(String p2, int p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "targetClassName");
        return new com.yunke.helper.appwidget.glance.data.WidgetQuickTool(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.appwidget.glance.data.WidgetQuickTool)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.helper.appwidget.glance.data.WidgetQuickTool) p5).name)) {
                    if (this.iconRes == ((com.yunke.helper.appwidget.glance.data.WidgetQuickTool) p5).iconRes) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.targetClassName, ((com.yunke.helper.appwidget.glance.data.WidgetQuickTool) p5).targetClassName)) {
                            if (this.taskId == ((com.yunke.helper.appwidget.glance.data.WidgetQuickTool) p5).taskId) {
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

    public final int getIconRes()
    {
        return this.iconRes;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getTargetClassName()
    {
        return this.targetClassName;
    }

    public final int getTaskId()
    {
        return this.taskId;
    }

    public int hashCode()
    {
        return ((((((this.name.hashCode() * 31) + Integer.hashCode(this.iconRes)) * 31) + this.targetClassName.hashCode()) * 31) + Integer.hashCode(this.taskId));
    }

    public String toString()
    {
        String v0_0 = this.name;
        int v1 = this.iconRes;
        String v2 = this.targetClassName;
        int v3 = this.taskId;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("WidgetQuickTool(name=");
        v4_1.append(v0_0);
        v4_1.append(", iconRes=");
        v4_1.append(v1);
        v4_1.append(", targetClassName=");
        v4_1.append(v2);
        v4_1.append(", taskId=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
