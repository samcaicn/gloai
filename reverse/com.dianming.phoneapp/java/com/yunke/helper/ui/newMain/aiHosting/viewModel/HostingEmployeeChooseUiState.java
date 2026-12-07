package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingEmployeeChooseUiState {
    public static final int i = 8;
    private final java.util.List a;
    private final com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab b;
    private final boolean c;
    private final com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab d;
    private final java.util.List e;
    private final boolean f;
    private final boolean g;
    private final boolean h;

    static HostingEmployeeChooseUiState()
    {
        return;
    }

    public HostingEmployeeChooseUiState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public HostingEmployeeChooseUiState(java.util.List p2, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p3, boolean p4, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab p5, java.util.List p6, boolean p7, boolean p8, boolean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tabs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "selectedTab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "innerTab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "cards");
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

    public synthetic HostingEmployeeChooseUiState(java.util.List p2, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p3, boolean p4, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab p5, java.util.List p6, boolean p7, boolean p8, boolean p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = kotlin.collections.CollectionsKt.listOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.c);
        }
        if ((p10 & 2) != 0) {
            p3 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.c;
        }
        if ((p10 & 4) != 0) {
            p4 = 0;
        }
        if ((p10 & 8) != 0) {
            p5 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.c;
        }
        if ((p10 & 16) != 0) {
            p6 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p10 & 32) != 0) {
            p7 = 0;
        }
        if ((p10 & 64) != 0) {
            p8 = 0;
        }
        if ((p10 & 128) != 0) {
            p9 = 1;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState j(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState p0, java.util.List p1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p2, boolean p3, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab p4, java.util.List p5, boolean p6, boolean p7, boolean p8, int p9, Object p10)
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

    public final java.util.List a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab b()
    {
        return this.b;
    }

    public final boolean c()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab d()
    {
        return this.d;
    }

    public final java.util.List e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) p5).b) {
                        if (this.c == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) p5).c) {
                            if (this.d == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) p5).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) p5).e)) {
                                    if (this.f == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) p5).f) {
                                        if (this.g == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) p5).g) {
                                            if (this.h == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) p5).h) {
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

    public final boolean f()
    {
        return this.f;
    }

    public final boolean g()
    {
        return this.g;
    }

    public final boolean h()
    {
        return this.h;
    }

    public int hashCode()
    {
        int v0_14 = ((this.a.hashCode() * 31) + this.b.hashCode());
        boolean v1_0 = this.c;
        boolean v2 = 1;
        if (v1_0) {
            v1_0 = 1;
        }
        int v0_6 = ((((((v0_14 * 31) + v1_0) * 31) + this.d.hashCode()) * 31) + this.e.hashCode());
        boolean v1_5 = this.f;
        if (v1_5) {
            v1_5 = 1;
        }
        boolean v1_6 = this.g;
        if (v1_6) {
            v1_6 = 1;
        }
        boolean v1_7 = this.h;
        if (!v1_7) {
            v2 = v1_7;
        }
        return ((((((v0_6 * 31) + v1_5) * 31) + v1_6) * 31) + v2);
    }

    public final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState i(java.util.List p11, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p12, boolean p13, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab p14, java.util.List p15, boolean p16, boolean p17, boolean p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "tabs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "selectedTab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "innerTab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "cards");
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState(p11, p12, p13, p14, p15, p16, p17, p18);
    }

    public final java.util.List k()
    {
        return this.e;
    }

    public final boolean l()
    {
        return this.h;
    }

    public final boolean m()
    {
        return this.g;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab n()
    {
        return this.d;
    }

    public final boolean o()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p()
    {
        return this.b;
    }

    public final boolean q()
    {
        return this.c;
    }

    public final java.util.List r()
    {
        return this.a;
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab v1 = this.b;
        boolean v2 = this.c;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab v3 = this.d;
        java.util.List v4 = this.e;
        boolean v5 = this.f;
        boolean v6 = this.g;
        boolean v7 = this.h;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("HostingEmployeeChooseUiState(tabs=");
        v8_1.append(v0_0);
        v8_1.append(", selectedTab=");
        v8_1.append(v1);
        v8_1.append(", showInnerTabs=");
        v8_1.append(v2);
        v8_1.append(", innerTab=");
        v8_1.append(v3);
        v8_1.append(", cards=");
        v8_1.append(v4);
        v8_1.append(", loading=");
        v8_1.append(v5);
        v8_1.append(", enabling=");
        v8_1.append(v6);
        v8_1.append(", createVisible=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }
}
