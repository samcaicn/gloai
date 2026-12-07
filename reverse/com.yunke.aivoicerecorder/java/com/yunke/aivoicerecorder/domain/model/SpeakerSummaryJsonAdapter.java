package com.yunke.aivoicerecorder.domain.model;
public final class SpeakerSummaryJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public volatile reflect.Constructor c;

    public SpeakerSummaryJsonAdapter(e3.z p4)
    {
        z4.j.f("moshi", p4);
        this.a = V1.a.n(new String[] {"name", "tag", "summary"}));
        this.b = p4.b(String, l4.w.d, "name");
        return;
    }

    public final Object a(e3.p p9)
    {
        z4.j.f("reader", p9);
        p9.d();
        String v3_0 = 0;
        String v4_0 = 0;
        String v5_0 = 0;
        int v2 = -1;
        while (p9.v()) {
            Class v6_3 = p9.X(this.a);
            if (v6_3 == -1) {
                p9.Z();
                p9.f0();
            } else {
                if (v6_3 == null) {
                    v3_0 = ((String) this.b.a(p9));
                    if (v3_0 == null) {
                        throw g3.e.j("name", "name", p9);
                    } else {
                        v2 &= -2;
                    }
                } else {
                    if (v6_3 == 1) {
                        v4_0 = ((String) this.b.a(p9));
                        if (v4_0 == null) {
                            throw g3.e.j("tag", "tag", p9);
                        } else {
                            v2 &= -3;
                        }
                    } else {
                        if (v6_3 == 2) {
                            v5_0 = ((String) this.b.a(p9));
                            if (v5_0 == null) {
                                throw g3.e.j("summary", "summary", p9);
                            } else {
                                v2 &= -5;
                            }
                        }
                    }
                }
            }
        }
        p9.m();
        if (v2 != -8) {
            String v9_2 = this.c;
            if (v9_2 == null) {
                v9_2 = com.yunke.aivoicerecorder.domain.model.SpeakerSummary.getDeclaredConstructor(new Class[] {String, String, String, Integer.TYPE, g3.e.c}));
                this.c = v9_2;
                z4.j.e("also(...)", v9_2);
            }
            G0.e v8_4 = v9_2.newInstance(new Object[] {v3_0, v4_0, v5_0, Integer.valueOf(v2), 0}));
            z4.j.e("newInstance(...)", v8_4);
            return ((com.yunke.aivoicerecorder.domain.model.SpeakerSummary) v8_4);
        } else {
            G0.e v8_6 = new com.yunke.aivoicerecorder.domain.model.SpeakerSummary;
            z4.j.d("null cannot be cast to non-null type kotlin.String", v3_0);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v4_0);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v5_0);
            v8_6(v3_0, v4_0, v5_0);
            return v8_6;
        }
    }

    public final void e(e3.s p2, Object p3)
    {
        z4.j.f("writer", p2);
        if (((com.yunke.aivoicerecorder.domain.model.SpeakerSummary) p3) == null) {
            NullPointerException v1_2 = new NullPointerException;
            v1_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v1_2;
        } else {
            p2.d();
            p2.u("name");
            NullPointerException v1_1 = this.b;
            v1_1.e(p2, ((com.yunke.aivoicerecorder.domain.model.SpeakerSummary) p3).a);
            p2.u("tag");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.domain.model.SpeakerSummary) p3).b);
            p2.u("summary");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.domain.model.SpeakerSummary) p3).c);
            p2.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(36, "GeneratedJsonAdapter(SpeakerSummary)");
    }
}
