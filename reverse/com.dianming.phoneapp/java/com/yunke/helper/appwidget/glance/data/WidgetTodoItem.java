package com.yunke.helper.appwidget.glance.data;
public final class WidgetTodoItem {
    public static final int $stable;
    private final String deadlineText;
    private final boolean pending;
    private final String taskKey;
    private final String title;

    static WidgetTodoItem()
    {
        return;
    }

    public WidgetTodoItem(String p2, String p3, String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "deadlineText");
        this.taskKey = p2;
        this.title = p3;
        this.deadlineText = p4;
        this.pending = p5;
        return;
    }

    public static synthetic com.yunke.helper.appwidget.glance.data.WidgetTodoItem copy$default(com.yunke.helper.appwidget.glance.data.WidgetTodoItem p0, String p1, String p2, String p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.taskKey;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.title;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.deadlineText;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.pending;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.taskKey;
    }

    public final String component2()
    {
        return this.title;
    }

    public final String component3()
    {
        return this.deadlineText;
    }

    public final boolean component4()
    {
        return this.pending;
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetTodoItem copy(String p2, String p3, String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "deadlineText");
        return new com.yunke.helper.appwidget.glance.data.WidgetTodoItem(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.appwidget.glance.data.WidgetTodoItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.helper.appwidget.glance.data.WidgetTodoItem) p5).taskKey)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.helper.appwidget.glance.data.WidgetTodoItem) p5).title)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.deadlineText, ((com.yunke.helper.appwidget.glance.data.WidgetTodoItem) p5).deadlineText)) {
                            if (this.pending == ((com.yunke.helper.appwidget.glance.data.WidgetTodoItem) p5).pending) {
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

    public final String getDeadlineText()
    {
        return this.deadlineText;
    }

    public final boolean getPending()
    {
        return this.pending;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        int v0_1 = ((((this.taskKey.hashCode() * 31) + this.title.hashCode()) * 31) + this.deadlineText.hashCode());
        int v1_1 = this.pending;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        return ((v0_1 * 31) + v1_1);
    }

    public String toString()
    {
        String v0_0 = this.taskKey;
        String v1 = this.title;
        String v2 = this.deadlineText;
        boolean v3 = this.pending;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("WidgetTodoItem(taskKey=");
        v4_1.append(v0_0);
        v4_1.append(", title=");
        v4_1.append(v1);
        v4_1.append(", deadlineText=");
        v4_1.append(v2);
        v4_1.append(", pending=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
