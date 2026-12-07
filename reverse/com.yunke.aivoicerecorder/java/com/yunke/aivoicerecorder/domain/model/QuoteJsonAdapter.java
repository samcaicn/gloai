package com.yunke.aivoicerecorder.domain.model;
public final class QuoteJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public final e3.l e;
    public volatile reflect.Constructor f;

    public QuoteJsonAdapter(e3.z p7)
    {
        z4.j.f("moshi", p7);
        this.a = V1.a.n(new String[] {"text", "speakerName", "timeMs", "conflicting"}));
        l4.w v5 = l4.w.d;
        this.b = p7.b(String, v5, "text");
        this.c = p7.b(String, v5, "speakerName");
        this.d = p7.b(Long.TYPE, v5, "timeMs");
        this.e = p7.b(Boolean.TYPE, v5, "conflicting");
        return;
    }

    public final Object a(e3.p p18)
    {
        z4.j.f("reader", p18);
        p18.d();
        Boolean v8_1 = Boolean.FALSE;
        String v5_1 = 0;
        String v6_0 = 0;
        Long v7_1 = 0;
        int v2_0 = -1;
        while (p18.v()) {
            Object v3_10 = p18.X(this.a);
            if (v3_10 == -1) {
                p18.Z();
                p18.f0();
            } else {
                if (v3_10 == null) {
                    v5_1 = ((String) this.b.a(p18));
                    if (v5_1 == null) {
                        throw g3.e.j("text", "text", p18);
                    }
                } else {
                    if (v3_10 == 1) {
                        v6_0 = ((String) this.c.a(p18));
                        v2_0 &= -3;
                    } else {
                        if (v3_10 == 2) {
                            v7_1 = ((Long) this.d.a(p18));
                            if (v7_1 == null) {
                                throw g3.e.j("timeMs", "timeMs", p18);
                            }
                        } else {
                            if (v3_10 == 3) {
                                v8_1 = ((Boolean) this.e.a(p18));
                                if (v8_1 == null) {
                                    throw g3.e.j("conflicting", "conflicting", p18);
                                } else {
                                    v2_0 &= -9;
                                }
                            }
                        }
                    }
                }
            }
        }
        p18.m();
        if (v2_0 != -11) {
            reflect.Constructor v4_0 = this.f;
            if (v4_0 == null) {
                Class v13 = Long.TYPE;
                v4_0 = com.yunke.aivoicerecorder.domain.model.Quote.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.f = v4_0;
                z4.j.e("also(...)", v4_0);
            }
            if (v5_1 == null) {
                throw g3.e.e("text", "text", p18);
            } else {
                if (v7_1 == null) {
                    throw g3.e.e("timeMs", "timeMs", p18);
                } else {
                    Integer.valueOf(v2_0);
                    G0.e v0_8 = v4_0.newInstance(new Object[] {v5_1, 0}));
                    z4.j.e("newInstance(...)", v0_8);
                    return ((com.yunke.aivoicerecorder.domain.model.Quote) v0_8);
                }
            }
        } else {
            if (v5_1 == null) {
                throw g3.e.e("text", "text", p18);
            } else {
                if (v7_1 == null) {
                    throw g3.e.e("timeMs", "timeMs", p18);
                } else {
                    return new com.yunke.aivoicerecorder.domain.model.Quote(v5_1, v6_0, v7_1.longValue(), v8_1.booleanValue());
                }
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.domain.model.Quote) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("text");
            this.b.e(p3, ((com.yunke.aivoicerecorder.domain.model.Quote) p4).a);
            p3.u("speakerName");
            this.c.e(p3, ((com.yunke.aivoicerecorder.domain.model.Quote) p4).b);
            p3.u("timeMs");
            this.d.e(p3, Long.valueOf(((com.yunke.aivoicerecorder.domain.model.Quote) p4).c));
            p3.u("conflicting");
            this.e.e(p3, Boolean.valueOf(((com.yunke.aivoicerecorder.domain.model.Quote) p4).d));
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(27, "GeneratedJsonAdapter(Quote)");
    }
}
