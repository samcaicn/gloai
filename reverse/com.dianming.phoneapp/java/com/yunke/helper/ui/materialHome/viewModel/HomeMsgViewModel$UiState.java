package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeMsgViewModel$UiState {
    public static final int h;
    private final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch a;
    private final java.util.List b;
    private final boolean c;
    private final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel d;
    private final boolean e;
    private final String f;
    private final boolean g;

    static HomeMsgViewModel$UiState()
    {
        return;
    }

    public HomeMsgViewModel$UiState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public HomeMsgViewModel$UiState(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch p2, java.util.List p3, boolean p4, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel p5, boolean p6, String p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "readPatch");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "headInserts");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "browse");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "wechatHead");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public synthetic HomeMsgViewModel$UiState(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch p4, java.util.List p5, boolean p6, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel p7, boolean p8, String p9, boolean p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p4 = new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch(0, 0, 3, 0);
        }
        if ((p11 & 2) != 0) {
            p5 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p11 & 4) != 0) {
            p6 = 0;
        }
        if ((p11 & 8) != 0) {
            p7 = new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel(0, 0, 3, 0);
        }
        if ((p11 & 16) != 0) {
            p8 = 0;
        }
        if ((p11 & 32) != 0) {
            p9 = "";
        }
        int v12_5;
        com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch v6_1;
        com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch v8_1;
        java.util.List v9_1;
        com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState v5_1;
        com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState v7_2;
        com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel v11_2;
        int v10_1;
        if ((p11 & 64) == 0) {
            v12_5 = p10;
            v11_2 = p9;
            v9_1 = p7;
            v10_1 = p8;
            v7_2 = p5;
            v8_1 = p6;
            v5_1 = this;
            v6_1 = p4;
        } else {
            v12_5 = 0;
            v10_1 = p8;
            v11_2 = p9;
            v8_1 = p6;
            v9_1 = p7;
            v6_1 = p4;
            v7_2 = p5;
            v5_1 = this;
        }
        v5_1(v6_1, v7_2, v8_1, v9_1, v10_1, v11_2, v12_5);
        return;
    }

    public static synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState i(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState p0, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch p1, java.util.List p2, boolean p3, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel p4, boolean p5, String p6, boolean p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.g;
        }
        return p0.h(p1, p2, p3, p4, p5, p6, p7);
    }

    public final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch a()
    {
        return this.a;
    }

    public final java.util.List b()
    {
        return this.b;
    }

    public final boolean c()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel d()
    {
        return this.d;
    }

    public final boolean e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) p5).b)) {
                        if (this.c == ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) p5).d)) {
                                if (this.e == ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) p5).e) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) p5).f)) {
                                        if (this.g == ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) p5).g) {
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
            return 1;
        }
    }

    public final String f()
    {
        return this.f;
    }

    public final boolean g()
    {
        return this.g;
    }

    public final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState h(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch p10, java.util.List p11, boolean p12, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel p13, boolean p14, String p15, boolean p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "readPatch");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "headInserts");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "browse");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "wechatHead");
        return new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState(p10, p11, p12, p13, p14, p15, p16);
    }

    public int hashCode()
    {
        int v0_12 = ((this.a.hashCode() * 31) + this.b.hashCode());
        boolean v1_0 = this.c;
        boolean v2 = 1;
        if (v1_0) {
            v1_0 = 1;
        }
        int v0_3 = ((((v0_12 * 31) + v1_0) * 31) + this.d.hashCode());
        boolean v1_3 = this.e;
        if (v1_3) {
            v1_3 = 1;
        }
        int v0_8 = ((((v0_3 * 31) + v1_3) * 31) + this.f.hashCode());
        boolean v1_6 = this.g;
        if (!v1_6) {
            v2 = v1_6;
        }
        return ((v0_8 * 31) + v2);
    }

    public final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel j()
    {
        return this.d;
    }

    public final java.util.List k()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch l()
    {
        return this.a;
    }

    public final boolean m()
    {
        return this.c;
    }

    public final String n()
    {
        return this.f;
    }

    public final boolean o()
    {
        return this.e;
    }

    public final boolean p()
    {
        return this.g;
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.List v1 = this.b;
        boolean v2 = this.c;
        com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel v3 = this.d;
        boolean v4 = this.e;
        String v5 = this.f;
        boolean v6 = this.g;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("UiState(readPatch=");
        v7_1.append(v0_0);
        v7_1.append(", headInserts=");
        v7_1.append(v1);
        v7_1.append(", showClearBtn=");
        v7_1.append(v2);
        v7_1.append(", browse=");
        v7_1.append(v3);
        v7_1.append(", isEnterprise=");
        v7_1.append(v4);
        v7_1.append(", wechatHead=");
        v7_1.append(v5);
        v7_1.append(", isWorkPhone=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
