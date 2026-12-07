package com.yunke.aivoicerecorder.domain.model;
public final class Recording {
    public final String A;
    public final java.util.List B;
    public final String a;
    public final String b;
    public final y3.t c;
    public final y3.u d;
    public final long e;
    public final long f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final y3.q m;
    public final String n;
    public final Integer o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final boolean w;
    public final String x;
    public final String y;
    public final Integer z;

    public Recording(String p3, String p4, y3.t p5, y3.u p6, long p7, long p9, String p11, String p12, String p13, String p14, String p15, String p16, y3.q p17, String p18, Integer p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, boolean p27, String p28, String p29, Integer p30, String p31, java.util.List p32)
    {
        z4.j.f("id", p3);
        z4.j.f("title", p4);
        z4.j.f("source", p5);
        z4.j.f("status", p6);
        z4.j.f("points", p32);
        this.a = p3;
        this.b = p4;
        this.c = p5;
        this.d = p6;
        this.e = p7;
        this.f = p9;
        this.g = p11;
        this.h = p12;
        this.i = p13;
        this.j = p14;
        this.k = p15;
        this.l = p16;
        this.m = p17;
        this.n = p18;
        this.o = p19;
        this.p = p20;
        this.q = p21;
        this.r = p22;
        this.s = p23;
        this.t = p24;
        this.u = p25;
        this.v = p26;
        this.w = p27;
        this.x = p28;
        this.y = p29;
        this.z = p30;
        this.A = p31;
        this.B = p32;
        return;
    }

    public synthetic Recording(String p35, String p36, y3.t p37, y3.u p38, long p39, long p41, String p43, String p44, String p45, String p46, String p47, String p48, y3.q p49, String p50, Integer p51, String p52, String p53, String p54, String p55, String p56, String p57, String p58, boolean p59, String p60, String p61, Integer p62, String p63, java.util.List p64, int p65, kotlin.jvm.internal.DefaultConstructorMarker p66)
    {
        String v12;
        if ((p65 & 64) == 0) {
            v12 = p43;
        } else {
            v12 = 0;
        }
        String v13;
        if ((p65 & 128) == 0) {
            v13 = p44;
        } else {
            v13 = 0;
        }
        String v14;
        if ((p65 & 256) == 0) {
            v14 = p45;
        } else {
            v14 = 0;
        }
        String v15;
        if ((p65 & 512) == 0) {
            v15 = p46;
        } else {
            v15 = 0;
        }
        String v16;
        if ((p65 & 1024) == 0) {
            v16 = p47;
        } else {
            v16 = 0;
        }
        String v17;
        if ((p65 & 2048) == 0) {
            v17 = p48;
        } else {
            v17 = 0;
        }
        y3.q v18;
        if ((p65 & 4096) == 0) {
            v18 = p49;
        } else {
            v18 = 0;
        }
        String v19;
        if ((p65 & 8192) == 0) {
            v19 = p50;
        } else {
            v19 = 0;
        }
        Integer v20;
        if ((p65 & 16384) == 0) {
            v20 = p51;
        } else {
            v20 = 0;
        }
        String v21;
        if ((32768 & p65) == 0) {
            v21 = p52;
        } else {
            v21 = 0;
        }
        String v22;
        if ((65536 & p65) == 0) {
            v22 = p53;
        } else {
            v22 = 0;
        }
        String v23;
        if ((131072 & p65) == 0) {
            v23 = p54;
        } else {
            v23 = 0;
        }
        String v24;
        if ((262144 & p65) == 0) {
            v24 = p55;
        } else {
            v24 = 0;
        }
        String v25;
        if ((524288 & p65) == 0) {
            v25 = p56;
        } else {
            v25 = 0;
        }
        String v26;
        if ((1048576 & p65) == 0) {
            v26 = p57;
        } else {
            v26 = 0;
        }
        String v27;
        if ((2097152 & p65) == 0) {
            v27 = p58;
        } else {
            v27 = 0;
        }
        boolean v28;
        if ((4194304 & p65) == 0) {
            v28 = p59;
        } else {
            v28 = 0;
        }
        String v29;
        if ((8388608 & p65) == 0) {
            v29 = p60;
        } else {
            v29 = 0;
        }
        String v30;
        if ((16777216 & p65) == 0) {
            v30 = p61;
        } else {
            v30 = 0;
        }
        Integer v31;
        if ((33554432 & p65) == 0) {
            v31 = p62;
        } else {
            v31 = 0;
        }
        String v32;
        if ((67108864 & p65) == 0) {
            v32 = p63;
        } else {
            v32 = 0;
        }
        java.util.List v33;
        if ((p65 & 134217728) == 0) {
            v33 = p64;
        } else {
            v33 = l4.u.d;
        }
        this(p35, p36, p37, p38, p39, p41, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33);
        return;
    }

    public static com.yunke.aivoicerecorder.domain.model.Recording a(com.yunke.aivoicerecorder.domain.model.Recording p34, String p35, y3.u p36, long p37, String p39, String p40, String p41, String p42, String p43, String p44, String p45, String p46, String p47, String p48, String p49, String p50, String p51, Integer p52, String p53, int p54)
    {
        y3.t v3_2;
        String v2_1 = p34.a;
        if ((p54 & 2) == 0) {
            v3_2 = p35;
        } else {
            v3_2 = p34.b;
        }
        long v5_0;
        y3.u v4_1 = p34.c;
        if ((p54 & 8) == 0) {
            v5_0 = p36;
        } else {
            v5_0 = p34.d;
        }
        long v8_1;
        if ((p54 & 32) == 0) {
            v8_1 = p37;
        } else {
            v8_1 = p34.f;
        }
        String v10_1;
        if ((p54 & 64) == 0) {
            v10_1 = p39;
        } else {
            v10_1 = p34.g;
        }
        String v11_1;
        if ((p54 & 128) == 0) {
            v11_1 = p40;
        } else {
            v11_1 = p34.h;
        }
        String v12_1;
        if ((p54 & 256) == 0) {
            v12_1 = p41;
        } else {
            v12_1 = p34.i;
        }
        String v14_1;
        if ((p54 & 1024) == 0) {
            v14_1 = p42;
        } else {
            v14_1 = p34.k;
        }
        String v18_3;
        String v1_14;
        String v16_1 = p34.e;
        long v7 = v8_1;
        String v9 = v10_1;
        String v10_2 = v11_1;
        String v11_2 = v12_1;
        String v12_2 = p34.j;
        String v13_1 = v14_1;
        String v14_2 = p34.l;
        y3.q v15_1 = p34.m;
        String v6_1 = p34.n;
        String v1_13 = p34.o;
        if ((p54 & 32768) == 0) {
            v18_3 = v1_13;
            v1_14 = p43;
        } else {
            v18_3 = v1_13;
            v1_14 = p34.p;
        }
        String v19_2;
        String v35_1 = v1_14;
        if ((p54 & 65536) == 0) {
            v19_2 = p44;
        } else {
            v19_2 = p34.q;
        }
        String v20;
        if ((p54 & 131072) == 0) {
            v20 = p45;
        } else {
            v20 = p34.r;
        }
        String v21;
        if ((p54 & 262144) == 0) {
            v21 = p46;
        } else {
            v21 = p34.s;
        }
        String v22;
        if ((p54 & 524288) == 0) {
            v22 = p47;
        } else {
            v22 = p34.t;
        }
        String v23;
        if ((p54 & 1048576) == 0) {
            v23 = p48;
        } else {
            v23 = p34.u;
        }
        String v24;
        if ((p54 & 2097152) == 0) {
            v24 = p49;
        } else {
            v24 = p34.v;
        }
        String v1_33;
        if ((p54 & 4194304) == 0) {
            v1_33 = 1;
        } else {
            v1_33 = p34.w;
        }
        int v25 = v1_33;
        String v26;
        if ((p54 & 8388608) == 0) {
            v26 = p50;
        } else {
            v26 = p34.x;
        }
        String v27;
        if ((p54 & 16777216) == 0) {
            v27 = p51;
        } else {
            v27 = p34.y;
        }
        Integer v28;
        if ((p54 & 33554432) == 0) {
            v28 = p52;
        } else {
            v28 = p34.z;
        }
        String v29;
        if ((p54 & 67108864) == 0) {
            v29 = p53;
        } else {
            v29 = p34.A;
        }
        String v1_11 = p34.B;
        p34.getClass();
        z4.j.f("id", v2_1);
        z4.j.f("title", v3_2);
        z4.j.f("source", v4_1);
        z4.j.f("status", v5_0);
        z4.j.f("points", v1_11);
        return new com.yunke.aivoicerecorder.domain.model.Recording(v2_1, v3_2, v4_1, v5_0, v16_1, v7, v9, v10_2, v11_2, v12_2, v13_1, v14_2, v15_1, v6_1, v18_3, v35_1, v19_2, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v1_11);
    }

    public final String b()
    {
        return this.a;
    }

    public final y3.t c()
    {
        return this.c;
    }

    public final long d()
    {
        return this.e;
    }

    public final boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.aivoicerecorder.domain.model.Recording)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).b)) {
                        if (this.c == ((com.yunke.aivoicerecorder.domain.model.Recording) p8).c) {
                            if (this.d == ((com.yunke.aivoicerecorder.domain.model.Recording) p8).d) {
                                if (this.e == ((com.yunke.aivoicerecorder.domain.model.Recording) p8).e) {
                                    if (this.f == ((com.yunke.aivoicerecorder.domain.model.Recording) p8).f) {
                                        if (z4.j.a(this.g, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).g)) {
                                            if (z4.j.a(this.h, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).h)) {
                                                if (z4.j.a(this.i, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).i)) {
                                                    if (z4.j.a(this.j, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).j)) {
                                                        if (z4.j.a(this.k, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).k)) {
                                                            if (z4.j.a(this.l, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).l)) {
                                                                if (this.m == ((com.yunke.aivoicerecorder.domain.model.Recording) p8).m) {
                                                                    if (z4.j.a(this.n, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).n)) {
                                                                        if (z4.j.a(this.o, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).o)) {
                                                                            if (z4.j.a(this.p, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).p)) {
                                                                                if (z4.j.a(this.q, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).q)) {
                                                                                    if (z4.j.a(this.r, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).r)) {
                                                                                        if (z4.j.a(this.s, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).s)) {
                                                                                            if (z4.j.a(this.t, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).t)) {
                                                                                                if (z4.j.a(this.u, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).u)) {
                                                                                                    if (z4.j.a(this.v, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).v)) {
                                                                                                        if (this.w == ((com.yunke.aivoicerecorder.domain.model.Recording) p8).w) {
                                                                                                            if (z4.j.a(this.x, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).x)) {
                                                                                                                if (z4.j.a(this.y, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).y)) {
                                                                                                                    if (z4.j.a(this.z, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).z)) {
                                                                                                                        if (z4.j.a(this.A, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).A)) {
                                                                                                                            if (z4.j.a(this.B, ((com.yunke.aivoicerecorder.domain.model.Recording) p8).B)) {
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
        String v3_19;
        int v0_28 = R.Z.d(this.f, R.Z.d(this.e, ((this.d.hashCode() + ((this.c.hashCode() + A.u.a((this.a.hashCode() * 31), 31, this.b)) * 31)) * int v1), 31), 31);
        int v2_3 = 0;
        String v3_18 = this.g;
        if (v3_18 != null) {
            v3_19 = v3_18.hashCode();
        } else {
            v3_19 = 0;
        }
        String v3_21;
        int v0_30 = ((v0_28 + v3_19) * 31);
        String v3_20 = this.h;
        if (v3_20 != null) {
            v3_21 = v3_20.hashCode();
        } else {
            v3_21 = 0;
        }
        String v3_23;
        int v0_32 = ((v0_30 + v3_21) * 31);
        String v3_22 = this.i;
        if (v3_22 != null) {
            v3_23 = v3_22.hashCode();
        } else {
            v3_23 = 0;
        }
        String v3_25;
        int v0_35 = ((v0_32 + v3_23) * 31);
        String v3_24 = this.j;
        if (v3_24 != null) {
            v3_25 = v3_24.hashCode();
        } else {
            v3_25 = 0;
        }
        String v3_27;
        int v0_37 = ((v0_35 + v3_25) * 31);
        String v3_26 = this.k;
        if (v3_26 != null) {
            v3_27 = v3_26.hashCode();
        } else {
            v3_27 = 0;
        }
        String v3_29;
        int v0_39 = ((v0_37 + v3_27) * 31);
        String v3_28 = this.l;
        if (v3_28 != null) {
            v3_29 = v3_28.hashCode();
        } else {
            v3_29 = 0;
        }
        String v3_31;
        int v0_41 = ((v0_39 + v3_29) * 31);
        String v3_30 = this.m;
        if (v3_30 != null) {
            v3_31 = v3_30.hashCode();
        } else {
            v3_31 = 0;
        }
        String v3_33;
        int v0_44 = ((v0_41 + v3_31) * 31);
        String v3_32 = this.n;
        if (v3_32 != null) {
            v3_33 = v3_32.hashCode();
        } else {
            v3_33 = 0;
        }
        String v3_35;
        int v0_46 = ((v0_44 + v3_33) * 31);
        String v3_34 = this.o;
        if (v3_34 != null) {
            v3_35 = v3_34.hashCode();
        } else {
            v3_35 = 0;
        }
        String v3_37;
        int v0_48 = ((v0_46 + v3_35) * 31);
        String v3_36 = this.p;
        if (v3_36 != null) {
            v3_37 = v3_36.hashCode();
        } else {
            v3_37 = 0;
        }
        String v3_39;
        int v0_50 = ((v0_48 + v3_37) * 31);
        String v3_38 = this.q;
        if (v3_38 != null) {
            v3_39 = v3_38.hashCode();
        } else {
            v3_39 = 0;
        }
        String v3_1;
        int v0_2 = ((v0_50 + v3_39) * 31);
        String v3_0 = this.r;
        if (v3_0 != null) {
            v3_1 = v3_0.hashCode();
        } else {
            v3_1 = 0;
        }
        String v3_3;
        int v0_4 = ((v0_2 + v3_1) * 31);
        String v3_2 = this.s;
        if (v3_2 != null) {
            v3_3 = v3_2.hashCode();
        } else {
            v3_3 = 0;
        }
        String v3_5;
        int v0_6 = ((v0_4 + v3_3) * 31);
        String v3_4 = this.t;
        if (v3_4 != null) {
            v3_5 = v3_4.hashCode();
        } else {
            v3_5 = 0;
        }
        String v3_7;
        int v0_8 = ((v0_6 + v3_5) * 31);
        String v3_6 = this.u;
        if (v3_6 != null) {
            v3_7 = v3_6.hashCode();
        } else {
            v3_7 = 0;
        }
        String v3_9;
        int v0_10 = ((v0_8 + v3_7) * 31);
        String v3_8 = this.v;
        if (v3_8 != null) {
            v3_9 = v3_8.hashCode();
        } else {
            v3_9 = 0;
        }
        String v3_12;
        int v0_14 = R.Z.c(((v0_10 + v3_9) * 31), 31, this.w);
        String v3_11 = this.x;
        if (v3_11 != null) {
            v3_12 = v3_11.hashCode();
        } else {
            v3_12 = 0;
        }
        String v3_14;
        int v0_16 = ((v0_14 + v3_12) * 31);
        String v3_13 = this.y;
        if (v3_13 != null) {
            v3_14 = v3_13.hashCode();
        } else {
            v3_14 = 0;
        }
        String v3_16;
        int v0_19 = ((v0_16 + v3_14) * 31);
        String v3_15 = this.z;
        if (v3_15 != null) {
            v3_16 = v3_15.hashCode();
        } else {
            v3_16 = 0;
        }
        int v0_22 = ((v0_19 + v3_16) * 31);
        String v3_17 = this.A;
        if (v3_17 != null) {
            v2_3 = v3_17.hashCode();
        }
        return (this.B.hashCode() + ((v0_22 + v2_3) * 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("Recording(id=", this.a, ", title=", this.b, ", source=");
        v0_1.append(this.c);
        v0_1.append(", status=");
        v0_1.append(this.d);
        v0_1.append(", startTimeMs=");
        v0_1.append(this.e);
        v0_1.append(", durationMs=");
        v0_1.append(this.f);
        v0_1.append(", customerId=");
        R.Z.w(v0_1, this.g, ", customerName=", this.h, ", counterpartPhone=");
        R.Z.w(v0_1, this.i, ", callActionId=", this.j, ", folderId=");
        R.Z.w(v0_1, this.k, ", summarySnippet=", this.l, ", meetingPlatform=");
        v0_1.append(this.m);
        v0_1.append(", deviceName=");
        v0_1.append(this.n);
        v0_1.append(", syncProgress=");
        v0_1.append(this.o);
        v0_1.append(", failureReason=");
        v0_1.append(this.p);
        v0_1.append(", audioFilePath=");
        R.Z.w(v0_1, this.q, ", locationLabel=", this.r, ", remoteVoiceUrl=");
        R.Z.w(v0_1, this.s, ", remoteVoiceId=", this.t, ", transcriptUrl=");
        R.Z.w(v0_1, this.u, ", marksUrl=", this.v, ", marksRestored=");
        v0_1.append(this.w);
        v0_1.append(", mark=");
        v0_1.append(this.x);
        v0_1.append(", remark=");
        v0_1.append(this.y);
        v0_1.append(", salesProgress=");
        v0_1.append(this.z);
        v0_1.append(", companyName=");
        v0_1.append(this.A);
        v0_1.append(", points=");
        v0_1.append(this.B);
        v0_1.append(")");
        return v0_1.toString();
    }
}
