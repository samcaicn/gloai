package com.yunke.aivoicerecorder.domain.model;
public final class ChapterJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;

    public ChapterJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"id", "title", "brief", "startMs", "durationMs"}));
        l4.w v2_0 = l4.w.d;
        this.b = p6.b(String, v2_0, "id");
        this.c = p6.b(Long.TYPE, v2_0, "startMs");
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
        String v4_0 = 0;
        while (p13.v()) {
            long v5_2 = p13.X(this.a);
            if (v5_2 == -1) {
                p13.Z();
                p13.f0();
            } else {
                e3.l v11_1 = this.b;
                if (v5_2 == 0) {
                    v2_0 = ((String) v11_1.a(p13));
                    if (v2_0 == null) {
                        throw g3.e.j("id", "id", p13);
                    }
                } else {
                    if (v5_2 == 1) {
                        v3_0 = ((String) v11_1.a(p13));
                        if (v3_0 == null) {
                            throw g3.e.j("title", "title", p13);
                        }
                    } else {
                        if (v5_2 == 2) {
                            v4_0 = ((String) v11_1.a(p13));
                            if (v4_0 == null) {
                                throw g3.e.j("brief", "brief", p13);
                            }
                        } else {
                            long v7_2 = this.c;
                            if (v5_2 == 3) {
                                v0_1 = ((Long) v7_2.a(p13));
                                if (v0_1 == null) {
                                    throw g3.e.j("startMs", "startMs", p13);
                                }
                            } else {
                                if (v5_2 == 4) {
                                    v1_1 = ((Long) v7_2.a(p13));
                                    if (v1_1 == null) {
                                        throw g3.e.j("durationMs", "durationMs", p13);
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
            throw g3.e.e("id", "id", p13);
        } else {
            if (v3_0 == null) {
                throw g3.e.e("title", "title", p13);
            } else {
                if (v4_0 == null) {
                    throw g3.e.e("brief", "brief", p13);
                } else {
                    if (v0_1 == null) {
                        throw g3.e.e("startMs", "startMs", p13);
                    } else {
                        long v5_0 = v0_1.longValue();
                        if (v12_1 == null) {
                            throw g3.e.e("durationMs", "durationMs", p13);
                        } else {
                            return new com.yunke.aivoicerecorder.domain.model.Chapter(v2_0, v3_0, v4_0, v5_0, v12_1.longValue());
                        }
                    }
                }
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.domain.model.Chapter) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("id");
            e3.l v1 = this.b;
            v1.e(p3, ((com.yunke.aivoicerecorder.domain.model.Chapter) p4).a);
            p3.u("title");
            v1.e(p3, ((com.yunke.aivoicerecorder.domain.model.Chapter) p4).b);
            p3.u("brief");
            v1.e(p3, ((com.yunke.aivoicerecorder.domain.model.Chapter) p4).c);
            p3.u("startMs");
            NullPointerException v2_1 = this.c;
            v2_1.e(p3, Long.valueOf(((com.yunke.aivoicerecorder.domain.model.Chapter) p4).d));
            p3.u("durationMs");
            v2_1.e(p3, Long.valueOf(((com.yunke.aivoicerecorder.domain.model.Chapter) p4).e));
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(29, "GeneratedJsonAdapter(Chapter)");
    }
}
