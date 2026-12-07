package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeMsgViewModel$MsgItemUiModel {
    public static final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel$Companion i;
    public static final int j;
    private final String a;
    private final int b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final boolean h;

    static HomeMsgViewModel$MsgItemUiModel()
    {
        com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel.i = new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel$Companion(0);
        return;
    }

    public HomeMsgViewModel$MsgItemUiModel(String p2, int p3, String p4, String p5, String p6, String p7, String p8, boolean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "timeText");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        return;
    }

    public static synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel j(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel p0, String p1, int p2, String p3, String p4, String p5, String p6, String p7, boolean p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.h;
        }
        return p0.i(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String a()
    {
        return this.a;
    }

    public final int b()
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
            if ((p5 instanceof com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) p5).g)) {
                                            if (this.h == ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) p5).h) {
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

    public final String f()
    {
        return this.f;
    }

    public final String g()
    {
        return this.g;
    }

    public final boolean h()
    {
        return this.h;
    }

    public int hashCode()
    {
        int v0_11 = ((((((((((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode());
        int v1_9 = this.h;
        if (v1_9 != 0) {
            v1_9 = 1;
        }
        return ((v0_11 * 31) + v1_9);
    }

    public final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel i(String p11, int p12, String p13, String p14, String p15, String p16, String p17, boolean p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "timeText");
        return new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel(p11, p12, p13, p14, p15, p16, p17, p18);
    }

    public final String k()
    {
        return this.f;
    }

    public final String l()
    {
        return this.a;
    }

    public final String m()
    {
        return this.c;
    }

    public final String n()
    {
        return this.d;
    }

    public final String o()
    {
        return this.g;
    }

    public final String p()
    {
        return this.e;
    }

    public final int q()
    {
        return this.b;
    }

    public final boolean r()
    {
        return this.h;
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        String v5 = this.f;
        String v6 = this.g;
        boolean v7 = this.h;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("MsgItemUiModel(id=");
        v8_1.append(v0_0);
        v8_1.append(", type=");
        v8_1.append(v1);
        v8_1.append(", taskKey=");
        v8_1.append(v2);
        v8_1.append(", taskType=");
        v8_1.append(v3);
        v8_1.append(", title=");
        v8_1.append(v4);
        v8_1.append(", content=");
        v8_1.append(v5);
        v8_1.append(", timeText=");
        v8_1.append(v6);
        v8_1.append(", isRead=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }
}
