package com.yunke.aivoicerecorder.domain.model;
public final class MeetDocJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public MeetDocJsonAdapter(e3.z p8)
    {
        z4.j.f("moshi", p8);
        this.a = V1.a.n(new String[] {"timeText", "people", "background", "sections", "decisions"}));
        l4.w v3_0 = l4.w.d;
        this.b = p8.b(String, v3_0, "timeText");
        g3.c v5_0 = new reflect.Type[1];
        v5_0[0] = String;
        this.c = p8.b(e3.E.f(java.util.List, v5_0), v3_0, "people");
        reflect.Type[] v1_2 = new reflect.Type[1];
        v1_2[0] = com.yunke.aivoicerecorder.domain.model.MeetSection;
        this.d = p8.b(e3.E.f(java.util.List, v1_2), v3_0, "sections");
        return;
    }

    public final Object a(e3.p p17)
    {
        z4.j.f("reader", p17);
        p17.d();
        String v4_2 = 0;
        java.util.List v5_1 = 0;
        String v6_1 = 0;
        java.util.List v7_0 = 0;
        java.util.List v8_0 = 0;
        int v2_0 = -1;
        while (p17.v()) {
            Integer v9_4 = p17.X(this.a);
            if (v9_4 == -1) {
                p17.Z();
                p17.f0();
            } else {
                if (v9_4 == null) {
                    v4_2 = ((String) this.b.a(p17));
                    if (v4_2 == null) {
                        throw g3.e.j("timeText", "timeText", p17);
                    } else {
                        v2_0 &= -2;
                    }
                } else {
                    if (v9_4 == 1) {
                        v5_1 = ((java.util.List) this.c.a(p17));
                        if (v5_1 == null) {
                            throw g3.e.j("people", "people", p17);
                        } else {
                            v2_0 &= -3;
                        }
                    } else {
                        if (v9_4 == 2) {
                            v6_1 = ((String) this.b.a(p17));
                            if (v6_1 == null) {
                                throw g3.e.j("background", "background", p17);
                            } else {
                                v2_0 &= -5;
                            }
                        } else {
                            if (v9_4 == 3) {
                                v7_0 = ((java.util.List) this.d.a(p17));
                                if (v7_0 == null) {
                                    throw g3.e.j("sections", "sections", p17);
                                } else {
                                    v2_0 &= -9;
                                }
                            } else {
                                if (v9_4 == 4) {
                                    v8_0 = ((java.util.List) this.c.a(p17));
                                    if (v8_0 == null) {
                                        throw g3.e.j("decisions", "decisions", p17);
                                    } else {
                                        v2_0 &= -17;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        p17.m();
        if (v2_0 != -32) {
            String v1_2 = this.e;
            if (v1_2 == null) {
                Class v11 = String;
                Class v13 = java.util.List;
                v1_2 = com.yunke.aivoicerecorder.domain.model.MeetDoc.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.e = v1_2;
                z4.j.e("also(...)", v1_2);
            }
            Integer.valueOf(v2_0);
            G0.e v0_9 = v1_2.newInstance(new Object[] {v4_2, 0}));
            z4.j.e("newInstance(...)", v0_9);
            return ((com.yunke.aivoicerecorder.domain.model.MeetDoc) v0_9);
        } else {
            z4.j.d("null cannot be cast to non-null type kotlin.String", v4_2);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v5_1);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v6_1);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.MeetSection>", v7_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v8_0);
            return new com.yunke.aivoicerecorder.domain.model.MeetDoc(v4_2, v5_1, v6_1, v7_0, v8_0);
        }
    }

    public final void e(e3.s p4, Object p5)
    {
        z4.j.f("writer", p4);
        if (((com.yunke.aivoicerecorder.domain.model.MeetDoc) p5) == null) {
            NullPointerException v3_4 = new NullPointerException;
            v3_4("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v3_4;
        } else {
            p4.d();
            p4.u("timeText");
            e3.l v1 = this.b;
            v1.e(p4, ((com.yunke.aivoicerecorder.domain.model.MeetDoc) p5).a);
            p4.u("people");
            e3.l v2 = this.c;
            v2.e(p4, ((com.yunke.aivoicerecorder.domain.model.MeetDoc) p5).b);
            p4.u("background");
            v1.e(p4, ((com.yunke.aivoicerecorder.domain.model.MeetDoc) p5).c);
            p4.u("sections");
            this.d.e(p4, ((com.yunke.aivoicerecorder.domain.model.MeetDoc) p5).d);
            p4.u("decisions");
            v2.e(p4, ((com.yunke.aivoicerecorder.domain.model.MeetDoc) p5).e);
            p4.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(29, "GeneratedJsonAdapter(MeetDoc)");
    }
}
