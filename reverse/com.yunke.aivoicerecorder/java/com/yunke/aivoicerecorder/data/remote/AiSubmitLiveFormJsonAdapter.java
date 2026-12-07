package com.yunke.aivoicerecorder.data.remote;
public final class AiSubmitLiveFormJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;

    public AiSubmitLiveFormJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"recordingId", "title", "durationMs", "startTimeMs", "segments"}));
        l4.w v3_0 = l4.w.d;
        this.b = p6.b(String, v3_0, "recordingId");
        this.c = p6.b(Long.TYPE, v3_0, "durationMs");
        g3.c v0_5 = new reflect.Type[1];
        v0_5[0] = com.yunke.aivoicerecorder.data.remote.AiTranscriptSeg;
        this.d = p6.b(e3.E.f(java.util.List, v0_5), v3_0, "segments");
        return;
    }

    public final Object a(e3.p p13)
    {
        z4.j.f("reader", p13);
        p13.d();
        Long v0_1 = 0;
        Long v1_1 = 0;
        String v2_0 = 0;
        String v3_0 = 0;
        java.util.List v8_0 = 0;
        while (p13.v()) {
            Object v4_2 = p13.X(this.a);
            if (v4_2 == -1) {
                p13.Z();
                p13.f0();
            } else {
                e3.l v11_1 = this.b;
                if (v4_2 == null) {
                    v2_0 = ((String) v11_1.a(p13));
                    if (v2_0 == null) {
                        throw g3.e.j("recordingId", "recordingId", p13);
                    }
                } else {
                    if (v4_2 == 1) {
                        v3_0 = ((String) v11_1.a(p13));
                        if (v3_0 == null) {
                            throw g3.e.j("title", "title", p13);
                        }
                    } else {
                        long v6_2 = this.c;
                        if (v4_2 == 2) {
                            v0_1 = ((Long) v6_2.a(p13));
                            if (v0_1 == null) {
                                throw g3.e.j("durationMs", "durationMs", p13);
                            }
                        } else {
                            if (v4_2 == 3) {
                                v1_1 = ((Long) v6_2.a(p13));
                                if (v1_1 == null) {
                                    throw g3.e.j("startTimeMs", "startTimeMs", p13);
                                }
                            } else {
                                if (v4_2 == 4) {
                                    v8_0 = ((java.util.List) this.d.a(p13));
                                    if (v8_0 == null) {
                                        throw g3.e.j("segments", "segments", p13);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        p13.m();
        G0.e v12_1 = v1_1;
        if (v2_0 == null) {
            throw g3.e.e("recordingId", "recordingId", p13);
        } else {
            if (v3_0 == null) {
                throw g3.e.e("title", "title", p13);
            } else {
                if (v0_1 == null) {
                    throw g3.e.e("durationMs", "durationMs", p13);
                } else {
                    Object v4_0 = v0_1.longValue();
                    if (v12_1 == null) {
                        throw g3.e.e("startTimeMs", "startTimeMs", p13);
                    } else {
                        long v6_1 = v12_1.longValue();
                        if (v8_0 == null) {
                            throw g3.e.e("segments", "segments", p13);
                        } else {
                            return new com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm(v2_0, v3_0, v4_0, v6_1, v8_0);
                        }
                    }
                }
            }
        }
    }

    public final void e(e3.s p5, Object p6)
    {
        z4.j.f("writer", p5);
        if (((com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm) p6) == null) {
            NullPointerException v4_2 = new NullPointerException;
            v4_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v4_2;
        } else {
            p5.d();
            p5.u("recordingId");
            e3.l v1_0 = this.b;
            v1_0.e(p5, ((com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm) p6).a);
            p5.u("title");
            v1_0.e(p5, ((com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm) p6).b);
            p5.u("durationMs");
            e3.l v1_1 = this.c;
            v1_1.e(p5, Long.valueOf(((com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm) p6).c));
            p5.u("startTimeMs");
            v1_1.e(p5, Long.valueOf(((com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm) p6).d));
            p5.u("segments");
            this.d.e(p5, ((com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm) p6).e);
            p5.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(38, "GeneratedJsonAdapter(AiSubmitLiveForm)");
    }
}
