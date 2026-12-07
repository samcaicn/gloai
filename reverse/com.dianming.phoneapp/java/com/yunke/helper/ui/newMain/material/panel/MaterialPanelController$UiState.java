package com.yunke.helper.ui.newMain.material.panel;
public final class MaterialPanelController$UiState {
    public static final int m = 8;
    private final boolean a;
    private final com.yunke.helper.ui.newMain.material.model.MaterialViewType b;
    private final String c;
    private final String d;
    private final boolean e;
    private final String f;
    private final int g;
    private final boolean h;
    private final Integer i;
    private final Integer j;
    private final java.util.List k;
    private final boolean l;

    static MaterialPanelController$UiState()
    {
        return;
    }

    public MaterialPanelController$UiState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public MaterialPanelController$UiState(boolean p2, com.yunke.helper.ui.newMain.material.model.MaterialViewType p3, String p4, String p5, boolean p6, String p7, int p8, boolean p9, Integer p10, Integer p11, java.util.List p12, boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "query");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "groups");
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

    public synthetic MaterialPanelController$UiState(boolean p12, com.yunke.helper.ui.newMain.material.model.MaterialViewType p13, String p14, String p15, boolean p16, String p17, int p18, boolean p19, Integer p20, Integer p21, java.util.List p22, boolean p23, int p24, kotlin.jvm.internal.DefaultConstructorMarker p25)
    {
        if ((p24 & 1) != 0) {
            p12 = 0;
        }
        if ((p24 & 2) != 0) {
            p13 = com.yunke.helper.ui.newMain.material.model.MaterialViewType.e;
        }
        String v1_1;
        Integer v3 = 0;
        if ((p24 & 4) == 0) {
            v1_1 = p14;
        } else {
            v1_1 = 0;
        }
        String v4_1;
        if ((p24 & 8) == 0) {
            v4_1 = p15;
        } else {
            v4_1 = "";
        }
        boolean v5_1;
        if ((p24 & 16) == 0) {
            v5_1 = p16;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p24 & 32) == 0) {
            v6_1 = p17;
        } else {
            v6_1 = 0;
        }
        int v7_1;
        if ((p24 & 64) == 0) {
            v7_1 = p18;
        } else {
            v7_1 = 0;
        }
        boolean v8_1;
        if ((p24 & 128) == 0) {
            v8_1 = p19;
        } else {
            v8_1 = 0;
        }
        Integer v9_1;
        if ((p24 & 256) == 0) {
            v9_1 = p20;
        } else {
            v9_1 = 0;
        }
        if ((p24 & 512) == 0) {
            v3 = p21;
        }
        java.util.List v10_2;
        if ((p24 & 1024) == 0) {
            v10_2 = p22;
        } else {
            v10_2 = kotlin.collections.CollectionsKt.emptyList();
        }
        boolean v24_1;
        if ((p24 & 2048) == 0) {
            v24_1 = p23;
        } else {
            v24_1 = 0;
        }
        this(p12, p13, v1_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v3, v10_2, v24_1);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState n(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState p0, boolean p1, com.yunke.helper.ui.newMain.material.model.MaterialViewType p2, String p3, String p4, boolean p5, String p6, int p7, boolean p8, Integer p9, Integer p10, java.util.List p11, boolean p12, int p13, Object p14)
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

    public final boolean a()
    {
        return this.a;
    }

    public final Integer b()
    {
        return this.j;
    }

    public final java.util.List c()
    {
        return this.k;
    }

    public final boolean d()
    {
        return this.l;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialViewType e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState)) {
                if (this.a == ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).a) {
                    if (this.b == ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).d)) {
                                if (this.e == ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).e) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).f)) {
                                        if (this.g == ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).g) {
                                            if (this.h == ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).h) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).i)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).j)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).k)) {
                                                            if (this.l == ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).l) {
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

    public final boolean h()
    {
        return this.e;
    }

    public int hashCode()
    {
        int v0_0 = this.a;
        boolean v1 = 1;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        boolean v2_1;
        int v0_22 = (((v0_0 * 31) + this.b.hashCode()) * 31);
        boolean v2_0 = this.c;
        int v3 = 0;
        if (v2_0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v0_3 = (((v0_22 + v2_1) * 31) + this.d.hashCode());
        boolean v2_4 = this.e;
        if (v2_4) {
            v2_4 = 1;
        }
        boolean v2_6;
        int v0_6 = (((v0_3 * 31) + v2_4) * 31);
        boolean v2_5 = this.f;
        if (v2_5) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_9 = (((v0_6 + v2_6) * 31) + Integer.hashCode(this.g));
        boolean v2_9 = this.h;
        if (v2_9) {
            v2_9 = 1;
        }
        boolean v2_11;
        int v0_13 = (((v0_9 * 31) + v2_9) * 31);
        boolean v2_10 = this.i;
        if (v2_10) {
            v2_11 = v2_10.hashCode();
        } else {
            v2_11 = 0;
        }
        int v0_15 = ((v0_13 + v2_11) * 31);
        boolean v2_13 = this.j;
        if (v2_13) {
            v3 = v2_13.hashCode();
        }
        int v0_18 = (((v0_15 + v3) * 31) + this.k.hashCode());
        boolean v2_16 = this.l;
        if (!v2_16) {
            v1 = v2_16;
        }
        return ((v0_18 * 31) + v1);
    }

    public final String i()
    {
        return this.f;
    }

    public final int j()
    {
        return this.g;
    }

    public final boolean k()
    {
        return this.h;
    }

    public final Integer l()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState m(boolean p15, com.yunke.helper.ui.newMain.material.model.MaterialViewType p16, String p17, String p18, boolean p19, String p20, int p21, boolean p22, Integer p23, Integer p24, java.util.List p25, boolean p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "viewType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "query");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "groups");
        return new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState(p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26);
    }

    public final boolean o()
    {
        return this.a;
    }

    public final String p()
    {
        return this.c;
    }

    public final boolean q()
    {
        return this.h;
    }

    public final java.util.List r()
    {
        return this.k;
    }

    public final boolean s()
    {
        return this.l;
    }

    public final String t()
    {
        return this.d;
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.helper.ui.newMain.material.model.MaterialViewType v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        boolean v4 = this.e;
        String v5 = this.f;
        int v6 = this.g;
        boolean v7 = this.h;
        Integer v8 = this.i;
        Integer v9 = this.j;
        java.util.List v10 = this.k;
        boolean v11 = this.l;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("UiState(chatDirectSend=");
        v12_1.append(v0_0);
        v12_1.append(", viewType=");
        v12_1.append(v1);
        v12_1.append(", expandedId=");
        v12_1.append(v2);
        v12_1.append(", query=");
        v12_1.append(v3);
        v12_1.append(", searchOpen=");
        v12_1.append(v4);
        v12_1.append(", submittedQuery=");
        v12_1.append(v5);
        v12_1.append(", searchTick=");
        v12_1.append(v6);
        v12_1.append(", filterOpen=");
        v12_1.append(v7);
        v12_1.append(", selectedGroupId=");
        v12_1.append(v8);
        v12_1.append(", selectedGroupCount=");
        v12_1.append(v9);
        v12_1.append(", groups=");
        v12_1.append(v10);
        v12_1.append(", groupsLoadFailed=");
        v12_1.append(v11);
        v12_1.append(")");
        return v12_1.toString();
    }

    public final boolean u()
    {
        return this.e;
    }

    public final int v()
    {
        return this.g;
    }

    public final Integer w()
    {
        return this.j;
    }

    public final Integer x()
    {
        return this.i;
    }

    public final String y()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialViewType z()
    {
        return this.b;
    }
}
