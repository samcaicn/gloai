package com.yunke.helper.ui.function;
public final class GroupGeneralTabSetting {
    public static final int l = 8;
    private String a;
    private String b;
    private boolean c;
    private String d;
    private final String e;
    private String f;
    private java.util.Map g;
    private String h;
    private String i;
    private boolean j;
    private java.util.List k;

    static GroupGeneralTabSetting()
    {
        return;
    }

    public GroupGeneralTabSetting()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        return;
    }

    public GroupGeneralTabSetting(String p2, String p3, boolean p4, String p5, String p6, String p7, java.util.Map p8, String p9, String p10, boolean p11, java.util.List p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "commentMessage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "startIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "labelType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "labelMap");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "labelName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "count");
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
        return;
    }

    public synthetic GroupGeneralTabSetting(String p2, String p3, boolean p4, String p5, String p6, String p7, java.util.Map p8, String p9, String p10, boolean p11, java.util.List p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p2 = "";
        }
        if ((p13 & 2) != 0) {
            p3 = "";
        }
        if ((p13 & 4) != 0) {
            p4 = 0;
        }
        if ((p13 & 8) != 0) {
            p5 = "0";
        }
        if ((p13 & 16) != 0) {
            p6 = "5";
        }
        if ((p13 & 32) != 0) {
            p7 = "";
        }
        if ((p13 & 64) != 0) {
            p8 = new java.util.LinkedHashMap();
        }
        if ((p13 & 128) != 0) {
            p9 = "";
        }
        if ((p13 & 256) != 0) {
            p10 = "";
        }
        if ((p13 & 512) != 0) {
            p11 = 1;
        }
        if ((p13 & 1024) != 0) {
            p12 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.helper.ui.function.GroupGeneralTabSetting m(com.yunke.helper.ui.function.GroupGeneralTabSetting p0, String p1, String p2, boolean p3, String p4, String p5, String p6, java.util.Map p7, String p8, String p9, boolean p10, java.util.List p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.h;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.i;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.j;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.k;
        }
        return p0.l(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final void A(boolean p1)
    {
        this.c = p1;
        return;
    }

    public final void B(boolean p1)
    {
        this.j = p1;
        return;
    }

    public final void C(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void D(java.util.Map p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.g = p2;
        return;
    }

    public final void E(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.h = p2;
        return;
    }

    public final void F(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final void G(java.util.List p1)
    {
        this.k = p1;
        return;
    }

    public final void H(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }

    public final String a()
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

    public final String d()
    {
        return this.b;
    }

    public final boolean e()
    {
        return this.c;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.function.GroupGeneralTabSetting)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.function.GroupGeneralTabSetting) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.function.GroupGeneralTabSetting) p5).b)) {
                        if (this.c == ((com.yunke.helper.ui.function.GroupGeneralTabSetting) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.function.GroupGeneralTabSetting) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.function.GroupGeneralTabSetting) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.function.GroupGeneralTabSetting) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.function.GroupGeneralTabSetting) p5).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.function.GroupGeneralTabSetting) p5).h)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.ui.function.GroupGeneralTabSetting) p5).i)) {
                                                    if (this.j == ((com.yunke.helper.ui.function.GroupGeneralTabSetting) p5).j) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.ui.function.GroupGeneralTabSetting) p5).k)) {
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
            return 1;
        }
    }

    public final String f()
    {
        return this.d;
    }

    public final String g()
    {
        return this.e;
    }

    public final String h()
    {
        return this.f;
    }

    public int hashCode()
    {
        int v0_20 = ((this.a.hashCode() * 31) + this.b.hashCode());
        int v1_0 = this.c;
        boolean v2 = 1;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        int v0_15 = ((((((((((((((v0_20 * 31) + v1_0) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode());
        int v1_14 = this.j;
        if (v1_14 == 0) {
            v2 = v1_14;
        }
        int v1_16;
        int v0_18 = (((v0_15 * 31) + v2) * 31);
        int v1_15 = this.k;
        if (v1_15 != 0) {
            v1_16 = v1_15.hashCode();
        } else {
            v1_16 = 0;
        }
        return (v0_18 + v1_16);
    }

    public final java.util.Map i()
    {
        return this.g;
    }

    public final String j()
    {
        return this.h;
    }

    public final String k()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.function.GroupGeneralTabSetting l(String p14, String p15, boolean p16, String p17, String p18, String p19, java.util.Map p20, String p21, String p22, boolean p23, java.util.List p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "commentMessage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "startIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "labelType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "labelMap");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "labelName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "count");
        return new com.yunke.helper.ui.function.GroupGeneralTabSetting(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24);
    }

    public final String n()
    {
        return this.b;
    }

    public final String o()
    {
        return this.i;
    }

    public final boolean p()
    {
        return this.c;
    }

    public final boolean q()
    {
        return this.j;
    }

    public final String r()
    {
        return this.a;
    }

    public final java.util.Map s()
    {
        return this.g;
    }

    public final String t()
    {
        return this.h;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        boolean v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        String v5 = this.f;
        java.util.Map v6 = this.g;
        String v7 = this.h;
        String v8 = this.i;
        boolean v9 = this.j;
        java.util.List v10 = this.k;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("GroupGeneralTabSetting(key=");
        v11_1.append(v0_0);
        v11_1.append(", commentMessage=");
        v11_1.append(v1);
        v11_1.append(", first=");
        v11_1.append(v2);
        v11_1.append(", startIndex=");
        v11_1.append(v3);
        v11_1.append(", time=");
        v11_1.append(v4);
        v11_1.append(", labelType=");
        v11_1.append(v5);
        v11_1.append(", labelMap=");
        v11_1.append(v6);
        v11_1.append(", labelName=");
        v11_1.append(v7);
        v11_1.append(", count=");
        v11_1.append(v8);
        v11_1.append(", firstModel=");
        v11_1.append(v9);
        v11_1.append(", sendList=");
        v11_1.append(v10);
        v11_1.append(")");
        return v11_1.toString();
    }

    public final String u()
    {
        return this.f;
    }

    public final java.util.List v()
    {
        return this.k;
    }

    public final String w()
    {
        return this.d;
    }

    public final String x()
    {
        return this.e;
    }

    public final void y(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void z(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.i = p2;
        return;
    }
}
