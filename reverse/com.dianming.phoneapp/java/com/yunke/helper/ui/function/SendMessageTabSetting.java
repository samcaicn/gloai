package com.yunke.helper.ui.function;
public final class SendMessageTabSetting {
    public static final int n = 8;
    private final String a;
    private final String b;
    private java.util.Map c;
    private java.util.Map d;
    private boolean e;
    private String f;
    private final String g;
    private final boolean h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private java.util.List m;

    static SendMessageTabSetting()
    {
        return;
    }

    public SendMessageTabSetting()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8191, 0);
        return;
    }

    public SendMessageTabSetting(String p2, String p3, java.util.Map p4, java.util.Map p5, boolean p6, String p7, String p8, boolean p9, String p10, String p11, String p12, String p13, java.util.List p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "startIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "batchCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "batchQuantity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "sendingRangeLeft");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "sendingRangeRight");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "sendList");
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

    public synthetic SendMessageTabSetting(String p14, String p15, java.util.Map p16, java.util.Map p17, boolean p18, String p19, String p20, boolean p21, String p22, String p23, String p24, String p25, java.util.List p26, int p27, kotlin.jvm.internal.DefaultConstructorMarker p28)
    {
        String v2 = "";
        if ((p27 & 1) != 0) {
            p14 = "";
        }
        String v1_2;
        if ((p27 & 2) == 0) {
            v1_2 = p15;
        } else {
            v1_2 = "";
        }
        java.util.Map v3_0;
        if ((p27 & 4) == 0) {
            v3_0 = p16;
        } else {
            v3_0 = new java.util.LinkedHashMap();
        }
        java.util.Map v4_1;
        if ((p27 & 8) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = new java.util.LinkedHashMap();
        }
        boolean v5_1;
        if ((p27 & 16) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p27 & 32) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = "0";
        }
        String v7_1;
        if ((p27 & 64) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = "5";
        }
        boolean v8_1;
        if ((p27 & 128) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = 1;
        }
        String v9_1;
        if ((p27 & 256) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = "200";
        }
        String v10_1;
        if ((p27 & 512) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = "15";
        }
        String v11_1;
        if ((p27 & 1024) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = "";
        }
        if ((p27 & 2048) == 0) {
            v2 = p25;
        }
        java.util.List v27_1;
        if ((p27 & 4096) == 0) {
            v27_1 = p26;
        } else {
            v27_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p14, v1_2, v3_0, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v2, v27_1);
        return;
    }

    public static synthetic com.yunke.helper.ui.function.SendMessageTabSetting o(com.yunke.helper.ui.function.SendMessageTabSetting p12, String p13, String p14, java.util.Map p15, java.util.Map p16, boolean p17, String p18, String p19, boolean p20, String p21, String p22, String p23, String p24, java.util.List p25, int p26, Object p27)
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
        java.util.Map v2_0;
        if ((p26 & 4) == 0) {
            v2_0 = p15;
        } else {
            v2_0 = p12.c;
        }
        java.util.Map v3_1;
        if ((p26 & 8) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = p12.d;
        }
        boolean v4_1;
        if ((p26 & 16) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = p12.e;
        }
        String v5_1;
        if ((p26 & 32) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = p12.f;
        }
        String v6_1;
        if ((p26 & 64) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = p12.g;
        }
        boolean v7_1;
        if ((p26 & 128) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = p12.h;
        }
        String v8_1;
        if ((p26 & 256) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = p12.i;
        }
        String v9_1;
        if ((p26 & 512) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = p12.j;
        }
        String v10_1;
        if ((p26 & 1024) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = p12.k;
        }
        String v11_1;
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
        return this.f;
    }

    public final String B()
    {
        return this.g;
    }

    public final void C(boolean p1)
    {
        this.e = p1;
        return;
    }

    public final void D(java.util.Map p1)
    {
        this.c = p1;
        return;
    }

    public final void E(java.util.Map p1)
    {
        this.d = p1;
        return;
    }

    public final void F(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.m = p2;
        return;
    }

    public final void G(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.j;
    }

    public final String c()
    {
        return this.k;
    }

    public final String d()
    {
        return this.l;
    }

    public final java.util.List e()
    {
        return this.m;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.function.SendMessageTabSetting)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).d)) {
                                if (this.e == ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).e) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).g)) {
                                            if (this.h == ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).h) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).i)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).j)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).k)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.l, ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).l)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.m, ((com.yunke.helper.ui.function.SendMessageTabSetting) p5).m)) {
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

    public final java.util.Map g()
    {
        return this.c;
    }

    public final java.util.Map h()
    {
        return this.d;
    }

    public int hashCode()
    {
        int v0_11;
        int v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_11 = v0_0.hashCode();
        } else {
            v0_11 = 0;
        }
        boolean v2_0;
        int v0_20 = (v0_11 * 31);
        boolean v2_5 = this.b;
        if (v2_5) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        boolean v2_2;
        int v0_2 = ((v0_20 + v2_0) * 31);
        boolean v2_1 = this.c;
        if (v2_1) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        boolean v2_3 = this.d;
        if (v2_3) {
            v1_0 = v2_3.hashCode();
        }
        int v1_1 = this.e;
        boolean v2_4 = 1;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        int v0_12 = (((((((v0_4 + v1_0) * 31) + v1_1) * 31) + this.f.hashCode()) * 31) + this.g.hashCode());
        int v1_6 = this.h;
        if (v1_6 == 0) {
            v2_4 = v1_6;
        }
        return ((((((((((((v0_12 * 31) + v2_4) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + this.m.hashCode());
    }

    public final boolean i()
    {
        return this.e;
    }

    public final String j()
    {
        return this.f;
    }

    public final String k()
    {
        return this.g;
    }

    public final boolean l()
    {
        return this.h;
    }

    public final String m()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.function.SendMessageTabSetting n(String p16, String p17, java.util.Map p18, java.util.Map p19, boolean p20, String p21, String p22, boolean p23, String p24, String p25, String p26, String p27, java.util.List p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "startIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "batchCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "batchQuantity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "sendingRangeLeft");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "sendingRangeRight");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "sendList");
        return new com.yunke.helper.ui.function.SendMessageTabSetting(p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28);
    }

    public final String p()
    {
        return this.i;
    }

    public final String q()
    {
        return this.j;
    }

    public final String r()
    {
        return this.a;
    }

    public final boolean s()
    {
        return this.e;
    }

    public final java.util.Map t()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        java.util.Map v2 = this.c;
        java.util.Map v3 = this.d;
        boolean v4 = this.e;
        String v5 = this.f;
        String v6 = this.g;
        boolean v7 = this.h;
        String v8 = this.i;
        String v9 = this.j;
        String v10 = this.k;
        String v11 = this.l;
        java.util.List v12 = this.m;
        StringBuilder v13_1 = new StringBuilder();
        v13_1.append("SendMessageTabSetting(commentMessage=");
        v13_1.append(v0_0);
        v13_1.append(", labelType=");
        v13_1.append(v1);
        v13_1.append(", labelMap=");
        v13_1.append(v2);
        v13_1.append(", materialEntity=");
        v13_1.append(v3);
        v13_1.append(", first=");
        v13_1.append(v4);
        v13_1.append(", startIndex=");
        v13_1.append(v5);
        v13_1.append(", time=");
        v13_1.append(v6);
        v13_1.append(", sendFlag=");
        v13_1.append(v7);
        v13_1.append(", batchCount=");
        v13_1.append(v8);
        v13_1.append(", batchQuantity=");
        v13_1.append(v9);
        v13_1.append(", sendingRangeLeft=");
        v13_1.append(v10);
        v13_1.append(", sendingRangeRight=");
        v13_1.append(v11);
        v13_1.append(", sendList=");
        v13_1.append(v12);
        v13_1.append(")");
        return v13_1.toString();
    }

    public final String u()
    {
        return this.b;
    }

    public final java.util.Map v()
    {
        return this.d;
    }

    public final boolean w()
    {
        return this.h;
    }

    public final java.util.List x()
    {
        return this.m;
    }

    public final String y()
    {
        return this.k;
    }

    public final String z()
    {
        return this.l;
    }
}
