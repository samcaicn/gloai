package com.yunke.aivoicerecorder.domain.model;
public final class TranscriptSegmentJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public final e3.l e;
    public volatile reflect.Constructor f;

    public TranscriptSegmentJsonAdapter(e3.z p10)
    {
        z4.j.f("moshi", p10);
        String v3 = "startMs";
        String v5 = "text";
        this.a = V1.a.n(new String[] {"id", "edited"}));
        l4.w v2 = l4.w.d;
        this.b = p10.b(String, v2, "id");
        this.c = p10.b(Long.TYPE, v2, "startMs");
        this.d = p10.b(Float.TYPE, v2, "confidence");
        this.e = p10.b(Boolean.TYPE, v2, "needsReview");
        return;
    }

    public final Object a(e3.p p28)
    {
        z4.j.f("reader", p28);
        int v2_19 = Float.valueOf(0);
        p28.d();
        long v5_0 = -1;
        Float v11_0 = v2_19;
        Boolean v12_0 = Boolean.FALSE;
        Boolean v13_0 = v12_0;
        int v2_3 = 0;
        String v6_0 = 0;
        int v7_0 = 0;
        float v8_2 = 0;
        boolean v9_2 = 0;
        do {
            int v16 = v2_3;
            if (!p28.v()) {
                p28.m();
                if (v5_0 != -225) {
                    Class v17_0;
                    long v3_7 = this.f;
                    if (v3_7 != 0) {
                        v17_0 = v5_0;
                    } else {
                        Class v22 = Float.TYPE;
                        Class v24 = Boolean.TYPE;
                        v17_0 = v5_0;
                        v3_7 = com.yunke.aivoicerecorder.domain.model.TranscriptSegment.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                        this.f = v3_7;
                        z4.j.e("also(...)", v3_7);
                    }
                    if (v6_0 == null) {
                        throw g3.e.e("id", "id", p28);
                    } else {
                        if (v16 == 0) {
                            throw g3.e.e("speakerName", "speakerName", p28);
                        } else {
                            if (v8_2 == 0) {
                                throw g3.e.e("startMs", "startMs", p28);
                            } else {
                                if (!v9_2) {
                                    throw g3.e.e("endMs", "endMs", p28);
                                } else {
                                    if (v7_0 == 0) {
                                        throw g3.e.e("text", "text", p28);
                                    } else {
                                        Integer.valueOf(v17_0);
                                        int v7 = v16;
                                        G0.e v0_23 = v3_7.newInstance(new Object[] {v6_0, 0}));
                                        z4.j.e("newInstance(...)", v0_23);
                                        return ((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) v0_23);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (v6_0 == null) {
                        throw g3.e.e("id", "id", p28);
                    } else {
                        if (v16 == 0) {
                            throw g3.e.e("speakerName", "speakerName", p28);
                        } else {
                            if (v8_2 == 0) {
                                throw g3.e.e("startMs", "startMs", p28);
                            } else {
                                long v3_0 = v8_2.longValue();
                                if (!v9_2) {
                                    throw g3.e.e("endMs", "endMs", p28);
                                } else {
                                    String v1_1 = v6_0;
                                    long v5_1 = v9_2.longValue();
                                    if (v7_0 == 0) {
                                        throw g3.e.e("text", "text", p28);
                                    } else {
                                        return new com.yunke.aivoicerecorder.domain.model.TranscriptSegment(v1_1, v16, v3_0, v5_1, v7_0, v11_0.floatValue(), v12_0.booleanValue(), v13_0.booleanValue());
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                switch (p28.X(this.a)) {
                    case -1:
                        p28.Z();
                        p28.f0();
                    case 0:
                        v6_0 = ((String) this.b.a(p28));
                        if (v6_0 == null) {
                            throw g3.e.j("id", "id", p28);
                        } else {
                        }
                        break;
                    case 1:
                        v2_3 = ((String) this.b.a(p28));
                        break;
                    case 2:
                        v8_2 = ((Long) this.c.a(p28));
                        if (v8_2 == 0) {
                            throw g3.e.j("startMs", "startMs", p28);
                        } else {
                        }
                        break;
                    case 3:
                        v9_2 = ((Long) this.c.a(p28));
                        if (!v9_2) {
                            throw g3.e.j("endMs", "endMs", p28);
                        } else {
                        }
                        break;
                    case 4:
                        v7_0 = ((String) this.b.a(p28));
                        if (v7_0 == 0) {
                            throw g3.e.j("text", "text", p28);
                        } else {
                        }
                        break;
                    case 5:
                        v11_0 = ((Float) this.d.a(p28));
                        if (v11_0 == null) {
                            throw g3.e.j("confidence", "confidence", p28);
                        } else {
                            v5_0 &= -33;
                        }
                        break;
                    case 6:
                        v12_0 = ((Boolean) this.e.a(p28));
                        if (v12_0 == null) {
                            throw g3.e.j("needsReview", "needsReview", p28);
                        } else {
                            v5_0 &= -65;
                        }
                        break;
                    case 7:
                        v13_0 = ((Boolean) this.e.a(p28));
                        if (v13_0 == null) {
                            throw g3.e.j("edited", "edited", p28);
                        } else {
                            v5_0 &= -129;
                        }
                        break;
                    default:
                }
                v2_3 = v16;
            }
        } while(v2_3 == 0);
        throw g3.e.j("speakerName", "speakerName", p28);
    }

    public final void e(e3.s p6, Object p7)
    {
        z4.j.f("writer", p6);
        if (((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p7) == null) {
            NullPointerException v5_1 = new NullPointerException;
            v5_1("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v5_1;
        } else {
            p6.d();
            p6.u("id");
            e3.l v1_0 = this.b;
            v1_0.e(p6, ((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p7).a);
            p6.u("speakerName");
            v1_0.e(p6, ((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p7).b);
            p6.u("startMs");
            e3.l v2_1 = this.c;
            v2_1.e(p6, Long.valueOf(((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p7).c));
            p6.u("endMs");
            v2_1.e(p6, Long.valueOf(((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p7).d));
            p6.u("text");
            v1_0.e(p6, ((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p7).e);
            p6.u("confidence");
            this.d.e(p6, Float.valueOf(((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p7).f));
            p6.u("needsReview");
            NullPointerException v5_2 = this.e;
            v5_2.e(p6, Boolean.valueOf(((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p7).g));
            p6.u("edited");
            v5_2.e(p6, Boolean.valueOf(((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p7).h));
            p6.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(39, "GeneratedJsonAdapter(TranscriptSegment)");
    }
}
