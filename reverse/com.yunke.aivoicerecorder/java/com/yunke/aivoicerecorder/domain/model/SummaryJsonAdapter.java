package com.yunke.aivoicerecorder.domain.model;
public final class SummaryJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public final e3.l e;
    public volatile reflect.Constructor f;

    public SummaryJsonAdapter(e3.z p9)
    {
        z4.j.f("moshi", p9);
        this.a = V1.a.n(new String[] {"sceneTemplate", "sections", "keywords", "facts"}));
        l4.w v5 = l4.w.d;
        this.b = p9.b(y3.v, v5, "sceneTemplate");
        g3.c v4_2 = new reflect.Type[1];
        v4_2[0] = com.yunke.aivoicerecorder.domain.model.SummarySection;
        this.c = p9.b(e3.E.f(java.util.List, v4_2), v5, "sections");
        Class v0_3 = new reflect.Type[1];
        v0_3[0] = String;
        this.d = p9.b(e3.E.f(java.util.List, v0_3), v5, "keywords");
        this.e = p9.b(com.yunke.aivoicerecorder.domain.model.MinFacts, v5, "facts");
        return;
    }

    public final Object a(e3.p p18)
    {
        z4.j.f("reader", p18);
        p18.d();
        y3.v v4_0 = 0;
        java.util.List v5_0 = 0;
        java.util.List v6_0 = 0;
        com.yunke.aivoicerecorder.domain.model.MinFacts v7_0 = 0;
        int v2_0 = -1;
        while (p18.v()) {
            Integer v8_3 = p18.X(this.a);
            if (v8_3 == -1) {
                p18.Z();
                p18.f0();
            } else {
                if (v8_3 == null) {
                    v4_0 = ((y3.v) this.b.a(p18));
                    if (v4_0 == null) {
                        throw g3.e.j("sceneTemplate", "sceneTemplate", p18);
                    }
                } else {
                    if (v8_3 == 1) {
                        v5_0 = ((java.util.List) this.c.a(p18));
                        if (v5_0 == null) {
                            throw g3.e.j("sections", "sections", p18);
                        }
                    } else {
                        if (v8_3 == 2) {
                            v6_0 = ((java.util.List) this.d.a(p18));
                            if (v6_0 == null) {
                                throw g3.e.j("keywords", "keywords", p18);
                            } else {
                                v2_0 &= -5;
                            }
                        } else {
                            if (v8_3 == 3) {
                                v7_0 = ((com.yunke.aivoicerecorder.domain.model.MinFacts) this.e.a(p18));
                                v2_0 &= -9;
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
                v3_1 = com.yunke.aivoicerecorder.domain.model.Summary.getDeclaredConstructor(new Class[] {y3.v, g3.e.c}));
                this.f = v3_1;
                z4.j.e("also(...)", v3_1);
            }
            if (v4_0 == null) {
                throw g3.e.e("sceneTemplate", "sceneTemplate", p18);
            } else {
                if (v5_0 == null) {
                    throw g3.e.e("sections", "sections", p18);
                } else {
                    Integer.valueOf(v2_0);
                    G0.e v0_7 = v3_1.newInstance(new Object[] {v4_0, 0}));
                    z4.j.e("newInstance(...)", v0_7);
                    return ((com.yunke.aivoicerecorder.domain.model.Summary) v0_7);
                }
            }
        } else {
            if (v4_0 == null) {
                throw g3.e.e("sceneTemplate", "sceneTemplate", p18);
            } else {
                if (v5_0 == null) {
                    throw g3.e.e("sections", "sections", p18);
                } else {
                    z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v6_0);
                    return new com.yunke.aivoicerecorder.domain.model.Summary(v4_0, v5_0, v6_0, v7_0);
                }
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.domain.model.Summary) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("sceneTemplate");
            this.b.e(p3, ((com.yunke.aivoicerecorder.domain.model.Summary) p4).a);
            p3.u("sections");
            this.c.e(p3, ((com.yunke.aivoicerecorder.domain.model.Summary) p4).b);
            p3.u("keywords");
            this.d.e(p3, ((com.yunke.aivoicerecorder.domain.model.Summary) p4).c);
            p3.u("facts");
            this.e.e(p3, ((com.yunke.aivoicerecorder.domain.model.Summary) p4).d);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(29, "GeneratedJsonAdapter(Summary)");
    }
}
