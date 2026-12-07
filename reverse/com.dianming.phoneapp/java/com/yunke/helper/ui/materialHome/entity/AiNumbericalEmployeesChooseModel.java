package com.yunke.helper.ui.materialHome.entity;
public final class AiNumbericalEmployeesChooseModel implements java.io.Serializable {
    public static final int m = 8;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;

    static AiNumbericalEmployeesChooseModel()
    {
        return;
    }

    public AiNumbericalEmployeesChooseModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public AiNumbericalEmployeesChooseModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "occupation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "contactWay");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "setDescription");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "knowledge");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "largeModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "largeModelPoints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "largeModelPointsRmb");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "workTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "hostingFunction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "openMoreHosting");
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

    public synthetic AiNumbericalEmployeesChooseModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p2 = "";
        }
        if ((p14 & 2) != 0) {
            p3 = "";
        }
        if ((p14 & 4) != 0) {
            p4 = "";
        }
        if ((p14 & 8) != 0) {
            p5 = "";
        }
        if ((p14 & 16) != 0) {
            p6 = "";
        }
        if ((p14 & 32) != 0) {
            p7 = "";
        }
        if ((p14 & 64) != 0) {
            p8 = "";
        }
        if ((p14 & 128) != 0) {
            p9 = "";
        }
        if ((p14 & 256) != 0) {
            p10 = "";
        }
        if ((p14 & 512) != 0) {
            p11 = "";
        }
        if ((p14 & 1024) != 0) {
            p12 = "";
        }
        String v14_2;
        if ((p14 & 2048) == 0) {
            v14_2 = p13;
        } else {
            v14_2 = "";
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, v14_2);
        return;
    }

    public static synthetic com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel t(com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, int p13, Object p14)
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
        return p0.q(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final String A()
    {
        return this.h;
    }

    public final String B()
    {
        return this.i;
    }

    public final String C()
    {
        return this.b;
    }

    public final String D()
    {
        return this.c;
    }

    public final String E()
    {
        return this.l;
    }

    public final String F()
    {
        return this.e;
    }

    public final String G()
    {
        return this.j;
    }

    public final void H(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }

    public final void I(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.k = p2;
        return;
    }

    public final void J(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void K(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final void L(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.g = p2;
        return;
    }

    public final void M(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.h = p2;
        return;
    }

    public final void N(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.i = p2;
        return;
    }

    public final void O(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void P(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public final void Q(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.l = p2;
        return;
    }

    public final void R(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }

    public final void S(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.j = p2;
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

    public final String e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel) p5).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel) p5).h)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel) p5).i)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel) p5).j)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel) p5).k)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.l, ((com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel) p5).l)) {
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

    public final String h()
    {
        return this.d;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode());
    }

    public final String i()
    {
        return this.e;
    }

    public final String j()
    {
        return this.f;
    }

    public final String m()
    {
        return this.g;
    }

    public final String n()
    {
        return this.h;
    }

    public final String o()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel q(String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "occupation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "contactWay");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "setDescription");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "knowledge");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "largeModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "largeModelPoints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "largeModelPointsRmb");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "workTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "hostingFunction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "openMoreHosting");
        return new com.yunke.helper.ui.materialHome.entity.AiNumbericalEmployeesChooseModel(p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26);
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        String v5 = this.f;
        String v6 = this.g;
        String v7 = this.h;
        String v8 = this.i;
        String v9 = this.j;
        String v10 = this.k;
        String v11 = this.l;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("AiNumbericalEmployeesChooseModel(id=");
        v12_1.append(v0_0);
        v12_1.append(", name=");
        v12_1.append(v1);
        v12_1.append(", occupation=");
        v12_1.append(v2);
        v12_1.append(", contactWay=");
        v12_1.append(v3);
        v12_1.append(", setDescription=");
        v12_1.append(v4);
        v12_1.append(", knowledge=");
        v12_1.append(v5);
        v12_1.append(", largeModel=");
        v12_1.append(v6);
        v12_1.append(", largeModelPoints=");
        v12_1.append(v7);
        v12_1.append(", largeModelPointsRmb=");
        v12_1.append(v8);
        v12_1.append(", workTime=");
        v12_1.append(v9);
        v12_1.append(", hostingFunction=");
        v12_1.append(v10);
        v12_1.append(", openMoreHosting=");
        v12_1.append(v11);
        v12_1.append(")");
        return v12_1.toString();
    }

    public final String u()
    {
        return this.d;
    }

    public final String v()
    {
        return this.k;
    }

    public final String x()
    {
        return this.a;
    }

    public final String y()
    {
        return this.f;
    }

    public final String z()
    {
        return this.g;
    }
}
