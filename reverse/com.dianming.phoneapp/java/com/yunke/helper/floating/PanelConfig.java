package com.yunke.helper.floating;
public final class PanelConfig {
    public static final int m;
    private final com.petterp.floatingx.core.layout.FxAnchor a;
    private final boolean b;
    private final boolean c;
    private final boolean d;
    private final Float e;
    private final boolean f;
    private final boolean g;
    private final Float h;
    private final Float i;
    private final Integer j;
    private final boolean k;
    private final boolean l;

    static PanelConfig()
    {
        return;
    }

    public PanelConfig()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public PanelConfig(com.petterp.floatingx.core.layout.FxAnchor p2, boolean p3, boolean p4, boolean p5, Float p6, boolean p7, boolean p8, Float p9, Float p10, Integer p11, boolean p12, boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "initialAnchor");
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

    public synthetic PanelConfig(com.petterp.floatingx.core.layout.FxAnchor p12, boolean p13, boolean p14, boolean p15, Float p16, boolean p17, boolean p18, Float p19, Float p20, Integer p21, boolean p22, boolean p23, int p24, kotlin.jvm.internal.DefaultConstructorMarker p25)
    {
        if ((p24 & 1) != 0) {
            p12 = com.petterp.floatingx.core.layout.FxAnchor.f;
        }
        boolean v2 = 1;
        if ((p24 & 2) != 0) {
            p13 = 1;
        }
        boolean v1_1;
        if ((p24 & 4) == 0) {
            v1_1 = p14;
        } else {
            v1_1 = 1;
        }
        boolean v3_1;
        if ((p24 & 8) == 0) {
            v3_1 = p15;
        } else {
            v3_1 = 1;
        }
        Float v4_1;
        Integer v5 = 0;
        if ((p24 & 16) == 0) {
            v4_1 = p16;
        } else {
            v4_1 = 0;
        }
        boolean v6_1;
        if ((p24 & 32) == 0) {
            v6_1 = p17;
        } else {
            v6_1 = 1;
        }
        if ((p24 & 64) == 0) {
            v2 = p18;
        }
        Float v7_2;
        if ((p24 & 128) == 0) {
            v7_2 = p19;
        } else {
            v7_2 = 0;
        }
        Float v8_1;
        if ((p24 & 256) == 0) {
            v8_1 = p20;
        } else {
            v8_1 = 0;
        }
        if ((p24 & 512) == 0) {
            v5 = p21;
        }
        boolean v9_2;
        if ((p24 & 1024) == 0) {
            v9_2 = p22;
        } else {
            v9_2 = 0;
        }
        if ((p24 & 2048) == 0) {
            p25 = p23;
        } else {
            p25 = 0;
        }
        this(p12, p13, v1_1, v3_1, v4_1, v6_1, v2, v7_2, v8_1, v5, v9_2, p25);
        return;
    }

    public static synthetic com.yunke.helper.floating.PanelConfig n(com.yunke.helper.floating.PanelConfig p0, com.petterp.floatingx.core.layout.FxAnchor p1, boolean p2, boolean p3, boolean p4, Float p5, boolean p6, boolean p7, Float p8, Float p9, Integer p10, boolean p11, boolean p12, int p13, Object p14)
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

    public final com.petterp.floatingx.core.layout.FxAnchor a()
    {
        return this.a;
    }

    public final Integer b()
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
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.floating.PanelConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.floating.PanelConfig) p5).a)) {
                    if (this.b == ((com.yunke.helper.floating.PanelConfig) p5).b) {
                        if (this.c == ((com.yunke.helper.floating.PanelConfig) p5).c) {
                            if (this.d == ((com.yunke.helper.floating.PanelConfig) p5).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.floating.PanelConfig) p5).e)) {
                                    if (this.f == ((com.yunke.helper.floating.PanelConfig) p5).f) {
                                        if (this.g == ((com.yunke.helper.floating.PanelConfig) p5).g) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.floating.PanelConfig) p5).h)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.floating.PanelConfig) p5).i)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.floating.PanelConfig) p5).j)) {
                                                        if (this.k == ((com.yunke.helper.floating.PanelConfig) p5).k) {
                                                            if (this.l == ((com.yunke.helper.floating.PanelConfig) p5).l) {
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

    public final boolean f()
    {
        return this.c;
    }

    public final boolean g()
    {
        return this.d;
    }

    public final Float h()
    {
        return this.e;
    }

    public int hashCode()
    {
        int vtmp1 = this.a.hashCode();
        boolean v1_7 = this.b;
        boolean v2 = 1;
        if (v1_7) {
            v1_7 = 1;
        }
        boolean v1_0 = this.c;
        if (v1_0) {
            v1_0 = 1;
        }
        boolean v1_1 = this.d;
        if (v1_1) {
            v1_1 = 1;
        }
        boolean v1_3;
        int v0_4 = (((((((vtmp1 * 31) + v1_7) * 31) + v1_0) * 31) + v1_1) * 31);
        boolean v1_2 = this.e;
        int v3 = 0;
        if (v1_2) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        boolean v1_4 = this.f;
        if (v1_4) {
            v1_4 = 1;
        }
        boolean v1_5 = this.g;
        if (v1_5) {
            v1_5 = 1;
        }
        boolean v1_8;
        int v0_12 = ((((((v0_4 + v1_3) * 31) + v1_4) * 31) + v1_5) * 31);
        boolean v1_6 = this.h;
        if (v1_6) {
            v1_8 = v1_6.hashCode();
        } else {
            v1_8 = 0;
        }
        boolean v1_10;
        int v0_14 = ((v0_12 + v1_8) * 31);
        boolean v1_9 = this.i;
        if (v1_9) {
            v1_10 = v1_9.hashCode();
        } else {
            v1_10 = 0;
        }
        int v0_16 = ((v0_14 + v1_10) * 31);
        boolean v1_11 = this.j;
        if (v1_11) {
            v3 = v1_11.hashCode();
        }
        boolean v1_12 = this.k;
        if (v1_12) {
            v1_12 = 1;
        }
        boolean v1_13 = this.l;
        if (!v1_13) {
            v2 = v1_13;
        }
        return (((((v0_16 + v3) * 31) + v1_12) * 31) + v2);
    }

    public final boolean i()
    {
        return this.f;
    }

    public final boolean j()
    {
        return this.g;
    }

    public final Float k()
    {
        return this.h;
    }

    public final Float l()
    {
        return this.i;
    }

    public final com.yunke.helper.floating.PanelConfig m(com.petterp.floatingx.core.layout.FxAnchor p15, boolean p16, boolean p17, boolean p18, Float p19, boolean p20, boolean p21, Float p22, Float p23, Integer p24, boolean p25, boolean p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "initialAnchor");
        return new com.yunke.helper.floating.PanelConfig(p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26);
    }

    public final boolean o()
    {
        return this.d;
    }

    public final Float p()
    {
        return this.e;
    }

    public final boolean q()
    {
        return this.b;
    }

    public final boolean r()
    {
        return this.g;
    }

    public final Float s()
    {
        return this.i;
    }

    public final com.petterp.floatingx.core.layout.FxAnchor t()
    {
        return this.a;
    }

    public String toString()
    {
        String v0_0 = this.a;
        boolean v1 = this.b;
        boolean v2 = this.c;
        boolean v3 = this.d;
        Float v4 = this.e;
        boolean v5 = this.f;
        boolean v6 = this.g;
        Float v7 = this.h;
        Float v8 = this.i;
        Integer v9 = this.j;
        boolean v10 = this.k;
        boolean v11 = this.l;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("PanelConfig(initialAnchor=");
        v12_1.append(v0_0);
        v12_1.append(", edgeAdsorb=");
        v12_1.append(v1);
        v12_1.append(", rebound=");
        v12_1.append(v2);
        v12_1.append(", dragEnabled=");
        v12_1.append(v3);
        v12_1.append(", dragHandleHeightDp=");
        v12_1.append(v4);
        v12_1.append(", rememberPosition=");
        v12_1.append(v5);
        v12_1.append(", fadeAnimation=");
        v12_1.append(v6);
        v12_1.append(", widthDp=");
        v12_1.append(v7);
        v12_1.append(", heightDp=");
        v12_1.append(v8);
        v12_1.append(", softInputMode=");
        v12_1.append(v9);
        v12_1.append(", resizePinTop=");
        v12_1.append(v10);
        v12_1.append(", modal=");
        v12_1.append(v11);
        v12_1.append(")");
        return v12_1.toString();
    }

    public final boolean u()
    {
        return this.l;
    }

    public final boolean v()
    {
        return this.c;
    }

    public final boolean w()
    {
        return this.f;
    }

    public final boolean x()
    {
        return this.k;
    }

    public final Integer y()
    {
        return this.j;
    }

    public final Float z()
    {
        return this.h;
    }
}
