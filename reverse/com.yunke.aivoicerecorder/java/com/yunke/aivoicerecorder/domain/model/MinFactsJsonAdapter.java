package com.yunke.aivoicerecorder.domain.model;
public final class MinFactsJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public MinFactsJsonAdapter(e3.z p15)
    {
        z4.j.f("moshi", p15);
        int v3 = "discuss";
        String v5 = "did";
        String v7 = "topics";
        String v9 = "methods";
        String v11 = "clarify";
        this.a = V1.a.n(new String[] {"who", "concLine"}));
        l4.w v2 = l4.w.d;
        this.b = p15.b(String, v2, "who");
        g3.c v0_6 = new reflect.Type[1];
        v0_6[0] = String;
        this.c = p15.b(e3.E.f(java.util.List, v0_6), v2, "discuss");
        return;
    }

    public final Object a(e3.p p34)
    {
        z4.j.f("reader", p34);
        p34.d();
        reflect.Constructor v2_2 = 0;
        int v3 = -1;
        com.yunke.aivoicerecorder.domain.model.MinFacts v4_2 = 0;
        String v5_2 = 0;
        String v6_2 = 0;
        java.util.List v7_0 = 0;
        java.util.List v8_0 = 0;
        java.util.List v9_0 = 0;
        java.util.List v10_0 = 0;
        java.util.List v11_0 = 0;
        java.util.List v12_2 = 0;
        java.util.List v14_1 = 0;
        java.util.List v15_1 = 0;
        java.util.List v16_1 = 0;
        while (p34.v()) {
            switch (p34.X(this.a)) {
                case -1:
                    p34.Z();
                    p34.f0();
                    break;
                case 0:
                    v4_2 = ((String) this.b.a(p34));
                    v3 &= -2;
                    break;
                case 1:
                    v5_2 = ((String) this.b.a(p34));
                    v3 &= -3;
                    break;
                case 2:
                    v6_2 = ((java.util.List) this.c.a(p34));
                    if (v6_2 == null) {
                        throw g3.e.j("discuss", "discuss", p34);
                    } else {
                        v3 &= -5;
                    }
                    break;
                case 3:
                    v7_0 = ((java.util.List) this.c.a(p34));
                    if (v7_0 == null) {
                        throw g3.e.j("agreed", "agreed", p34);
                    } else {
                        v3 &= -9;
                    }
                    break;
                case 4:
                    v8_0 = ((java.util.List) this.c.a(p34));
                    if (v8_0 == null) {
                        throw g3.e.j("did", "did", p34);
                    } else {
                        v3 &= -17;
                    }
                    break;
                case 5:
                    v9_0 = ((java.util.List) this.c.a(p34));
                    if (v9_0 == null) {
                        throw g3.e.j("findings", "findings", p34);
                    } else {
                        v3 &= -33;
                    }
                    break;
                case 6:
                    v10_0 = ((java.util.List) this.c.a(p34));
                    if (v10_0 == null) {
                        throw g3.e.j("topics", "topics", p34);
                    } else {
                        v3 &= -65;
                    }
                    break;
                case 7:
                    v11_0 = ((java.util.List) this.c.a(p34));
                    if (v11_0 == null) {
                        throw g3.e.j("learn", "learn", p34);
                    } else {
                        v3 &= -129;
                    }
                    break;
                case 8:
                    v12_2 = ((String) this.b.a(p34));
                    v3 &= -257;
                    break;
                case 9:
                    v14_1 = ((java.util.List) this.c.a(p34));
                    if (v14_1 == null) {
                        throw g3.e.j("quotes", "quotes", p34);
                    } else {
                        v3 &= -513;
                    }
                    break;
                case 10:
                    v15_1 = ((java.util.List) this.c.a(p34));
                    if (v15_1 == null) {
                        throw g3.e.j("clarify", "clarify", p34);
                    } else {
                        v3 &= -1025;
                    }
                    break;
                case 11:
                    v2_2 = ((java.util.List) this.c.a(p34));
                    if (v2_2 == null) {
                        throw g3.e.j("kws", "kws", p34);
                    } else {
                        v3 &= -2049;
                    }
                    break;
                case 12:
                    v16_1 = ((String) this.b.a(p34));
                    v3 &= -4097;
                    break;
                default:
            }
        }
        p34.m();
        if (v3 != -8192) {
            String v1_2 = v5_2;
            Integer v17_0 = v16_1;
            String v5_3 = v4_2;
            reflect.Constructor v2_4 = this.d;
            if (v2_4 == null) {
                Class v20 = java.util.List;
                Class v22 = java.util.List;
                Class v24 = java.util.List;
                Class v26 = String;
                Class v28 = java.util.List;
                Class v30 = String;
                v2_4 = com.yunke.aivoicerecorder.domain.model.MinFacts.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.d = v2_4;
                z4.j.e("also(...)", v2_4);
            }
            Integer.valueOf(v3);
            java.util.List v14 = v15_1;
            java.util.List v16 = v17_0;
            String v5 = v1_2;
            com.yunke.aivoicerecorder.domain.model.MinFacts v0_22 = v2_4.newInstance(new Object[] {v5_3, 0}));
            z4.j.e("newInstance(...)", v0_22);
            return ((com.yunke.aivoicerecorder.domain.model.MinFacts) v0_22);
        } else {
            String v1_4 = v5_2;
            String v5_4 = v4_2;
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v6_2);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v7_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v8_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v9_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v10_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v11_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v14_1);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v15_1);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v2_2);
            return new com.yunke.aivoicerecorder.domain.model.MinFacts(v5_4, v1_4, v6_2, v7_0, v8_0, v9_0, v10_0, v11_0, v12_2, v14_1, v15_1, v2_2, v16_1);
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.domain.model.MinFacts) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("who");
            e3.l v1 = this.b;
            v1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).a);
            p3.u("leadStd");
            v1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).b);
            p3.u("discuss");
            NullPointerException v2_1 = this.c;
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).c);
            p3.u("agreed");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).d);
            p3.u("did");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).e);
            p3.u("findings");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).f);
            p3.u("topics");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).g);
            p3.u("learn");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).h);
            p3.u("methods");
            v1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).i);
            p3.u("quotes");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).j);
            p3.u("clarify");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).k);
            p3.u("kws");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).l);
            p3.u("concLine");
            v1.e(p3, ((com.yunke.aivoicerecorder.domain.model.MinFacts) p4).m);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(30, "GeneratedJsonAdapter(MinFacts)");
    }
}
