package com.yunke.helper.ui.newMain.material.viewModel;
public final class MaterialLibraryUiState {
    public static final int o;
    private final com.yunke.helper.ui.newMain.material.model.MaterialViewType a;
    private final String b;
    private final java.util.List c;
    private final java.util.Map d;
    private final boolean e;
    private final String f;
    private final String g;
    private final int h;
    private final boolean i;
    private final boolean j;
    private final java.util.List k;
    private final boolean l;
    private final Integer m;
    private final int n;

    static MaterialLibraryUiState()
    {
        return;
    }

    public MaterialLibraryUiState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0);
        return;
    }

    public MaterialLibraryUiState(com.yunke.helper.ui.newMain.material.model.MaterialViewType p2, String p3, java.util.List p4, java.util.Map p5, boolean p6, String p7, String p8, int p9, boolean p10, boolean p11, java.util.List p12, boolean p13, Integer p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "viewType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "searchQuery");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "groups");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "selectedGroupIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "manageGroups");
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
        this.n = p15;
        return;
    }

    public synthetic MaterialLibraryUiState(com.yunke.helper.ui.newMain.material.model.MaterialViewType p17, String p18, java.util.List p19, java.util.Map p20, boolean p21, String p22, String p23, int p24, boolean p25, boolean p26, java.util.List p27, boolean p28, Integer p29, int p30, int p31, kotlin.jvm.internal.DefaultConstructorMarker p32)
    {
        com.yunke.helper.ui.newMain.material.model.MaterialViewType v1_1;
        if ((p31 & 1) == 0) {
            v1_1 = p17;
        } else {
            v1_1 = com.yunke.helper.ui.newMain.material.model.MaterialViewType.e;
        }
        String v2_1;
        if ((p31 & 2) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = "";
        }
        java.util.List v3_0;
        if ((p31 & 4) == 0) {
            v3_0 = p19;
        } else {
            v3_0 = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.Map v4_1;
        if ((p31 & 8) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = kotlin.collections.MapsKt.emptyMap();
        }
        boolean v5_1;
        if ((p31 & 16) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = 0;
        }
        String v7_1;
        Integer v8 = 0;
        if ((p31 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = 0;
        }
        String v9_1;
        if ((p31 & 64) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = 0;
        }
        int v10_1;
        if ((p31 & 128) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = 0;
        }
        boolean v11_1;
        if ((p31 & 256) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = 0;
        }
        boolean v12_1;
        if ((p31 & 512) == 0) {
            v12_1 = p26;
        } else {
            v12_1 = 0;
        }
        java.util.List v13_1;
        if ((p31 & 1024) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        boolean v14_1;
        if ((p31 & 2048) == 0) {
            v14_1 = p28;
        } else {
            v14_1 = 0;
        }
        if ((p31 & 4096) == 0) {
            v8 = p29;
        }
        int v31_1;
        if ((p31 & 8192) == 0) {
            v31_1 = p30;
        } else {
            v31_1 = 0;
        }
        this(v1_1, v2_1, v3_0, v4_1, v5_1, v7_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v8, v31_1);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState p(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState p14, com.yunke.helper.ui.newMain.material.model.MaterialViewType p15, String p16, java.util.List p17, java.util.Map p18, boolean p19, String p20, String p21, int p22, boolean p23, boolean p24, java.util.List p25, boolean p26, Integer p27, int p28, int p29, Object p30)
    {
        com.yunke.helper.ui.newMain.material.model.MaterialViewType v1_1;
        if ((p29 & 1) == 0) {
            v1_1 = p15;
        } else {
            v1_1 = p14.a;
        }
        String v2_1;
        if ((p29 & 2) == 0) {
            v2_1 = p16;
        } else {
            v2_1 = p14.b;
        }
        java.util.List v3_0;
        if ((p29 & 4) == 0) {
            v3_0 = p17;
        } else {
            v3_0 = p14.c;
        }
        java.util.Map v4_1;
        if ((p29 & 8) == 0) {
            v4_1 = p18;
        } else {
            v4_1 = p14.d;
        }
        boolean v5_1;
        if ((p29 & 16) == 0) {
            v5_1 = p19;
        } else {
            v5_1 = p14.e;
        }
        String v6_1;
        if ((p29 & 32) == 0) {
            v6_1 = p20;
        } else {
            v6_1 = p14.f;
        }
        String v7_1;
        if ((p29 & 64) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = p14.g;
        }
        int v8_1;
        if ((p29 & 128) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = p14.h;
        }
        boolean v9_1;
        if ((p29 & 256) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = p14.i;
        }
        boolean v10_1;
        if ((p29 & 512) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = p14.j;
        }
        java.util.List v11_1;
        if ((p29 & 1024) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = p14.k;
        }
        boolean v12_1;
        if ((p29 & 2048) == 0) {
            v12_1 = p26;
        } else {
            v12_1 = p14.l;
        }
        Integer v13_1;
        if ((p29 & 4096) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = p14.m;
        }
        int v29_1;
        if ((p29 & 8192) == 0) {
            v29_1 = p28;
        } else {
            v29_1 = p14.n;
        }
        return p14.o(v1_1, v2_1, v3_0, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v29_1);
    }

    public final Integer A()
    {
        return ((Integer) this.d.get(this.a));
    }

    public final java.util.Map B()
    {
        return this.d;
    }

    public final boolean C()
    {
        return this.j;
    }

    public final boolean D()
    {
        return this.i;
    }

    public final String E()
    {
        return this.g;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialViewType F()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialViewType a()
    {
        return this.a;
    }

    public final boolean b()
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

    public final Integer e()
    {
        return this.m;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState)) {
                if (this.a == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).d)) {
                                if (this.e == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).e) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).g)) {
                                            if (this.h == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).h) {
                                                if (this.i == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).i) {
                                                    if (this.j == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).j) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).k)) {
                                                            if (this.l == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).l) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.m, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).m)) {
                                                                    if (this.n == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).n) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int f()
    {
        return this.n;
    }

    public final String g()
    {
        return this.b;
    }

    public final java.util.List h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int v0_3 = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode());
        int v1_3 = this.e;
        boolean v2 = 1;
        if (v1_3 != 0) {
            v1_3 = 1;
        }
        int v1_5;
        int v0_7 = (((v0_3 * 31) + v1_3) * 31);
        int v1_4 = this.f;
        int v3 = 0;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v1_7;
        int v0_10 = ((v0_7 + v1_5) * 31);
        int v1_6 = this.g;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        int v0_13 = (((v0_10 + v1_7) * 31) + Integer.hashCode(this.h));
        int v1_11 = this.i;
        if (v1_11 != 0) {
            v1_11 = 1;
        }
        int v1_12 = this.j;
        if (v1_12 != 0) {
            v1_12 = 1;
        }
        int v0_19 = ((((((v0_13 * 31) + v1_11) * 31) + v1_12) * 31) + this.k.hashCode());
        int v1_16 = this.l;
        if (v1_16 == 0) {
            v2 = v1_16;
        }
        int v0_22 = (((v0_19 * 31) + v2) * 31);
        int v1_17 = this.m;
        if (v1_17 != 0) {
            v3 = v1_17.hashCode();
        }
        return (((v0_22 + v3) * 31) + Integer.hashCode(this.n));
    }

    public final java.util.Map i()
    {
        return this.d;
    }

    public final boolean j()
    {
        return this.e;
    }

    public final String k()
    {
        return this.f;
    }

    public final String l()
    {
        return this.g;
    }

    public final int m()
    {
        return this.h;
    }

    public final boolean n()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState o(com.yunke.helper.ui.newMain.material.model.MaterialViewType p17, String p18, java.util.List p19, java.util.Map p20, boolean p21, String p22, String p23, int p24, boolean p25, boolean p26, java.util.List p27, boolean p28, Integer p29, int p30)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "viewType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "searchQuery");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "groups");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "selectedGroupIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "manageGroups");
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState(p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30);
    }

    public final String q()
    {
        return this.f;
    }

    public final boolean r()
    {
        return this.e;
    }

    public final java.util.List s()
    {
        return this.c;
    }

    public final java.util.List t()
    {
        return this.k;
    }

    public String toString()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialViewType v1 = this.a;
        String v2 = this.b;
        java.util.List v3 = this.c;
        java.util.Map v4 = this.d;
        boolean v5 = this.e;
        String v6 = this.f;
        String v7 = this.g;
        int v8 = this.h;
        boolean v9 = this.i;
        boolean v10 = this.j;
        java.util.List v11 = this.k;
        boolean v12 = this.l;
        Integer v13 = this.m;
        int v14 = this.n;
        StringBuilder v15_1 = new StringBuilder();
        v15_1.append("MaterialLibraryUiState(viewType=");
        v15_1.append(v1);
        v15_1.append(", searchQuery=");
        v15_1.append(v2);
        v15_1.append(", groups=");
        v15_1.append(v3);
        v15_1.append(", selectedGroupIds=");
        v15_1.append(v4);
        v15_1.append(", groupExpanded=");
        v15_1.append(v5);
        v15_1.append(", expandedId=");
        v15_1.append(v6);
        v15_1.append(", submittedQuery=");
        v15_1.append(v7);
        v15_1.append(", searchTick=");
        v15_1.append(v8);
        v15_1.append(", showManageSheet=");
        v15_1.append(v9);
        v15_1.append(", showCreateSheet=");
        v15_1.append(v10);
        v15_1.append(", manageGroups=");
        v15_1.append(v11);
        v15_1.append(", manageLoadFailed=");
        v15_1.append(v12);
        v15_1.append(", renamingGroupId=");
        v15_1.append(v13);
        v15_1.append(", manageRevealTick=");
        v15_1.append(v14);
        v15_1.append(")");
        return v15_1.toString();
    }

    public final boolean u()
    {
        return this.l;
    }

    public final int v()
    {
        return this.n;
    }

    public final Integer w()
    {
        return this.m;
    }

    public final String x()
    {
        return this.b;
    }

    public final int y()
    {
        return this.h;
    }

    public final boolean z()
    {
        if (this.g == null) {
            return 0;
        } else {
            return 1;
        }
    }
}
