package com.yunke.aivoicerecorder.domain.model;
public final class KeyMarkJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;

    public KeyMarkJsonAdapter(e3.z p5)
    {
        z4.j.f("moshi", p5);
        this.a = V1.a.n(new String[] {"id", "timeMs"}));
        l4.w v3 = l4.w.d;
        this.b = p5.b(String, v3, "id");
        this.c = p5.b(Long.TYPE, v3, "timeMs");
        return;
    }

    public final Object a(e3.p p7)
    {
        z4.j.f("reader", p7);
        p7.d();
        String v0_1 = 0;
        Long v1_1 = 0;
        while (p7.v()) {
            int v2_1 = p7.X(this.a);
            if (v2_1 == -1) {
                p7.Z();
                p7.f0();
            } else {
                if (v2_1 == 0) {
                    v0_1 = ((String) this.b.a(p7));
                    if (v0_1 == null) {
                        throw g3.e.j("id", "id", p7);
                    }
                } else {
                    if (v2_1 == 1) {
                        v1_1 = ((Long) this.c.a(p7));
                        if (v1_1 == null) {
                            throw g3.e.j("timeMs", "timeMs", p7);
                        }
                    }
                }
            }
        }
        p7.m();
        G0.e v6_1 = new com.yunke.aivoicerecorder.domain.model.KeyMark;
        if (v0_1 == null) {
            throw g3.e.e("id", "id", p7);
        } else {
            if (v1_1 == null) {
                throw g3.e.e("timeMs", "timeMs", p7);
            } else {
                v6_1(v0_1, v1_1.longValue());
                return v6_1;
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.domain.model.KeyMark) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("id");
            this.b.e(p3, ((com.yunke.aivoicerecorder.domain.model.KeyMark) p4).a);
            p3.u("timeMs");
            this.c.e(p3, Long.valueOf(((com.yunke.aivoicerecorder.domain.model.KeyMark) p4).b));
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(29, "GeneratedJsonAdapter(KeyMark)");
    }
}
