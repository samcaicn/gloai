package com.yunke.helper.ui.function;
public final class AddTabSetting {
    public static final int m;
    private final String a;
    private final String b;
    private final String c;
    private final boolean d;
    private final String e;
    private final boolean f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final Boolean k;
    private final String l;

    static AddTabSetting()
    {
        return;
    }

    public AddTabSetting(String p2, String p3, String p4, boolean p5, String p6, boolean p7, String p8, String p9, String p10, String p11, Boolean p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "commentMessage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "remarkText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "regionalText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "startIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "count");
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

    public synthetic AddTabSetting(String p16, String p17, String p18, boolean p19, String p20, boolean p21, String p22, String p23, String p24, String p25, Boolean p26, String p27, int p28, kotlin.jvm.internal.DefaultConstructorMarker p29)
    {
        Boolean v13;
        if ((p28 & 1024) == 0) {
            v13 = p26;
        } else {
            v13 = Boolean.FALSE;
        }
        String v14;
        if ((p28 & 2048) == 0) {
            v14 = p27;
        } else {
            v14 = "";
        }
        this(p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, v13, v14);
        return;
    }

    public static synthetic com.yunke.helper.ui.function.AddTabSetting n(com.yunke.helper.ui.function.AddTabSetting p0, String p1, String p2, String p3, boolean p4, String p5, boolean p6, String p7, String p8, String p9, String p10, Boolean p11, String p12, int p13, Object p14)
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

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.j;
    }

    public final Boolean c()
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
            if ((p5 instanceof com.yunke.helper.ui.function.AddTabSetting)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.function.AddTabSetting) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.function.AddTabSetting) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.function.AddTabSetting) p5).c)) {
                            if (this.d == ((com.yunke.helper.ui.function.AddTabSetting) p5).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.function.AddTabSetting) p5).e)) {
                                    if (this.f == ((com.yunke.helper.ui.function.AddTabSetting) p5).f) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.function.AddTabSetting) p5).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.function.AddTabSetting) p5).h)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.ui.function.AddTabSetting) p5).i)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.ui.function.AddTabSetting) p5).j)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.ui.function.AddTabSetting) p5).k)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.l, ((com.yunke.helper.ui.function.AddTabSetting) p5).l)) {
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

    public final boolean g()
    {
        return this.d;
    }

    public final String h()
    {
        return this.e;
    }

    public int hashCode()
    {
        int v0_1 = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode());
        String v1_1 = this.d;
        int v2_0 = 1;
        if (v1_1 != null) {
            v1_1 = 1;
        }
        int v0_6 = ((((v0_1 * 31) + v1_1) * 31) + this.e.hashCode());
        String v1_4 = this.f;
        if (v1_4 == null) {
            v2_0 = v1_4;
        }
        String v1_15;
        int v0_18 = (((((((((((v0_6 * 31) + v2_0) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31);
        String v1_14 = this.k;
        int v2_1 = 0;
        if (v1_14 != null) {
            v1_15 = v1_14.hashCode();
        } else {
            v1_15 = 0;
        }
        int v0_20 = ((v0_18 + v1_15) * 31);
        String v1_16 = this.l;
        if (v1_16 != null) {
            v2_1 = v1_16.hashCode();
        }
        return (v0_20 + v2_1);
    }

    public final boolean i()
    {
        return this.f;
    }

    public final String j()
    {
        return this.g;
    }

    public final String k()
    {
        return this.h;
    }

    public final String l()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.function.AddTabSetting m(String p15, String p16, String p17, boolean p18, String p19, boolean p20, String p21, String p22, String p23, String p24, Boolean p25, String p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "commentMessage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "remarkText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "regionalText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "startIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "count");
        return new com.yunke.helper.ui.function.AddTabSetting(p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26);
    }

    public final Boolean o()
    {
        return this.k;
    }

    public final String p()
    {
        return this.l;
    }

    public final String q()
    {
        return this.b;
    }

    public final String r()
    {
        return this.j;
    }

    public final String s()
    {
        return this.a;
    }

    public final String t()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        boolean v3 = this.d;
        String v4 = this.e;
        boolean v5 = this.f;
        String v6 = this.g;
        String v7 = this.h;
        String v8 = this.i;
        String v9 = this.j;
        Boolean v10 = this.k;
        String v11 = this.l;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("AddTabSetting(groupName=");
        v12_1.append(v0_0);
        v12_1.append(", commentMessage=");
        v12_1.append(v1);
        v12_1.append(", label=");
        v12_1.append(v2);
        v12_1.append(", remarkSwitch=");
        v12_1.append(v3);
        v12_1.append(", remarkText=");
        v12_1.append(v4);
        v12_1.append(", regionalLeft=");
        v12_1.append(v5);
        v12_1.append(", regionalText=");
        v12_1.append(v6);
        v12_1.append(", startIndex=");
        v12_1.append(v7);
        v12_1.append(", time=");
        v12_1.append(v8);
        v12_1.append(", count=");
        v12_1.append(v9);
        v12_1.append(", addKeyLeft=");
        v12_1.append(v10);
        v12_1.append(", addkeyText=");
        v12_1.append(v11);
        v12_1.append(")");
        return v12_1.toString();
    }

    public final boolean u()
    {
        return this.f;
    }

    public final String v()
    {
        return this.g;
    }

    public final boolean w()
    {
        return this.d;
    }

    public final String x()
    {
        return this.e;
    }

    public final String y()
    {
        return this.h;
    }

    public final String z()
    {
        return this.i;
    }
}
