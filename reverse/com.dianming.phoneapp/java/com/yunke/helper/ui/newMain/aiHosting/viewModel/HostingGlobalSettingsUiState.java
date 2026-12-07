package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingGlobalSettingsUiState {
    public static final int n = 8;
    private final boolean a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration f;
    private final java.util.List g;
    private final java.util.List h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final java.util.List l;
    private final boolean m;

    static HostingGlobalSettingsUiState()
    {
        return;
    }

    public HostingGlobalSettingsUiState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8191, 0);
        return;
    }

    public HostingGlobalSettingsUiState(boolean p2, String p3, String p4, String p5, String p6, com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration p7, java.util.List p8, java.util.List p9, boolean p10, boolean p11, boolean p12, java.util.List p13, boolean p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "aiReplyName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "workEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "idleDuration");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "tasks");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "platforms");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "multiOpenGroups");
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
        this.m = p14;
        return;
    }

    public synthetic HostingGlobalSettingsUiState(boolean p14, String p15, String p16, String p17, String p18, com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration p19, java.util.List p20, java.util.List p21, boolean p22, boolean p23, boolean p24, java.util.List p25, boolean p26, int p27, kotlin.jvm.internal.DefaultConstructorMarker p28)
    {
        if ((p27 & 1) != 0) {
            p14 = 0;
        }
        String v1_2;
        String v3 = "";
        if ((p27 & 2) == 0) {
            v1_2 = p15;
        } else {
            v1_2 = "";
        }
        if ((p27 & 4) == 0) {
            v3 = p16;
        }
        String v4_2;
        if ((p27 & 8) == 0) {
            v4_2 = p17;
        } else {
            v4_2 = "09:00";
        }
        String v5_1;
        if ((p27 & 16) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = "18:00";
        }
        com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration v6_1;
        if ((p27 & 32) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.d;
        }
        java.util.List v7_1;
        if ((p27 & 64) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.List v8_1;
        if ((p27 & 128) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        boolean v9_1;
        if ((p27 & 256) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = 0;
        }
        boolean v10_1;
        if ((p27 & 512) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = 0;
        }
        boolean v11_1;
        if ((p27 & 1024) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = 0;
        }
        java.util.List v12_1;
        if ((p27 & 2048) == 0) {
            v12_1 = p25;
        } else {
            v12_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        boolean v27_1;
        if ((p27 & 4096) == 0) {
            v27_1 = p26;
        } else {
            v27_1 = 0;
        }
        this(p14, v1_2, v3, v4_2, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v27_1);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState o(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState p12, boolean p13, String p14, String p15, String p16, String p17, com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration p18, java.util.List p19, java.util.List p20, boolean p21, boolean p22, boolean p23, java.util.List p24, boolean p25, int p26, Object p27)
    {
        if ((p26 & 1) != 0) {
            p13 = p12.a;
        }
        String v1_2;
        if ((p26 & 2) == 0) {
            v1_2 = p14;
        } else {
            v1_2 = p12.b;
        }
        String v2_0;
        if ((p26 & 4) == 0) {
            v2_0 = p15;
        } else {
            v2_0 = p12.c;
        }
        String v3_1;
        if ((p26 & 8) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = p12.d;
        }
        String v4_1;
        if ((p26 & 16) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = p12.e;
        }
        com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration v5_1;
        if ((p26 & 32) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = p12.f;
        }
        java.util.List v6_1;
        if ((p26 & 64) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = p12.g;
        }
        java.util.List v7_1;
        if ((p26 & 128) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = p12.h;
        }
        boolean v8_1;
        if ((p26 & 256) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = p12.i;
        }
        boolean v9_1;
        if ((p26 & 512) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = p12.j;
        }
        boolean v10_1;
        if ((p26 & 1024) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = p12.k;
        }
        java.util.List v11_1;
        if ((p26 & 2048) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = p12.l;
        }
        if ((p26 & 4096) == 0) {
            p27 = p25;
        } else {
            p27 = p12.m;
        }
        return p12.n(p13, v1_2, v2_0, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, p27);
    }

    public final String A()
    {
        return this.e;
    }

    public final String B()
    {
        return this.d;
    }

    public final String C()
    {
        String v0_0 = this.d;
        String v1 = this.e;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v0_0);
        v2_1.append("-");
        v2_1.append(v1);
        return v2_1.toString();
    }

    public final boolean a()
    {
        return this.a;
    }

    public final boolean b()
    {
        return this.j;
    }

    public final boolean c()
    {
        return this.k;
    }

    public final java.util.List d()
    {
        return this.l;
    }

    public final boolean e()
    {
        return this.m;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState)) {
                if (this.a == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).e)) {
                                    if (this.f == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).f) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).h)) {
                                                if (this.i == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).i) {
                                                    if (this.j == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).j) {
                                                        if (this.k == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).k) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.l, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).l)) {
                                                                if (this.m == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p5).m) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String f()
    {
        return this.b;
    }

    public final String g()
    {
        return this.c;
    }

    public final String h()
    {
        return this.d;
    }

    public int hashCode()
    {
        int v0_0 = this.a;
        boolean v1 = 1;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        int v0_11 = ((((((((((((((v0_0 * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode());
        boolean v2_12 = this.i;
        if (v2_12) {
            v2_12 = 1;
        }
        boolean v2_13 = this.j;
        if (v2_13) {
            v2_13 = 1;
        }
        boolean v2_15 = this.k;
        if (v2_15) {
            v2_15 = 1;
        }
        int v0_20 = ((((((((v0_11 * 31) + v2_12) * 31) + v2_13) * 31) + v2_15) * 31) + this.l.hashCode());
        boolean v2_18 = this.m;
        if (!v2_18) {
            v1 = v2_18;
        }
        return ((v0_20 * 31) + v1);
    }

    public final String i()
    {
        return this.e;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration j()
    {
        return this.f;
    }

    public final java.util.List k()
    {
        return this.g;
    }

    public final java.util.List l()
    {
        return this.h;
    }

    public final boolean m()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState n(boolean p16, String p17, String p18, String p19, String p20, com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration p21, java.util.List p22, java.util.List p23, boolean p24, boolean p25, boolean p26, java.util.List p27, boolean p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "aiReplyName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "workEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "idleDuration");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "tasks");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "platforms");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "multiOpenGroups");
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState(p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28);
    }

    public final String p()
    {
        return this.c;
    }

    public final boolean q()
    {
        return this.m;
    }

    public final boolean r()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration s()
    {
        return this.f;
    }

    public final java.util.List t()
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
        com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration v5 = this.f;
        java.util.List v6 = this.g;
        java.util.List v7 = this.h;
        boolean v8 = this.i;
        boolean v9 = this.j;
        boolean v10 = this.k;
        java.util.List v11 = this.l;
        boolean v12 = this.m;
        StringBuilder v13_1 = new StringBuilder();
        v13_1.append("HostingGlobalSettingsUiState(configLoaded=");
        v13_1.append(v0_0);
        v13_1.append(", robotId=");
        v13_1.append(v1);
        v13_1.append(", aiReplyName=");
        v13_1.append(v2);
        v13_1.append(", workStart=");
        v13_1.append(v3);
        v13_1.append(", workEnd=");
        v13_1.append(v4);
        v13_1.append(", idleDuration=");
        v13_1.append(v5);
        v13_1.append(", tasks=");
        v13_1.append(v6);
        v13_1.append(", platforms=");
        v13_1.append(v7);
        v13_1.append(", saving=");
        v13_1.append(v8);
        v13_1.append(", showWorkTimeSheet=");
        v13_1.append(v9);
        v13_1.append(", showMultiOpenSheet=");
        v13_1.append(v10);
        v13_1.append(", multiOpenGroups=");
        v13_1.append(v11);
        v13_1.append(", collectingAccounts=");
        v13_1.append(v12);
        v13_1.append(")");
        return v13_1.toString();
    }

    public final java.util.List u()
    {
        return this.h;
    }

    public final String v()
    {
        return this.b;
    }

    public final boolean w()
    {
        return this.i;
    }

    public final boolean x()
    {
        return this.k;
    }

    public final boolean y()
    {
        return this.j;
    }

    public final java.util.List z()
    {
        return this.g;
    }
}
