package com.yunke.aivoicerecorder.data.remote.dto;
public final class CallRecordRow {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final String f;
    public final Integer g;
    public final Integer h;
    public final Integer i;
    public final Integer j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final Integer v;

    public CallRecordRow(String p1, String p2, String p3, String p4, Integer p5, String p6, Integer p7, Integer p8, Integer p9, Integer p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, Integer p22)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        this.j = p10;
        this.k = p11;
        this.l = p12;
        this.m = p13;
        this.n = p14;
        this.o = p15;
        this.p = p16;
        this.q = p17;
        this.r = p18;
        this.s = p19;
        this.t = p20;
        this.u = p21;
        this.v = p22;
        return;
    }

    public synthetic CallRecordRow(String p24, String p25, String p26, String p27, Integer p28, String p29, Integer p30, Integer p31, Integer p32, Integer p33, String p34, String p35, String p36, String p37, String p38, String p39, String p40, String p41, String p42, String p43, String p44, Integer p45, int p46, kotlin.jvm.internal.DefaultConstructorMarker p47)
    {
        String v1_1;
        if ((p46 & 1) == 0) {
            v1_1 = p24;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p46 & 2) == 0) {
            v3_1 = p25;
        } else {
            v3_1 = 0;
        }
        String v4_0;
        if ((p46 & 4) == 0) {
            v4_0 = p26;
        } else {
            v4_0 = 0;
        }
        String v5_1;
        if ((p46 & 8) == 0) {
            v5_1 = p27;
        } else {
            v5_1 = 0;
        }
        Integer v6_1;
        if ((p46 & 16) == 0) {
            v6_1 = p28;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p46 & 32) == 0) {
            v7_1 = p29;
        } else {
            v7_1 = 0;
        }
        Integer v8_1;
        if ((p46 & 64) == 0) {
            v8_1 = p30;
        } else {
            v8_1 = 0;
        }
        Integer v9_1;
        if ((p46 & 128) == 0) {
            v9_1 = p31;
        } else {
            v9_1 = 0;
        }
        Integer v10_1;
        if ((p46 & 256) == 0) {
            v10_1 = p32;
        } else {
            v10_1 = 0;
        }
        Integer v11_1;
        if ((p46 & 512) == 0) {
            v11_1 = p33;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p46 & 1024) == 0) {
            v12_1 = p34;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p46 & 2048) == 0) {
            v13_1 = p35;
        } else {
            v13_1 = 0;
        }
        String v14_1;
        if ((p46 & 4096) == 0) {
            v14_1 = p36;
        } else {
            v14_1 = 0;
        }
        String v15_1;
        if ((p46 & 8192) == 0) {
            v15_1 = p37;
        } else {
            v15_1 = 0;
        }
        String v2_1;
        if ((p46 & 16384) == 0) {
            v2_1 = p38;
        } else {
            v2_1 = 0;
        }
        String v16_2;
        if ((p46 & 32768) == 0) {
            v16_2 = p39;
        } else {
            v16_2 = 0;
        }
        String v17_2;
        if ((p46 & 65536) == 0) {
            v17_2 = p40;
        } else {
            v17_2 = 0;
        }
        String v18_2;
        if ((p46 & 131072) == 0) {
            v18_2 = p41;
        } else {
            v18_2 = 0;
        }
        String v19_2;
        if ((p46 & 262144) == 0) {
            v19_2 = p42;
        } else {
            v19_2 = 0;
        }
        String v20_2;
        if ((p46 & 524288) == 0) {
            v20_2 = p43;
        } else {
            v20_2 = 0;
        }
        String v21_2;
        if ((p46 & 1048576) == 0) {
            v21_2 = p44;
        } else {
            v21_2 = 0;
        }
        Integer v46_1;
        if ((p46 & 2097152) == 0) {
            v46_1 = p45;
        } else {
            v46_1 = 0;
        }
        this(v1_1, v3_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v16_2, v17_2, v18_2, v19_2, v20_2, v21_2, v46_1);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).e)) {
                                    if (z4.j.a(this.f, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).f)) {
                                        if (z4.j.a(this.g, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).g)) {
                                            if (z4.j.a(this.h, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).h)) {
                                                if (z4.j.a(this.i, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).i)) {
                                                    if (z4.j.a(this.j, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).j)) {
                                                        if (z4.j.a(this.k, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).k)) {
                                                            if (z4.j.a(this.l, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).l)) {
                                                                if (z4.j.a(this.m, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).m)) {
                                                                    if (z4.j.a(this.n, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).n)) {
                                                                        if (z4.j.a(this.o, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).o)) {
                                                                            if (z4.j.a(this.p, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).p)) {
                                                                                if (z4.j.a(this.q, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).q)) {
                                                                                    if (z4.j.a(this.r, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).r)) {
                                                                                        if (z4.j.a(this.s, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).s)) {
                                                                                            if (z4.j.a(this.t, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).t)) {
                                                                                                if (z4.j.a(this.u, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).u)) {
                                                                                                    if (z4.j.a(this.v, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow) p5).v)) {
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
            return 1;
        }
    }

    public final int hashCode()
    {
        int v1_24;
        int v0 = 0;
        int v1_0 = this.a;
        if (v1_0 != 0) {
            v1_24 = v1_0.hashCode();
        } else {
            v1_24 = 0;
        }
        int v2_0;
        int v1_31 = (v1_24 * 31);
        int v2_30 = this.b;
        if (v2_30 != 0) {
            v2_0 = v2_30.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_15;
        int v1_10 = ((v1_31 + v2_0) * 31);
        int v2_12 = this.c;
        if (v2_12 != 0) {
            v2_15 = v2_12.hashCode();
        } else {
            v2_15 = 0;
        }
        int v2_17;
        int v1_19 = ((v1_10 + v2_15) * 31);
        int v2_16 = this.d;
        if (v2_16 != 0) {
            v2_17 = v2_16.hashCode();
        } else {
            v2_17 = 0;
        }
        int v2_19;
        int v1_21 = ((v1_19 + v2_17) * 31);
        int v2_18 = this.e;
        if (v2_18 != 0) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        int v2_21;
        int v1_23 = ((v1_21 + v2_19) * 31);
        int v2_20 = this.f;
        if (v2_20 != 0) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        int v2_23;
        int v1_26 = ((v1_23 + v2_21) * 31);
        int v2_22 = this.g;
        if (v2_22 != 0) {
            v2_23 = v2_22.hashCode();
        } else {
            v2_23 = 0;
        }
        int v2_25;
        int v1_28 = ((v1_26 + v2_23) * 31);
        int v2_24 = this.h;
        if (v2_24 != 0) {
            v2_25 = v2_24.hashCode();
        } else {
            v2_25 = 0;
        }
        int v2_27;
        int v1_30 = ((v1_28 + v2_25) * 31);
        int v2_26 = this.i;
        if (v2_26 != 0) {
            v2_27 = v2_26.hashCode();
        } else {
            v2_27 = 0;
        }
        int v2_29;
        int v1_33 = ((v1_30 + v2_27) * 31);
        int v2_28 = this.j;
        if (v2_28 != 0) {
            v2_29 = v2_28.hashCode();
        } else {
            v2_29 = 0;
        }
        int v2_32;
        int v1_35 = ((v1_33 + v2_29) * 31);
        int v2_31 = this.k;
        if (v2_31 != 0) {
            v2_32 = v2_31.hashCode();
        } else {
            v2_32 = 0;
        }
        int v2_34;
        int v1_37 = ((v1_35 + v2_32) * 31);
        int v2_33 = this.l;
        if (v2_33 != 0) {
            v2_34 = v2_33.hashCode();
        } else {
            v2_34 = 0;
        }
        int v2_36;
        int v1_39 = ((v1_37 + v2_34) * 31);
        int v2_35 = this.m;
        if (v2_35 != 0) {
            v2_36 = v2_35.hashCode();
        } else {
            v2_36 = 0;
        }
        int v2_38;
        int v1_41 = ((v1_39 + v2_36) * 31);
        int v2_37 = this.n;
        if (v2_37 != 0) {
            v2_38 = v2_37.hashCode();
        } else {
            v2_38 = 0;
        }
        int v2_1;
        int v1_43 = ((v1_41 + v2_38) * 31);
        int v2_39 = this.o;
        if (v2_39 != 0) {
            v2_1 = v2_39.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v1_2 = ((v1_43 + v2_1) * 31);
        int v2_2 = this.p;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v1_4 = ((v1_2 + v2_3) * 31);
        int v2_4 = this.q;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v1_6 = ((v1_4 + v2_5) * 31);
        int v2_6 = this.r;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v2_9;
        int v1_9 = ((v1_6 + v2_7) * 31);
        int v2_8 = this.s;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v2_11;
        int v1_12 = ((v1_9 + v2_9) * 31);
        int v2_10 = this.t;
        if (v2_10 != 0) {
            v2_11 = v2_10.hashCode();
        } else {
            v2_11 = 0;
        }
        int v2_14;
        int v1_14 = ((v1_12 + v2_11) * 31);
        int v2_13 = this.u;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v1_16 = ((v1_14 + v2_14) * 31);
        Integer v3_1 = this.v;
        if (v3_1 != null) {
            v0 = v3_1.hashCode();
        }
        return (v1_16 + v0);
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("CallRecordRow(id=", this.a, ", callId=", this.b, ", startCallTime=");
        R.Z.w(v0_1, this.c, ", createdTime=", this.d, ", callSeconds=");
        v0_1.append(this.e);
        v0_1.append(", callDuration=");
        v0_1.append(this.f);
        v0_1.append(", callStatus=");
        v0_1.append(this.g);
        v0_1.append(", incomingCall=");
        v0_1.append(this.h);
        v0_1.append(", aiAsr=");
        v0_1.append(this.i);
        v0_1.append(", canTrans=");
        v0_1.append(this.j);
        v0_1.append(", userId=");
        R.Z.w(v0_1, this.k, ", userIdName=", this.l, ", planCustomerId=");
        R.Z.w(v0_1, this.m, ", planCustomerName=", this.n, ", planCustomerCompany=");
        R.Z.w(v0_1, this.o, ", companyCode=", this.p, ", callNumber=");
        R.Z.w(v0_1, this.q, ", simPhone=", this.r, ", imei=");
        R.Z.w(v0_1, this.s, ", recordFile=", this.t, ", progressName=");
        v0_1.append(this.u);
        v0_1.append(", progressType=");
        v0_1.append(this.v);
        v0_1.append(")");
        return v0_1.toString();
    }
}
