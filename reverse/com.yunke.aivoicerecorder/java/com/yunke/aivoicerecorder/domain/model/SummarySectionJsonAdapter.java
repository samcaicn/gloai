package com.yunke.aivoicerecorder.domain.model;
public final class SummarySectionJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public final e3.l e;
    public volatile reflect.Constructor f;

    public SummarySectionJsonAdapter(e3.z p8)
    {
        z4.j.f("moshi", p8);
        this.a = V1.a.n(new String[] {"type", "title", "items", "quotes"}));
        l4.w v5 = l4.w.d;
        this.b = p8.b(y3.w, v5, "type");
        this.c = p8.b(String, v5, "title");
        g3.c v4_2 = new reflect.Type[1];
        v4_2[0] = String;
        this.d = p8.b(e3.E.f(java.util.List, v4_2), v5, "items");
        reflect.Type[] v1_2 = new reflect.Type[1];
        v1_2[0] = com.yunke.aivoicerecorder.domain.model.Quote;
        this.e = p8.b(e3.E.f(java.util.List, v1_2), v5, "quotes");
        return;
    }

    public final Object a(e3.p p18)
    {
        z4.j.f("reader", p18);
        p18.d();
        y3.w v4_0 = 0;
        String v5_0 = 0;
        java.util.List v6_0 = 0;
        java.util.List v7_0 = 0;
        int v2_0 = -1;
        while (p18.v()) {
            Integer v8_3 = p18.X(this.a);
            if (v8_3 == -1) {
                p18.Z();
                p18.f0();
            } else {
                if (v8_3 == null) {
                    v4_0 = ((y3.w) this.b.a(p18));
                    if (v4_0 == null) {
                        throw g3.e.j("type", "type", p18);
                    }
                } else {
                    if (v8_3 == 1) {
                        v5_0 = ((String) this.c.a(p18));
                        if (v5_0 == null) {
                            throw g3.e.j("title", "title", p18);
                        }
                    } else {
                        if (v8_3 == 2) {
                            v6_0 = ((java.util.List) this.d.a(p18));
                            if (v6_0 == null) {
                                throw g3.e.j("items", "items", p18);
                            } else {
                                v2_0 &= -5;
                            }
                        } else {
                            if (v8_3 == 3) {
                                v7_0 = ((java.util.List) this.e.a(p18));
                                if (v7_0 == null) {
                                    throw g3.e.j("quotes", "quotes", p18);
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
        if (v2_0 != -13) {
            reflect.Constructor v3_1 = this.f;
            if (v3_1 == null) {
                Class v13 = java.util.List;
                v3_1 = com.yunke.aivoicerecorder.domain.model.SummarySection.getDeclaredConstructor(new Class[] {y3.w, g3.e.c}));
                this.f = v3_1;
                z4.j.e("also(...)", v3_1);
            }
            if (v4_0 == null) {
                throw g3.e.e("type", "type", p18);
            } else {
                if (v5_0 == null) {
                    throw g3.e.e("title", "title", p18);
                } else {
                    Integer.valueOf(v2_0);
                    G0.e v0_9 = v3_1.newInstance(new Object[] {v4_0, 0}));
                    z4.j.e("newInstance(...)", v0_9);
                    return ((com.yunke.aivoicerecorder.domain.model.SummarySection) v0_9);
                }
            }
        } else {
            if (v4_0 == null) {
                throw g3.e.e("type", "type", p18);
            } else {
                if (v5_0 == null) {
                    throw g3.e.e("title", "title", p18);
                } else {
                    z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v6_0);
                    z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.Quote>", v7_0);
                    return new com.yunke.aivoicerecorder.domain.model.SummarySection(v4_0, v5_0, v6_0, v7_0);
                }
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.domain.model.SummarySection) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("type");
            this.b.e(p3, ((com.yunke.aivoicerecorder.domain.model.SummarySection) p4).a);
            p3.u("title");
            this.c.e(p3, ((com.yunke.aivoicerecorder.domain.model.SummarySection) p4).b);
            p3.u("items");
            this.d.e(p3, ((com.yunke.aivoicerecorder.domain.model.SummarySection) p4).c);
            p3.u("quotes");
            this.e.e(p3, ((com.yunke.aivoicerecorder.domain.model.SummarySection) p4).d);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(36, "GeneratedJsonAdapter(SummarySection)");
    }
}
