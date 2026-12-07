package com.yunke.aivoicerecorder.domain.model;
public final class RecordingDetail {
    public final com.yunke.aivoicerecorder.domain.model.Recording a;
    public final com.yunke.aivoicerecorder.domain.model.Summary b;
    public final java.util.List c;
    public final java.util.List d;
    public final java.util.List e;
    public final java.util.List f;
    public final com.yunke.aivoicerecorder.domain.model.CustomerLink g;
    public final com.yunke.aivoicerecorder.domain.model.CallAnalysis h;
    public final com.yunke.aivoicerecorder.domain.model.SceneDoc i;
    public final com.yunke.aivoicerecorder.domain.model.MeetDoc j;
    public final java.util.Map k;
    public final java.util.Map l;
    public final String m;

    public RecordingDetail(com.yunke.aivoicerecorder.domain.model.Recording p2, com.yunke.aivoicerecorder.domain.model.Summary p3, java.util.List p4, java.util.List p5, java.util.List p6, java.util.List p7, com.yunke.aivoicerecorder.domain.model.CustomerLink p8, com.yunke.aivoicerecorder.domain.model.CallAnalysis p9, com.yunke.aivoicerecorder.domain.model.SceneDoc p10, com.yunke.aivoicerecorder.domain.model.MeetDoc p11, java.util.Map p12, java.util.Map p13, String p14)
    {
        z4.j.f("recording", p2);
        z4.j.f("chapters", p4);
        z4.j.f("transcript", p5);
        z4.j.f("marks", p6);
        z4.j.f("todos", p7);
        z4.j.f("todoExtras", p12);
        z4.j.f("photoCaptions", p13);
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

    public synthetic RecordingDetail(com.yunke.aivoicerecorder.domain.model.Recording p15, com.yunke.aivoicerecorder.domain.model.Summary p16, java.util.List p17, java.util.List p18, java.util.List p19, java.util.List p20, com.yunke.aivoicerecorder.domain.model.CustomerLink p21, com.yunke.aivoicerecorder.domain.model.CallAnalysis p22, com.yunke.aivoicerecorder.domain.model.SceneDoc p23, com.yunke.aivoicerecorder.domain.model.MeetDoc p24, java.util.Map p25, java.util.Map p26, String p27, int p28, kotlin.jvm.internal.DefaultConstructorMarker p29)
    {
        com.yunke.aivoicerecorder.domain.model.Summary v1_1;
        if ((p28 & 2) == 0) {
            v1_1 = p16;
        } else {
            v1_1 = 0;
        }
        java.util.List v3_0;
        java.util.List v4 = l4.u.d;
        if ((p28 & 4) == 0) {
            v3_0 = p17;
        } else {
            v3_0 = v4;
        }
        java.util.List v5_1;
        if ((p28 & 8) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = v4;
        }
        java.util.List v6_1;
        if ((p28 & 16) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = v4;
        }
        if ((p28 & 32) == 0) {
            v4 = p20;
        }
        com.yunke.aivoicerecorder.domain.model.CustomerLink v7_2;
        if ((p28 & 64) == 0) {
            v7_2 = p21;
        } else {
            v7_2 = 0;
        }
        com.yunke.aivoicerecorder.domain.model.CallAnalysis v8_1;
        if ((p28 & 128) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = 0;
        }
        com.yunke.aivoicerecorder.domain.model.SceneDoc v9_1;
        if ((p28 & 256) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = 0;
        }
        com.yunke.aivoicerecorder.domain.model.MeetDoc v10_1;
        if ((p28 & 512) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = 0;
        }
        java.util.Map v11_1;
        java.util.Map v12 = l4.v.d;
        if ((p28 & 1024) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = v12;
        }
        if ((p28 & 2048) == 0) {
            v12 = p26;
        }
        if ((p28 & 4096) == 0) {
            p29 = p27;
        } else {
            p29 = 0;
        }
        this(p15, v1_1, v3_0, v5_1, v6_1, v4, v7_2, v8_1, v9_1, v10_1, v11_1, v12, p29);
        return;
    }

    public static com.yunke.aivoicerecorder.domain.model.RecordingDetail a(com.yunke.aivoicerecorder.domain.model.RecordingDetail p17, com.yunke.aivoicerecorder.domain.model.Recording p18, java.util.ArrayList p19, java.util.List p20, java.util.List p21, java.util.ArrayList p22, String p23, int p24)
    {
        com.yunke.aivoicerecorder.domain.model.Recording v4;
        if ((p24 & 1) == 0) {
            v4 = p18;
        } else {
            v4 = p17.a;
        }
        java.util.ArrayList v6;
        com.yunke.aivoicerecorder.domain.model.Summary v5 = p17.b;
        if ((p24 & 4) == 0) {
            v6 = p19;
        } else {
            v6 = p17.c;
        }
        java.util.List v7;
        if ((p24 & 8) == 0) {
            v7 = p20;
        } else {
            v7 = p17.d;
        }
        java.util.List v8;
        if ((p24 & 16) == 0) {
            v8 = p21;
        } else {
            v8 = p17.e;
        }
        java.util.ArrayList v9;
        if ((p24 & 32) == 0) {
            v9 = p22;
        } else {
            v9 = p17.f;
        }
        String v16;
        com.yunke.aivoicerecorder.domain.model.CustomerLink v10 = p17.g;
        com.yunke.aivoicerecorder.domain.model.CallAnalysis v11 = p17.h;
        com.yunke.aivoicerecorder.domain.model.SceneDoc v12 = p17.i;
        com.yunke.aivoicerecorder.domain.model.MeetDoc v13 = p17.j;
        java.util.Map v14 = p17.k;
        java.util.Map v15 = p17.l;
        if ((p24 & 4096) == 0) {
            v16 = p23;
        } else {
            v16 = p17.m;
        }
        p17.getClass();
        z4.j.f("recording", v4);
        z4.j.f("chapters", v6);
        z4.j.f("transcript", v7);
        z4.j.f("marks", v8);
        z4.j.f("todos", v9);
        z4.j.f("todoExtras", v14);
        z4.j.f("photoCaptions", v15);
        return new com.yunke.aivoicerecorder.domain.model.RecordingDetail(v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16);
    }

    public final java.util.List b()
    {
        return this.d;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.RecordingDetail)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).e)) {
                                    if (z4.j.a(this.f, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).f)) {
                                        if (z4.j.a(this.g, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).g)) {
                                            if (z4.j.a(this.h, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).h)) {
                                                if (z4.j.a(this.i, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).i)) {
                                                    if (z4.j.a(this.j, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).j)) {
                                                        if (z4.j.a(this.k, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).k)) {
                                                            if (z4.j.a(this.l, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).l)) {
                                                                if (z4.j.a(this.m, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p5).m)) {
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
        int v3_0;
        int v0_12 = (this.a.hashCode() * 31);
        int v2 = 0;
        int v3_17 = this.b;
        if (v3_17 != 0) {
            v3_0 = v3_17.hashCode();
        } else {
            v3_0 = 0;
        }
        int v3_6;
        int v0_7 = R.Z.e(this.f, R.Z.e(this.e, R.Z.e(this.d, R.Z.e(this.c, ((v0_12 + v3_0) * 31), 31), 31), 31), 31);
        int v3_5 = this.g;
        if (v3_5 != 0) {
            v3_6 = v3_5.hashCode();
        } else {
            v3_6 = 0;
        }
        int v3_8;
        int v0_9 = ((v0_7 + v3_6) * 31);
        int v3_7 = this.h;
        if (v3_7 != 0) {
            v3_8 = v3_7.hashCode();
        } else {
            v3_8 = 0;
        }
        int v3_10;
        int v0_11 = ((v0_9 + v3_8) * 31);
        int v3_9 = this.i;
        if (v3_9 != 0) {
            v3_10 = v3_9.hashCode();
        } else {
            v3_10 = 0;
        }
        int v3_12;
        int v0_14 = ((v0_11 + v3_10) * 31);
        int v3_11 = this.j;
        if (v3_11 != 0) {
            v3_12 = v3_11.hashCode();
        } else {
            v3_12 = 0;
        }
        int v0_20 = ((this.l.hashCode() + ((this.k.hashCode() + ((v0_14 + v3_12) * 31)) * 31)) * 31);
        String v4_1 = this.m;
        if (v4_1 != null) {
            v2 = v4_1.hashCode();
        }
        return (v0_20 + v2);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("RecordingDetail(recording=");
        v0_1.append(this.a);
        v0_1.append(", summary=");
        v0_1.append(this.b);
        v0_1.append(", chapters=");
        v0_1.append(this.c);
        v0_1.append(", transcript=");
        v0_1.append(this.d);
        v0_1.append(", marks=");
        v0_1.append(this.e);
        v0_1.append(", todos=");
        v0_1.append(this.f);
        v0_1.append(", customerLink=");
        v0_1.append(this.g);
        v0_1.append(", callAnalysis=");
        v0_1.append(this.h);
        v0_1.append(", sceneDoc=");
        v0_1.append(this.i);
        v0_1.append(", meetDoc=");
        v0_1.append(this.j);
        v0_1.append(", todoExtras=");
        v0_1.append(this.k);
        v0_1.append(", photoCaptions=");
        v0_1.append(this.l);
        v0_1.append(", summaryHtmlUrl=");
        return R.Z.r(v0_1, this.m, ")");
    }
}
