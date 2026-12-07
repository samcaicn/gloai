package com.yunke.helper.ui.newMain.model;
public final class TaskCardUiModel {
    public static final int f;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;

    static TaskCardUiModel()
    {
        return;
    }

    public TaskCardUiModel(String p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "typeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "timeText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "creatorText");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public synthetic TaskCardUiModel(String p7, String p8, String p9, String p10, String p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 16) != 0) {
            p11 = "";
        }
        this(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.model.TaskCardUiModel g(com.yunke.helper.ui.newMain.model.TaskCardUiModel p0, String p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.e;
        }
        return p0.f(p1, p2, p3, p4, p5);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final String e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.model.TaskCardUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.model.TaskCardUiModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.model.TaskCardUiModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.model.TaskCardUiModel) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.model.TaskCardUiModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.model.TaskCardUiModel) p5).e)) {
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

    public final com.yunke.helper.ui.newMain.model.TaskCardUiModel f(String p8, String p9, String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "typeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "timeText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "creatorText");
        return new com.yunke.helper.ui.newMain.model.TaskCardUiModel(p8, p9, p10, p11, p12);
    }

    public final String h()
    {
        return this.e;
    }

    public int hashCode()
    {
        return ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode());
    }

    public final String i()
    {
        return this.a;
    }

    public final String j()
    {
        return this.d;
    }

    public final String k()
    {
        return this.b;
    }

    public final String l()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("TaskCardUiModel(taskKey=");
        v5_1.append(v0_0);
        v5_1.append(", title=");
        v5_1.append(v1);
        v5_1.append(", typeName=");
        v5_1.append(v2);
        v5_1.append(", timeText=");
        v5_1.append(v3);
        v5_1.append(", creatorText=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
