package com.yunke.aivoicerecorder.data.remote;
public final class TranscriptArchiveSegJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;

    public TranscriptArchiveSegJsonAdapter(e3.z p5)
    {
        z4.j.f("moshi", p5);
        this.a = V1.a.n(new String[] {"speaker", "text", "startMs", "endMs"}));
        l4.w v2_0 = l4.w.d;
        this.b = p5.b(String, v2_0, "speaker");
        this.c = p5.b(Long.TYPE, v2_0, "startMs");
        return;
    }

    public final Object a(e3.p p11)
    {
        z4.j.f("reader", p11);
        p11.d();
        Long v0_1 = 0;
        Long v1_2 = 0;
        String v2_1 = 0;
        String v3_1 = 0;
        while (p11.v()) {
            long v4_2 = p11.X(this.a);
            if (v4_2 == -1) {
                p11.Z();
                p11.f0();
            } else {
                e3.l v9_1 = this.b;
                if (v4_2 == 0) {
                    v2_1 = ((String) v9_1.a(p11));
                    if (v2_1 == null) {
                        throw g3.e.j("speaker", "speaker", p11);
                    }
                } else {
                    if (v4_2 == 1) {
                        v3_1 = ((String) v9_1.a(p11));
                        if (v3_1 == null) {
                            throw g3.e.j("text", "text", p11);
                        }
                    } else {
                        long v6_2 = this.c;
                        if (v4_2 == 2) {
                            v0_1 = ((Long) v6_2.a(p11));
                            if (v0_1 == null) {
                                throw g3.e.j("startMs", "startMs", p11);
                            }
                        } else {
                            if (v4_2 == 3) {
                                v1_2 = ((Long) v6_2.a(p11));
                                if (v1_2 == null) {
                                    throw g3.e.j("endMs", "endMs", p11);
                                }
                            }
                        }
                    }
                }
            }
        }
        p11.m();
        G0.e v10_1 = v1_2;
        if (v2_1 == null) {
            throw g3.e.e("speaker", "speaker", p11);
        } else {
            if (v3_1 == null) {
                throw g3.e.e("text", "text", p11);
            } else {
                if (v0_1 == null) {
                    throw g3.e.e("startMs", "startMs", p11);
                } else {
                    long v4_0 = v0_1.longValue();
                    if (v10_1 == null) {
                        throw g3.e.e("endMs", "endMs", p11);
                    } else {
                        return new com.yunke.aivoicerecorder.data.remote.TranscriptArchiveSeg(v2_1, v3_1, v4_0, v10_1.longValue());
                    }
                }
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.TranscriptArchiveSeg) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("speaker");
            e3.l v1 = this.b;
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.TranscriptArchiveSeg) p4).a);
            p3.u("text");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.TranscriptArchiveSeg) p4).b);
            p3.u("startMs");
            NullPointerException v2_1 = this.c;
            v2_1.e(p3, Long.valueOf(((com.yunke.aivoicerecorder.data.remote.TranscriptArchiveSeg) p4).c));
            p3.u("endMs");
            v2_1.e(p3, Long.valueOf(((com.yunke.aivoicerecorder.data.remote.TranscriptArchiveSeg) p4).d));
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(42, "GeneratedJsonAdapter(TranscriptArchiveSeg)");
    }
}
