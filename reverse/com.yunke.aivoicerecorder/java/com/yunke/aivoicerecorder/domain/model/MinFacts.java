package com.yunke.aivoicerecorder.domain.model;
public final class MinFacts {
    public final String a;
    public final String b;
    public final java.util.List c;
    public final java.util.List d;
    public final java.util.List e;
    public final java.util.List f;
    public final java.util.List g;
    public final java.util.List h;
    public final String i;
    public final java.util.List j;
    public final java.util.List k;
    public final java.util.List l;
    public final String m;

    public MinFacts(String p2, String p3, java.util.List p4, java.util.List p5, java.util.List p6, java.util.List p7, java.util.List p8, java.util.List p9, String p10, java.util.List p11, java.util.List p12, java.util.List p13, String p14)
    {
        z4.j.f("discuss", p4);
        z4.j.f("agreed", p5);
        z4.j.f("did", p6);
        z4.j.f("findings", p7);
        z4.j.f("topics", p8);
        z4.j.f("learn", p9);
        z4.j.f("quotes", p11);
        z4.j.f("clarify", p12);
        z4.j.f("kws", p13);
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

    public synthetic MinFacts(String p16, String p17, java.util.List p18, java.util.List p19, java.util.List p20, java.util.List p21, java.util.List p22, java.util.List p23, String p24, java.util.List p25, java.util.List p26, java.util.List p27, String p28, int p29, kotlin.jvm.internal.DefaultConstructorMarker p30)
    {
        String v1_1;
        if ((p29 & 1) == 0) {
            v1_1 = p16;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p29 & 2) == 0) {
            v3_1 = p17;
        } else {
            v3_1 = 0;
        }
        java.util.List v4_1;
        java.util.List v5 = l4.u.d;
        if ((p29 & 4) == 0) {
            v4_1 = p18;
        } else {
            v4_1 = v5;
        }
        java.util.List v6_1;
        if ((p29 & 8) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = v5;
        }
        java.util.List v7_1;
        if ((p29 & 16) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = v5;
        }
        java.util.List v8_1;
        if ((p29 & 32) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = v5;
        }
        java.util.List v9_1;
        if ((p29 & 64) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = v5;
        }
        java.util.List v10_1;
        if ((p29 & 128) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = v5;
        }
        String v11_1;
        if ((p29 & 256) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = 0;
        }
        java.util.List v12_1;
        if ((p29 & 512) == 0) {
            v12_1 = p25;
        } else {
            v12_1 = v5;
        }
        java.util.List v13_1;
        if ((p29 & 1024) == 0) {
            v13_1 = p26;
        } else {
            v13_1 = v5;
        }
        if ((p29 & 2048) == 0) {
            v5 = p27;
        }
        String v29_1;
        if ((p29 & 4096) == 0) {
            v29_1 = p28;
        } else {
            v29_1 = 0;
        }
        this(v1_1, v3_1, v4_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v5, v29_1);
        return;
    }

    public final String a()
    {
        if (!this.d.isEmpty()) {
            return R.Z.n(l4.m.V(this.d, "。", 0, 0, 0, 62), "。");
        } else {
            return "";
        }
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.MinFacts)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).e)) {
                                    if (z4.j.a(this.f, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).f)) {
                                        if (z4.j.a(this.g, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).g)) {
                                            if (z4.j.a(this.h, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).h)) {
                                                if (z4.j.a(this.i, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).i)) {
                                                    if (z4.j.a(this.j, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).j)) {
                                                        if (z4.j.a(this.k, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).k)) {
                                                            if (z4.j.a(this.l, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).l)) {
                                                                if (z4.j.a(this.m, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p5).m)) {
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

    public final int hashCode()
    {
        int v1_11;
        int v0 = 0;
        int v1_0 = this.a;
        if (v1_0 != 0) {
            v1_11 = v1_0.hashCode();
        } else {
            v1_11 = 0;
        }
        java.util.List v3_0;
        int v1_16 = (v1_11 * 31);
        java.util.List v3_12 = this.b;
        if (v3_12 != null) {
            v3_0 = v3_12.hashCode();
        } else {
            v3_0 = 0;
        }
        java.util.List v3_8;
        int v1_8 = R.Z.e(this.h, R.Z.e(this.g, R.Z.e(this.f, R.Z.e(this.e, R.Z.e(this.d, R.Z.e(this.c, ((v1_16 + v3_0) * 31), 31), 31), 31), 31), 31), 31);
        java.util.List v3_7 = this.i;
        if (v3_7 != null) {
            v3_8 = v3_7.hashCode();
        } else {
            v3_8 = 0;
        }
        int v1_14 = R.Z.e(this.l, R.Z.e(this.k, R.Z.e(this.j, ((v1_8 + v3_8) * 31), 31), 31), 31);
        String v4_1 = this.m;
        if (v4_1 != null) {
            v0 = v4_1.hashCode();
        }
        return (v1_14 + v0);
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("MinFacts(who=", this.a, ", leadStd=", this.b, ", discuss=");
        v0_1.append(this.c);
        v0_1.append(", agreed=");
        v0_1.append(this.d);
        v0_1.append(", did=");
        v0_1.append(this.e);
        v0_1.append(", findings=");
        v0_1.append(this.f);
        v0_1.append(", topics=");
        v0_1.append(this.g);
        v0_1.append(", learn=");
        v0_1.append(this.h);
        v0_1.append(", methods=");
        v0_1.append(this.i);
        v0_1.append(", quotes=");
        v0_1.append(this.j);
        v0_1.append(", clarify=");
        v0_1.append(this.k);
        v0_1.append(", kws=");
        v0_1.append(this.l);
        v0_1.append(", concLine=");
        return R.Z.r(v0_1, this.m, ")");
    }
}
