package com.yunke.aivoicerecorder.domain.model;
public final class RecordingJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public final e3.l e;
    public final e3.l f;
    public final e3.l g;
    public final e3.l h;
    public final e3.l i;
    public final e3.l j;
    public volatile reflect.Constructor k;

    public RecordingJsonAdapter(e3.z p32)
    {
        z4.j.f("moshi", p32);
        com.yunke.aivoicerecorder.domain.model.RecordingJsonAdapter v0_1 = ;
int v5 = "source";
        String v7 = "startTimeMs";
        String v9 = "customerId";
        String v11 = "counterpartPhone";
        String v13 = "folderId";
        String v15 = "meetingPlatform";
        String v17 = "syncProgress";
        String v19 = "audioFilePath";
        String v21 = "remoteVoiceUrl";
        String v23 = "transcriptUrl";
        String v25 = "marksRestored";
        String v27 = "remark";
        v0_1.a = V1.a.n(new String[] {"id", "points"}));
        l4.w v4 = l4.w.d;
        v0_1.b = p32.b(String, v4, "id");
        v0_1.c = p32.b(y3.t, v4, "source");
        v0_1.d = p32.b(y3.u, v4, "status");
        v0_1.e = p32.b(Long.TYPE, v4, "startTimeMs");
        v0_1.f = p32.b(String, v4, "customerId");
        v0_1.g = p32.b(y3.q, v4, "meetingPlatform");
        v0_1.h = p32.b(Integer, v4, "syncProgress");
        v0_1.i = p32.b(Boolean.TYPE, v4, "marksRestored");
        g3.c v2_20 = new reflect.Type[1];
        v2_20[0] = String;
        v0_1.j = p32.b(e3.E.f(java.util.List, v2_20), v4, "points");
        return;
    }

    public final Object a(e3.p p90)
    {
        z4.j.f("reader", p90);
        p90.d();
        Class v3_1 = 0;
        int v4 = -1;
        Boolean v27_1 = Boolean.FALSE;
        String v5_1 = 0;
        Long v9_0 = 0;
        Long v10_0 = 0;
        String v14_0 = 0;
        String v15_0 = 0;
        String v16_0 = 0;
        y3.q v17_0 = 0;
        String v18_0 = 0;
        Integer v19_0 = 0;
        Integer v30_0 = 0;
        String v31_0 = 0;
        Class v32_0 = 0;
        String v37_0 = 0;
        String v38_0 = 0;
        String v39_0 = 0;
        String v46_0 = 0;
        String v47_0 = 0;
        String v48_0 = 0;
        String v49_1 = 0;
        String v50_1 = 0;
        String v51_1 = 0;
        String v52_1 = 0;
        String v54_1 = 0;
        String v55_1 = 0;
        Integer v56_1 = 0;
        String v57_1 = 0;
        while (p90.v()) {
            reflect.Constructor v2_4;
            switch (p90.X(this.a)) {
                case -1:
                    p90.Z();
                    p90.f0();
                    break;
                case 0:
                    v5_1 = ((String) this.b.a(p90));
                    if (v5_1 == null) {
                        throw g3.e.j("id", "id", p90);
                    }
                    break;
                case 1:
                    v30_0 = ((String) this.b.a(p90));
                    if (v30_0 == null) {
                        throw g3.e.j("title", "title", p90);
                    }
                    break;
                case 2:
                    v31_0 = ((y3.t) this.c.a(p90));
                    if (v31_0 == null) {
                        throw g3.e.j("source", "source", p90);
                    }
                    break;
                case 3:
                    v32_0 = ((y3.u) this.d.a(p90));
                    if (v32_0 == null) {
                        throw g3.e.j("status", "status", p90);
                    }
                    break;
                case 4:
                    v9_0 = ((Long) this.e.a(p90));
                    if (v9_0 == null) {
                        throw g3.e.j("startTimeMs", "startTimeMs", p90);
                    }
                    break;
                case 5:
                    v10_0 = ((Long) this.e.a(p90));
                    if (v10_0 == null) {
                        throw g3.e.j("durationMs", "durationMs", p90);
                    }
                    break;
                case 6:
                    v37_0 = ((String) this.f.a(p90));
                    v4 &= -65;
                    break;
                case 7:
                    v38_0 = ((String) this.f.a(p90));
                    v4 &= -129;
                    break;
                case 8:
                    v39_0 = ((String) this.f.a(p90));
                    v4 &= -257;
                    break;
                case 9:
                    v14_0 = ((String) this.f.a(p90));
                    v4 &= -513;
                    break;
                case 10:
                    v15_0 = ((String) this.f.a(p90));
                    v4 &= -1025;
                    break;
                case 11:
                    v16_0 = ((String) this.f.a(p90));
                    v4 &= -2049;
                    break;
                case 12:
                    v17_0 = ((y3.q) this.g.a(p90));
                    v4 &= -4097;
                    break;
                case 13:
                    v18_0 = ((String) this.f.a(p90));
                    v4 &= -8193;
                    break;
                case 14:
                    v19_0 = ((Integer) this.h.a(p90));
                    v4 &= -16385;
                    break;
                case 15:
                    v46_0 = ((String) this.f.a(p90));
                    v2_4 = -32769;
                    break;
                case 16:
                    v47_0 = ((String) this.f.a(p90));
                    v2_4 = -65537;
                    break;
                case 17:
                    v48_0 = ((String) this.f.a(p90));
                    v2_4 = -131073;
                    break;
                case 18:
                    v49_1 = ((String) this.f.a(p90));
                    v2_4 = -262145;
                    break;
                case 19:
                    v50_1 = ((String) this.f.a(p90));
                    v2_4 = -524289;
                    break;
                case 20:
                    v51_1 = ((String) this.f.a(p90));
                    v2_4 = -1048577;
                    break;
                case 21:
                    v52_1 = ((String) this.f.a(p90));
                    v2_4 = -2097153;
                    break;
                case 22:
                    v27_1 = ((Boolean) this.i.a(p90));
                    if (v27_1 == null) {
                        throw g3.e.j("marksRestored", "marksRestored", p90);
                    } else {
                        v2_4 = -4194305;
                    }
                    break;
                case 23:
                    v54_1 = ((String) this.f.a(p90));
                    v2_4 = -8388609;
                    break;
                case 24:
                    v55_1 = ((String) this.f.a(p90));
                    v2_4 = -16777217;
                    break;
                case 25:
                    v56_1 = ((Integer) this.h.a(p90));
                    v2_4 = -33554433;
                    break;
                case 26:
                    v57_1 = ((String) this.f.a(p90));
                    v2_4 = -67108865;
                    break;
                case 27:
                    v3_1 = ((java.util.List) this.j.a(p90));
                    if (v3_1 == null) {
                        throw g3.e.j("points", "points", p90);
                    } else {
                        v2_4 = -134217729;
                    }
                    break;
                default:
            }
            v4 &= v2_4;
        }
        p90.m();
        if (v4 != -268435393) {
            Class v58_1 = v3_1;
            reflect.Constructor v2_63 = this.k;
            if (v2_63 == null) {
                Class v61 = y3.t;
                Class v66 = String;
                Class v68 = String;
                Class v70 = String;
                Class v72 = String;
                Class v74 = String;
                Class v76 = String;
                Class v78 = String;
                Class v80 = String;
                Class v82 = String;
                Class v84 = Integer;
                Class v86 = java.util.List;
                v2_63 = com.yunke.aivoicerecorder.domain.model.Recording.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.k = v2_63;
                z4.j.e("also(...)", v2_63);
            }
            if (v5_1 == null) {
                throw g3.e.e("id", "id", p90);
            } else {
                if (v30_0 == null) {
                    throw g3.e.e("title", "title", p90);
                } else {
                    if (v31_0 == null) {
                        throw g3.e.e("source", "source", p90);
                    } else {
                        if (v32_0 == null) {
                            throw g3.e.e("status", "status", p90);
                        } else {
                            if (v9_0 == null) {
                                throw g3.e.e("startTimeMs", "startTimeMs", p90);
                            } else {
                                if (v10_0 == null) {
                                    throw g3.e.e("durationMs", "durationMs", p90);
                                } else {
                                    Integer.valueOf(v4);
                                    y3.t v7 = v31_0;
                                    String v11 = v37_0;
                                    String v13 = v39_0;
                                    String v21 = v47_0;
                                    String v23 = v49_1;
                                    String v25 = v51_1;
                                    String v28 = v54_1;
                                    Integer v30 = v56_1;
                                    Class v32 = v58_1;
                                    G0.e v0_5 = v2_63.newInstance(new Object[] {v5_1, 0}));
                                    z4.j.e("newInstance(...)", v0_5);
                                    return ((com.yunke.aivoicerecorder.domain.model.Recording) v0_5);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v5_1 == null) {
                throw g3.e.e("id", "id", p90);
            } else {
                if (v30_0 == null) {
                    throw g3.e.e("title", "title", p90);
                } else {
                    if (v31_0 == null) {
                        throw g3.e.e("source", "source", p90);
                    } else {
                        if (v32_0 == null) {
                            throw g3.e.e("status", "status", p90);
                        } else {
                            if (v9_0 == null) {
                                throw g3.e.e("startTimeMs", "startTimeMs", p90);
                            } else {
                                Integer v33 = v9_0.longValue();
                                if (v10_0 == null) {
                                    throw g3.e.e("durationMs", "durationMs", p90);
                                } else {
                                    long v35 = v10_0.longValue();
                                    boolean v53 = v27_1.booleanValue();
                                    z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v3_1);
                                    return new com.yunke.aivoicerecorder.domain.model.Recording(v5_1, v30_0, v31_0, v32_0, v33, v35, v37_0, v38_0, v39_0, v14_0, v15_0, v16_0, v17_0, v18_0, v19_0, v46_0, v47_0, v48_0, v49_1, v50_1, v51_1, v52_1, v53, v54_1, v55_1, v56_1, v57_1, v3_1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void e(e3.s p5, Object p6)
    {
        z4.j.f("writer", p5);
        if (((com.yunke.aivoicerecorder.domain.model.Recording) p6) == null) {
            NullPointerException v4_2 = new NullPointerException;
            v4_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v4_2;
        } else {
            p5.d();
            p5.u("id");
            e3.l v1_0 = this.b;
            v1_0.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).a);
            p5.u("title");
            v1_0.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).b);
            p5.u("source");
            this.c.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).c);
            p5.u("status");
            this.d.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).d);
            p5.u("startTimeMs");
            e3.l v1_3 = this.e;
            v1_3.e(p5, Long.valueOf(((com.yunke.aivoicerecorder.domain.model.Recording) p6).e));
            p5.u("durationMs");
            v1_3.e(p5, Long.valueOf(((com.yunke.aivoicerecorder.domain.model.Recording) p6).f));
            p5.u("customerId");
            e3.l v1_4 = this.f;
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).g);
            p5.u("customerName");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).h);
            p5.u("counterpartPhone");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).i);
            p5.u("callActionId");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).j);
            p5.u("folderId");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).k);
            p5.u("summarySnippet");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).l);
            p5.u("meetingPlatform");
            this.g.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).m);
            p5.u("deviceName");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).n);
            p5.u("syncProgress");
            e3.l v2_2 = this.h;
            v2_2.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).o);
            p5.u("failureReason");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).p);
            p5.u("audioFilePath");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).q);
            p5.u("locationLabel");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).r);
            p5.u("remoteVoiceUrl");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).s);
            p5.u("remoteVoiceId");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).t);
            p5.u("transcriptUrl");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).u);
            p5.u("marksUrl");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).v);
            p5.u("marksRestored");
            this.i.e(p5, Boolean.valueOf(((com.yunke.aivoicerecorder.domain.model.Recording) p6).w));
            p5.u("mark");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).x);
            p5.u("remark");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).y);
            p5.u("salesProgress");
            v2_2.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).z);
            p5.u("companyName");
            v1_4.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).A);
            p5.u("points");
            this.j.e(p5, ((com.yunke.aivoicerecorder.domain.model.Recording) p6).B);
            p5.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(31, "GeneratedJsonAdapter(Recording)");
    }
}
