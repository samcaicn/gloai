package com.yunke.aivoicerecorder.domain.model;
public final class PhotoMarkJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;

    public PhotoMarkJsonAdapter(e3.z p5)
    {
        z4.j.f("moshi", p5);
        this.a = V1.a.n(new String[] {"id", "timeMs", "uri"}));
        l4.w v3 = l4.w.d;
        this.b = p5.b(String, v3, "id");
        this.c = p5.b(Long.TYPE, v3, "timeMs");
        return;
    }

    public final Object a(e3.p p9)
    {
        z4.j.f("reader", p9);
        p9.d();
        String v0_1 = 0;
        Long v1_0 = 0;
        String v2_0 = 0;
        while (p9.v()) {
            long v3_2 = p9.X(this.a);
            if (v3_2 == -1) {
                p9.Z();
                p9.f0();
            } else {
                e3.l v7_1 = this.b;
                if (v3_2 == 0) {
                    v0_1 = ((String) v7_1.a(p9));
                    if (v0_1 == null) {
                        throw g3.e.j("id", "id", p9);
                    }
                } else {
                    if (v3_2 == 1) {
                        v1_0 = ((Long) this.c.a(p9));
                        if (v1_0 == null) {
                            throw g3.e.j("timeMs", "timeMs", p9);
                        }
                    } else {
                        if (v3_2 == 2) {
                            v2_0 = ((String) v7_1.a(p9));
                            if (v2_0 == null) {
                                throw g3.e.j("uri", "uri", p9);
                            }
                        }
                    }
                }
            }
        }
        p9.m();
        G0.e v8_1 = new com.yunke.aivoicerecorder.domain.model.PhotoMark;
        if (v0_1 == null) {
            throw g3.e.e("id", "id", p9);
        } else {
            if (v1_0 == null) {
                throw g3.e.e("timeMs", "timeMs", p9);
            } else {
                long v3_0 = v1_0.longValue();
                if (v2_0 == null) {
                    throw g3.e.e("uri", "uri", p9);
                } else {
                    v8_1(v0_1, v2_0, v3_0);
                    return v8_1;
                }
            }
        }
    }

    public final void e(e3.s p5, Object p6)
    {
        z4.j.f("writer", p5);
        if (((com.yunke.aivoicerecorder.domain.model.PhotoMark) p6) == null) {
            NullPointerException v4_4 = new NullPointerException;
            v4_4("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v4_4;
        } else {
            p5.d();
            p5.u("id");
            e3.l v1 = this.b;
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.PhotoMark) p6).a);
            p5.u("timeMs");
            this.c.e(p5, Long.valueOf(((com.yunke.aivoicerecorder.domain.model.PhotoMark) p6).b));
            p5.u("uri");
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.PhotoMark) p6).c);
            p5.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(31, "GeneratedJsonAdapter(PhotoMark)");
    }
}
