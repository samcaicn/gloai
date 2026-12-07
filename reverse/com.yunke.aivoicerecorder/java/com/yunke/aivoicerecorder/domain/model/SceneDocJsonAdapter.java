package com.yunke.aivoicerecorder.domain.model;
public final class SceneDocJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public final e3.l e;
    public volatile reflect.Constructor f;

    public SceneDocJsonAdapter(e3.z p9)
    {
        z4.j.f("moshi", p9);
        Class v3 = "points";
        String v5 = "unres";
        this.a = V1.a.n(new String[] {"oneliner", "speakers"}));
        l4.w v2 = l4.w.d;
        this.b = p9.b(String, v2, "oneliner");
        Class v3_0 = new reflect.Type[1];
        v3_0[0] = String;
        this.c = p9.b(e3.E.f(java.util.List, v3_0), v2, "points");
        Class v3_3 = new reflect.Type[1];
        v3_3[0] = com.yunke.aivoicerecorder.domain.model.SceneQuote;
        this.d = p9.b(e3.E.f(java.util.List, v3_3), v2, "quotes");
        g3.c v0_6 = new reflect.Type[1];
        v0_6[0] = com.yunke.aivoicerecorder.domain.model.SpeakerSummary;
        this.e = p9.b(e3.E.f(java.util.List, v0_6), v2, "speakers");
        return;
    }

    public final Object a(e3.p p21)
    {
        z4.j.f("reader", p21);
        p21.d();
        int v3 = -1;
        com.yunke.aivoicerecorder.domain.model.SceneDoc v4_1 = 0;
        String v5_1 = 0;
        String v6_1 = 0;
        java.util.List v7_0 = 0;
        java.util.List v8_1 = 0;
        java.util.List v9_0 = 0;
        java.util.List v10_0 = 0;
        while (p21.v()) {
            switch (p21.X(this.a)) {
                case -1:
                    p21.Z();
                    p21.f0();
                    break;
                case 0:
                    v4_1 = ((String) this.b.a(p21));
                    if (v4_1 == null) {
                        throw g3.e.j("oneliner", "oneliner", p21);
                    } else {
                        v3 &= -2;
                    }
                    break;
                case 1:
                    v5_1 = ((String) this.b.a(p21));
                    if (v5_1 == null) {
                        throw g3.e.j("overview", "overview", p21);
                    } else {
                        v3 &= -3;
                    }
                    break;
                case 2:
                    v6_1 = ((java.util.List) this.c.a(p21));
                    if (v6_1 == null) {
                        throw g3.e.j("points", "points", p21);
                    } else {
                        v3 &= -5;
                    }
                    break;
                case 3:
                    v7_0 = ((java.util.List) this.c.a(p21));
                    if (v7_0 == null) {
                        throw g3.e.j("consensus", "consensus", p21);
                    } else {
                        v3 &= -9;
                    }
                    break;
                case 4:
                    v8_1 = ((java.util.List) this.c.a(p21));
                    if (v8_1 == null) {
                        throw g3.e.j("unres", "unres", p21);
                    } else {
                        v3 &= -17;
                    }
                    break;
                case 5:
                    v9_0 = ((java.util.List) this.d.a(p21));
                    if (v9_0 == null) {
                        throw g3.e.j("quotes", "quotes", p21);
                    } else {
                        v3 &= -33;
                    }
                    break;
                case 6:
                    v10_0 = ((java.util.List) this.e.a(p21));
                    if (v10_0 == null) {
                        throw g3.e.j("speakers", "speakers", p21);
                    } else {
                        v3 &= -65;
                    }
                    break;
                default:
            }
        }
        p21.m();
        if (v3 != -128) {
            String v1_2 = this.f;
            if (v1_2 == null) {
                Class v13 = java.util.List;
                Class v15 = java.util.List;
                Class v17 = java.util.List;
                v1_2 = com.yunke.aivoicerecorder.domain.model.SceneDoc.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.f = v1_2;
                z4.j.e("also(...)", v1_2);
            }
            Integer.valueOf(v3);
            com.yunke.aivoicerecorder.domain.model.SceneDoc v0_13 = v1_2.newInstance(new Object[] {v4_1, 0}));
            z4.j.e("newInstance(...)", v0_13);
            return ((com.yunke.aivoicerecorder.domain.model.SceneDoc) v0_13);
        } else {
            z4.j.d("null cannot be cast to non-null type kotlin.String", v4_1);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v5_1);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v6_1);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v7_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v8_1);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.SceneQuote>", v9_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.SpeakerSummary>", v10_0);
            return new com.yunke.aivoicerecorder.domain.model.SceneDoc(v4_1, v5_1, v6_1, v7_0, v8_1, v9_0, v10_0);
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.domain.model.SceneDoc) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("oneliner");
            java.util.List v1_0 = this.b;
            v1_0.e(p3, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p4).a);
            p3.u("overview");
            v1_0.e(p3, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p4).b);
            p3.u("points");
            java.util.List v1_1 = this.c;
            v1_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p4).c);
            p3.u("consensus");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p4).d);
            p3.u("unres");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p4).e);
            p3.u("quotes");
            this.d.e(p3, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p4).f);
            p3.u("speakers");
            this.e.e(p3, ((com.yunke.aivoicerecorder.domain.model.SceneDoc) p4).g);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(30, "GeneratedJsonAdapter(SceneDoc)");
    }
}
