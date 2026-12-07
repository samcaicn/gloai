package com.yunke.aivoicerecorder.domain.model;
public final class CustomerLinkJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public CustomerLinkJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"customerId", "relatedSummary", "sections"}));
        l4.w v4 = l4.w.d;
        this.b = p6.b(String, v4, "customerId");
        this.c = p6.b(String, v4, "relatedSummary");
        g3.c v0_4 = new reflect.Type[1];
        v0_4[0] = com.yunke.aivoicerecorder.domain.model.SummarySection;
        this.d = p6.b(e3.E.f(java.util.List, v0_4), v4, "sections");
        return;
    }

    public final Object a(e3.p p11)
    {
        z4.j.f("reader", p11);
        p11.d();
        String v3_0 = 0;
        String v4_0 = 0;
        java.util.List v5_0 = 0;
        int v2 = -1;
        while (p11.v()) {
            Class v6_4 = p11.X(this.a);
            if (v6_4 == -1) {
                p11.Z();
                p11.f0();
            } else {
                if (v6_4 == null) {
                    v3_0 = ((String) this.b.a(p11));
                    if (v3_0 == null) {
                        throw g3.e.j("customerId", "customerId", p11);
                    }
                } else {
                    if (v6_4 == 1) {
                        v4_0 = ((String) this.c.a(p11));
                        v2 &= -3;
                    } else {
                        if (v6_4 == 2) {
                            v5_0 = ((java.util.List) this.d.a(p11));
                            if (v5_0 == null) {
                                throw g3.e.j("sections", "sections", p11);
                            } else {
                                v2 &= -5;
                            }
                        }
                    }
                }
            }
        }
        p11.m();
        if (v2 != -7) {
            reflect.Constructor v1_1 = this.e;
            if (v1_1 == null) {
                v1_1 = com.yunke.aivoicerecorder.domain.model.CustomerLink.getDeclaredConstructor(new Class[] {String, String, java.util.List, Integer.TYPE, g3.e.c}));
                this.e = v1_1;
                z4.j.e("also(...)", v1_1);
            }
            if (v3_0 == null) {
                throw g3.e.e("customerId", "customerId", p11);
            } else {
                G0.e v10_5 = v1_1.newInstance(new Object[] {v3_0, v4_0, v5_0, Integer.valueOf(v2), 0}));
                z4.j.e("newInstance(...)", v10_5);
                return ((com.yunke.aivoicerecorder.domain.model.CustomerLink) v10_5);
            }
        } else {
            G0.e v10_7 = new com.yunke.aivoicerecorder.domain.model.CustomerLink;
            if (v3_0 == null) {
                throw g3.e.e("customerId", "customerId", p11);
            } else {
                z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.SummarySection>", v5_0);
                v10_7(v3_0, v4_0, v5_0);
                return v10_7;
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.domain.model.CustomerLink) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("customerId");
            this.b.e(p3, ((com.yunke.aivoicerecorder.domain.model.CustomerLink) p4).a);
            p3.u("relatedSummary");
            this.c.e(p3, ((com.yunke.aivoicerecorder.domain.model.CustomerLink) p4).b);
            p3.u("sections");
            this.d.e(p3, ((com.yunke.aivoicerecorder.domain.model.CustomerLink) p4).c);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(34, "GeneratedJsonAdapter(CustomerLink)");
    }
}
