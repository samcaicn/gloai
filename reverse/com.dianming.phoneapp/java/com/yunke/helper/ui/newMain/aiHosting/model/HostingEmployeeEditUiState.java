package com.yunke.helper.ui.newMain.aiHosting.model;
public final class HostingEmployeeEditUiState {
    public static final int o;
    private final boolean a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final java.util.List f;
    private final com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final boolean n;

    static HostingEmployeeEditUiState()
    {
        return;
    }

    public HostingEmployeeEditUiState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0);
        return;
    }

    public HostingEmployeeEditUiState(boolean p2, String p3, String p4, String p5, String p6, java.util.List p7, com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel p8, boolean p9, boolean p10, boolean p11, boolean p12, boolean p13, boolean p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "career");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "desc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "files");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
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

    public synthetic HostingEmployeeEditUiState(boolean p16, String p17, String p18, String p19, String p20, java.util.List p21, com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel p22, boolean p23, boolean p24, boolean p25, boolean p26, boolean p27, boolean p28, boolean p29, int p30, kotlin.jvm.internal.DefaultConstructorMarker p31)
    {
        boolean v1_1;
        if ((p30 & 1) == 0) {
            v1_1 = p16;
        } else {
            v1_1 = 0;
        }
        String v3_0;
        String v4 = "";
        if ((p30 & 2) == 0) {
            v3_0 = p17;
        } else {
            v3_0 = "";
        }
        String v5_1;
        if ((p30 & 4) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p30 & 8) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = "";
        }
        if ((p30 & 16) == 0) {
            v4 = p20;
        }
        java.util.List v7_2;
        if ((p30 & 32) == 0) {
            v7_2 = p21;
        } else {
            v7_2 = kotlin.collections.CollectionsKt.emptyList();
        }
        com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel v8_1;
        if ((p30 & 64) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel;
            v8_1(0, 0, 0, 7, 0);
        }
        boolean v9_2;
        boolean v10_1 = 1;
        if ((p30 & 128) == 0) {
            v9_2 = p23;
        } else {
            v9_2 = 1;
        }
        boolean v11_2;
        if ((p30 & 256) == 0) {
            v11_2 = p24;
        } else {
            v11_2 = 1;
        }
        boolean v12_2;
        if ((p30 & 512) == 0) {
            v12_2 = p25;
        } else {
            v12_2 = 1;
        }
        boolean v13_2;
        if ((p30 & 1024) == 0) {
            v13_2 = p26;
        } else {
            v13_2 = 1;
        }
        if ((p30 & 2048) == 0) {
            v10_1 = p27;
        }
        boolean v14_2;
        if ((p30 & 4096) == 0) {
            v14_2 = p28;
        } else {
            v14_2 = 0;
        }
        boolean v30_1;
        if ((p30 & 8192) == 0) {
            v30_1 = p29;
        } else {
            v30_1 = 0;
        }
        this(v1_1, v3_0, v5_1, v6_1, v4, v7_2, v8_1, v9_2, v11_2, v12_2, v13_2, v10_1, v14_2, v30_1);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p14, boolean p15, String p16, String p17, String p18, String p19, java.util.List p20, com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel p21, boolean p22, boolean p23, boolean p24, boolean p25, boolean p26, boolean p27, boolean p28, int p29, Object p30)
    {
        boolean v1_1;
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
        String v3_0;
        if ((p29 & 4) == 0) {
            v3_0 = p17;
        } else {
            v3_0 = p14.c;
        }
        String v4_1;
        if ((p29 & 8) == 0) {
            v4_1 = p18;
        } else {
            v4_1 = p14.d;
        }
        String v5_1;
        if ((p29 & 16) == 0) {
            v5_1 = p19;
        } else {
            v5_1 = p14.e;
        }
        java.util.List v6_1;
        if ((p29 & 32) == 0) {
            v6_1 = p20;
        } else {
            v6_1 = p14.f;
        }
        com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel v7_1;
        if ((p29 & 64) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = p14.g;
        }
        boolean v8_1;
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
        boolean v11_1;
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
        boolean v13_1;
        if ((p29 & 4096) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = p14.m;
        }
        boolean v29_1;
        if ((p29 & 8192) == 0) {
            v29_1 = p28;
        } else {
            v29_1 = p14.n;
        }
        return p14.o(v1_1, v2_1, v3_0, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v29_1);
    }

    public final boolean A()
    {
        return this.i;
    }

    public final boolean B()
    {
        return this.j;
    }

    public final boolean C()
    {
        return this.n;
    }

    public final boolean D()
    {
        return this.k;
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
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState)) {
                if (this.a == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).g)) {
                                            if (this.h == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).h) {
                                                if (this.i == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).i) {
                                                    if (this.j == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).j) {
                                                        if (this.k == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).k) {
                                                            if (this.l == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).l) {
                                                                if (this.m == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).m) {
                                                                    if (this.n == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p5).n) {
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

    public final boolean f()
    {
        return this.n;
    }

    public final String g()
    {
        return this.b;
    }

    public final String h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int v0_0 = this.a;
        boolean v1 = 1;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        int v0_9 = ((((((((((((v0_0 * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode());
        boolean v2_10 = this.h;
        if (v2_10) {
            v2_10 = 1;
        }
        boolean v2_11 = this.i;
        if (v2_11) {
            v2_11 = 1;
        }
        boolean v2_12 = this.j;
        if (v2_12) {
            v2_12 = 1;
        }
        boolean v2_14 = this.k;
        if (v2_14) {
            v2_14 = 1;
        }
        boolean v2_15 = this.l;
        if (v2_15) {
            v2_15 = 1;
        }
        boolean v2_16 = this.m;
        if (v2_16) {
            v2_16 = 1;
        }
        boolean v2_17 = this.n;
        if (!v2_17) {
            v1 = v2_17;
        }
        return ((((((((((((((v0_9 * 31) + v2_10) * 31) + v2_11) * 31) + v2_12) * 31) + v2_14) * 31) + v2_15) * 31) + v2_16) * 31) + v1);
    }

    public final String i()
    {
        return this.d;
    }

    public final String j()
    {
        return this.e;
    }

    public final java.util.List k()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel l()
    {
        return this.g;
    }

    public final boolean m()
    {
        return this.h;
    }

    public final boolean n()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState o(boolean p17, String p18, String p19, String p20, String p21, java.util.List p22, com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel p23, boolean p24, boolean p25, boolean p26, boolean p27, boolean p28, boolean p29, boolean p30)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "career");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "desc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "files");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "model");
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState(p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30);
    }

    public final String q()
    {
        return this.c;
    }

    public final String r()
    {
        return this.e;
    }

    public final boolean s()
    {
        return this.l;
    }

    public final java.util.List t()
    {
        return this.f;
    }

    public String toString()
    {
        boolean v1 = this.a;
        String v2 = this.b;
        String v3 = this.c;
        String v4 = this.d;
        String v5 = this.e;
        java.util.List v6 = this.f;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel v7 = this.g;
        boolean v8 = this.h;
        boolean v9 = this.i;
        boolean v10 = this.j;
        boolean v11 = this.k;
        boolean v12 = this.l;
        boolean v13 = this.m;
        boolean v14 = this.n;
        StringBuilder v15_1 = new StringBuilder();
        v15_1.append("HostingEmployeeEditUiState(loading=");
        v15_1.append(v1);
        v15_1.append(", name=");
        v15_1.append(v2);
        v15_1.append(", career=");
        v15_1.append(v3);
        v15_1.append(", phone=");
        v15_1.append(v4);
        v15_1.append(", desc=");
        v15_1.append(v5);
        v15_1.append(", files=");
        v15_1.append(v6);
        v15_1.append(", model=");
        v15_1.append(v7);
        v15_1.append(", showCareerPhone=");
        v15_1.append(v8);
        v15_1.append(", showDesc=");
        v15_1.append(v9);
        v15_1.append(", showKnowledge=");
        v15_1.append(v10);
        v15_1.append(", showModel=");
        v15_1.append(v11);
        v15_1.append(", editable=");
        v15_1.append(v12);
        v15_1.append(", saving=");
        v15_1.append(v13);
        v15_1.append(", showKnowledgeSheet=");
        v15_1.append(v14);
        v15_1.append(")");
        return v15_1.toString();
    }

    public final boolean u()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel v()
    {
        return this.g;
    }

    public final String w()
    {
        return this.b;
    }

    public final String x()
    {
        return this.d;
    }

    public final boolean y()
    {
        return this.m;
    }

    public final boolean z()
    {
        return this.h;
    }
}
