package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingAiReplyUiState {
    public static final int m = 8;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final java.util.List f;
    private final com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval g;
    private final String h;
    private final boolean i;
    private final java.util.List j;
    private final boolean k;
    private final boolean l;

    static HostingAiReplyUiState()
    {
        return;
    }

    public HostingAiReplyUiState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public HostingAiReplyUiState(String p2, String p3, String p4, String p5, String p6, java.util.List p7, com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval p8, String p9, boolean p10, java.util.List p11, boolean p12, boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "assistantName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "assistantDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "assistantAvatarUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "platforms");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "checkInterval");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "customMinutes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "msgReplyConfigs");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        this.j = p11;
        this.k = p12;
        this.l = p13;
        return;
    }

    public synthetic HostingAiReplyUiState(String p2, String p3, String p4, String p5, String p6, java.util.List p7, com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval p8, String p9, boolean p10, java.util.List p11, boolean p12, boolean p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p2 = "";
        }
        if ((p14 & 2) != 0) {
            p3 = "未设置";
        }
        if ((p14 & 4) != 0) {
            p4 = "暂无描述";
        }
        if ((p14 & 8) != 0) {
            p5 = "";
        }
        if ((p14 & 16) != 0) {
            p6 = 0;
        }
        if ((p14 & 32) != 0) {
            p7 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p14 & 64) != 0) {
            p8 = com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.b;
        }
        if ((p14 & 128) != 0) {
            p9 = "";
        }
        if ((p14 & 256) != 0) {
            p10 = 0;
        }
        if ((p14 & 512) != 0) {
            p11 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p14 & 1024) != 0) {
            p12 = 0;
        }
        if ((p14 & 2048) != 0) {
            p13 = 1;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState n(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState p0, String p1, String p2, String p3, String p4, String p5, java.util.List p6, com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval p7, String p8, boolean p9, java.util.List p10, boolean p11, boolean p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.h;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.i;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.j;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.k;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.l;
        }
        return p0.m(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final String a()
    {
        return this.a;
    }

    public final java.util.List b()
    {
        return this.j;
    }

    public final boolean c()
    {
        return this.k;
    }

    public final boolean d()
    {
        return this.l;
    }

    public final String e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p5).f)) {
                                        if (this.g == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p5).g) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p5).h)) {
                                                if (this.i == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p5).i) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p5).j)) {
                                                        if (this.k == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p5).k) {
                                                            if (this.l == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p5).l) {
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
        return this.c;
    }

    public final String g()
    {
        return this.d;
    }

    public final String h()
    {
        return this.e;
    }

    public int hashCode()
    {
        boolean v1_4;
        int v0_4 = (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31);
        boolean v1_3 = this.e;
        if (v1_3) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v0_13 = (((((((v0_4 + v1_4) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode());
        boolean v1_12 = this.i;
        boolean v2 = 1;
        if (v1_12) {
            v1_12 = 1;
        }
        int v0_17 = ((((v0_13 * 31) + v1_12) * 31) + this.j.hashCode());
        boolean v1_15 = this.k;
        if (v1_15) {
            v1_15 = 1;
        }
        boolean v1_16 = this.l;
        if (!v1_16) {
            v2 = v1_16;
        }
        return ((((v0_17 * 31) + v1_15) * 31) + v2);
    }

    public final java.util.List i()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval j()
    {
        return this.g;
    }

    public final String k()
    {
        return this.h;
    }

    public final boolean l()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState m(String p15, String p16, String p17, String p18, String p19, java.util.List p20, com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval p21, String p22, boolean p23, java.util.List p24, boolean p25, boolean p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "assistantName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "assistantDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "assistantAvatarUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "platforms");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "checkInterval");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "customMinutes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "msgReplyConfigs");
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState(p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26);
    }

    public final String o()
    {
        return this.d;
    }

    public final String p()
    {
        return this.c;
    }

    public final String q()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval r()
    {
        return this.g;
    }

    public final String s()
    {
        return this.h;
    }

    public final boolean t()
    {
        return this.l;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        java.util.List v5 = this.f;
        com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval v6 = this.g;
        String v7 = this.h;
        boolean v8 = this.i;
        java.util.List v9 = this.j;
        boolean v10 = this.k;
        boolean v11 = this.l;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("HostingAiReplyUiState(robotId=");
        v12_1.append(v0_0);
        v12_1.append(", assistantName=");
        v12_1.append(v1);
        v12_1.append(", assistantDesc=");
        v12_1.append(v2);
        v12_1.append(", assistantAvatarUrl=");
        v12_1.append(v3);
        v12_1.append(", pendingRobotType=");
        v12_1.append(v4);
        v12_1.append(", platforms=");
        v12_1.append(v5);
        v12_1.append(", checkInterval=");
        v12_1.append(v6);
        v12_1.append(", customMinutes=");
        v12_1.append(v7);
        v12_1.append(", occlusionBlock=");
        v12_1.append(v8);
        v12_1.append(", msgReplyConfigs=");
        v12_1.append(v9);
        v12_1.append(", saving=");
        v12_1.append(v10);
        v12_1.append(", editable=");
        v12_1.append(v11);
        v12_1.append(")");
        return v12_1.toString();
    }

    public final java.util.List u()
    {
        return this.j;
    }

    public final boolean v()
    {
        return this.i;
    }

    public final String w()
    {
        return this.e;
    }

    public final java.util.List x()
    {
        return this.f;
    }

    public final String y()
    {
        return this.a;
    }

    public final boolean z()
    {
        return this.k;
    }
}
