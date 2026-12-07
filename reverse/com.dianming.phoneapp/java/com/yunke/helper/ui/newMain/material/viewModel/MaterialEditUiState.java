package com.yunke.helper.ui.newMain.material.viewModel;
public final class MaterialEditUiState {
    public static final int p;
    private final java.util.List a;
    private final String b;
    private final String c;
    private final String d;
    private final Integer e;
    private final String f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final java.util.List n;
    private final boolean o;

    static MaterialEditUiState()
    {
        return;
    }

    public MaterialEditUiState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        return;
    }

    public MaterialEditUiState(java.util.List p3, String p4, String p5, String p6, Integer p7, String p8, boolean p9, boolean p10, boolean p11, boolean p12, boolean p13, boolean p14, boolean p15, java.util.List p16, boolean p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "groups");
        this.a = p3;
        this.b = p4;
        this.c = p5;
        this.d = p6;
        this.e = p7;
        this.f = p8;
        this.g = p9;
        this.h = p10;
        this.i = p11;
        this.j = p12;
        this.k = p13;
        this.l = p14;
        this.m = p15;
        this.n = p16;
        this.o = p17;
        return;
    }

    public synthetic MaterialEditUiState(java.util.List p17, String p18, String p19, String p20, Integer p21, String p22, boolean p23, boolean p24, boolean p25, boolean p26, boolean p27, boolean p28, boolean p29, java.util.List p30, boolean p31, int p32, kotlin.jvm.internal.DefaultConstructorMarker p33)
    {
        java.util.List v1_1;
        if ((p32 & 1) == 0) {
            v1_1 = p17;
        } else {
            v1_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v2_0;
        String v3 = "";
        if ((p32 & 2) == 0) {
            v2_0 = p18;
        } else {
            v2_0 = "";
        }
        String v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = "";
        }
        if ((p32 & 8) == 0) {
            v3 = p20;
        }
        Integer v5_2;
        String v6 = 0;
        if ((p32 & 16) == 0) {
            v5_2 = p21;
        } else {
            v5_2 = 0;
        }
        if ((p32 & 32) == 0) {
            v6 = p22;
        }
        boolean v7_2;
        if ((p32 & 64) == 0) {
            v7_2 = p23;
        } else {
            v7_2 = 0;
        }
        boolean v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = 0;
        }
        boolean v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = 0;
        }
        boolean v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = 0;
        }
        boolean v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = 0;
        }
        boolean v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = 0;
        }
        boolean v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = 0;
        }
        java.util.List v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        boolean v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = 0;
        }
        this(v1_1, v2_0, v4_1, v3, v5_2, v6, v7_2, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState q(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState p16, java.util.List p17, String p18, String p19, String p20, Integer p21, String p22, boolean p23, boolean p24, boolean p25, boolean p26, boolean p27, boolean p28, boolean p29, java.util.List p30, boolean p31, int p32, Object p33)
    {
        java.util.List v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.a;
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.b;
        }
        String v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.c;
        }
        String v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.d;
        }
        Integer v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.e;
        }
        String v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.f;
        }
        boolean v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.g;
        }
        boolean v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.h;
        }
        boolean v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.i;
        }
        boolean v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.j;
        }
        boolean v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.k;
        }
        boolean v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.l;
        }
        boolean v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.m;
        }
        java.util.List v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.n;
        }
        boolean v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.o;
        }
        return p16.p(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final boolean A()
    {
        return this.k;
    }

    public final boolean B()
    {
        return this.j;
    }

    public final boolean C()
    {
        return this.l;
    }

    public final boolean D()
    {
        return this.i;
    }

    public final boolean E()
    {
        return this.m;
    }

    public final String F()
    {
        return this.b;
    }

    public final java.util.List a()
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

    public final boolean d()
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
            if ((p5 instanceof com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).f)) {
                                        if (this.g == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).g) {
                                            if (this.h == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).h) {
                                                if (this.i == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).i) {
                                                    if (this.j == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).j) {
                                                        if (this.k == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).k) {
                                                            if (this.l == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).l) {
                                                                if (this.m == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).m) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.n, ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).n)) {
                                                                        if (this.o == ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p5).o) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final java.util.List f()
    {
        return this.n;
    }

    public final boolean g()
    {
        return this.o;
    }

    public final String h()
    {
        return this.b;
    }

    public int hashCode()
    {
        boolean v1_4;
        int v0_4 = (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31);
        boolean v1_3 = this.e;
        boolean v2_0 = 0;
        if (v1_3) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v0_7 = ((v0_4 + v1_4) * 31);
        boolean v1_5 = this.f;
        if (v1_5) {
            v2_0 = v1_5.hashCode();
        }
        boolean v1_6 = this.g;
        boolean v2_1 = 1;
        if (v1_6) {
            v1_6 = 1;
        }
        boolean v1_7 = this.h;
        if (v1_7) {
            v1_7 = 1;
        }
        boolean v1_9 = this.i;
        if (v1_9) {
            v1_9 = 1;
        }
        boolean v1_10 = this.j;
        if (v1_10) {
            v1_10 = 1;
        }
        boolean v1_11 = this.k;
        if (v1_11) {
            v1_11 = 1;
        }
        boolean v1_12 = this.l;
        if (v1_12) {
            v1_12 = 1;
        }
        boolean v1_14 = this.m;
        if (v1_14) {
            v1_14 = 1;
        }
        int v0_26 = (((((((((((((((((v0_7 + v2_0) * 31) + v1_6) * 31) + v1_7) * 31) + v1_9) * 31) + v1_10) * 31) + v1_11) * 31) + v1_12) * 31) + v1_14) * 31) + this.n.hashCode());
        boolean v1_17 = this.o;
        if (!v1_17) {
            v2_1 = v1_17;
        }
        return ((v0_26 * 31) + v2_1);
    }

    public final String i()
    {
        return this.c;
    }

    public final String j()
    {
        return this.d;
    }

    public final Integer k()
    {
        return this.e;
    }

    public final String l()
    {
        return this.f;
    }

    public final boolean m()
    {
        return this.g;
    }

    public final boolean n()
    {
        return this.h;
    }

    public final boolean o()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState p(java.util.List p18, String p19, String p20, String p21, Integer p22, String p23, boolean p24, boolean p25, boolean p26, boolean p27, boolean p28, boolean p29, boolean p30, java.util.List p31, boolean p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "groups");
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState(p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32);
    }

    public final String r()
    {
        return this.d;
    }

    public final java.util.List s()
    {
        return this.n;
    }

    public final boolean t()
    {
        return this.o;
    }

    public String toString()
    {
        String v1_0 = this.a;
        String v2 = this.b;
        String v3 = this.c;
        String v4 = this.d;
        Integer v5 = this.e;
        String v6 = this.f;
        boolean v7 = this.g;
        boolean v8 = this.h;
        boolean v9 = this.i;
        boolean v10 = this.j;
        boolean v11 = this.k;
        boolean v12 = this.l;
        boolean v13 = this.m;
        java.util.List v14 = this.n;
        String v15_0 = this.o;
        String v0_2 = new StringBuilder();
        boolean v16 = v15_0;
        v0_2.append("MaterialEditUiState(messages=");
        v0_2.append(v1_0);
        v0_2.append(", title=");
        v0_2.append(v2);
        v0_2.append(", keywords=");
        v0_2.append(v3);
        v0_2.append(", groupName=");
        v0_2.append(v4);
        v0_2.append(", selectedGroupId=");
        v0_2.append(v5);
        v0_2.append(", phraseryId=");
        v0_2.append(v6);
        v0_2.append(", loadingDetails=");
        v0_2.append(v7);
        v0_2.append(", saving=");
        v0_2.append(v8);
        v0_2.append(", showTypeSheet=");
        v0_2.append(v9);
        v0_2.append(", showGroupSheet=");
        v0_2.append(v10);
        v0_2.append(", showCreateSheet=");
        v0_2.append(v11);
        v0_2.append(", showTextSheet=");
        v0_2.append(v12);
        v0_2.append(", showVoiceSheet=");
        v0_2.append(v13);
        v0_2.append(", groups=");
        v0_2.append(v14);
        v0_2.append(", groupsLoadFailed=");
        v0_2.append(v16);
        v0_2.append(")");
        return v0_2.toString();
    }

    public final String u()
    {
        return this.c;
    }

    public final boolean v()
    {
        return this.g;
    }

    public final java.util.List w()
    {
        return this.a;
    }

    public final String x()
    {
        return this.f;
    }

    public final boolean y()
    {
        return this.h;
    }

    public final Integer z()
    {
        return this.e;
    }
}
