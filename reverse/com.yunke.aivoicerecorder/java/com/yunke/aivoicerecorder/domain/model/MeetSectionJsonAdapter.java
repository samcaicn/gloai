package com.yunke.aivoicerecorder.domain.model;
public final class MeetSectionJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public MeetSectionJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"title", "subs"}));
        l4.w v3 = l4.w.d;
        this.b = p6.b(String, v3, "title");
        g3.c v0_3 = new reflect.Type[1];
        v0_3[0] = com.yunke.aivoicerecorder.domain.model.MeetSub;
        this.c = p6.b(e3.E.f(java.util.List, v0_3), v3, "subs");
        return;
    }

    public final Object a(e3.p p8)
    {
        z4.j.f("reader", p8);
        p8.d();
        String v3_0 = 0;
        java.util.List v4_0 = 0;
        int v2 = -1;
        while (p8.v()) {
            Class v5_2 = p8.X(this.a);
            if (v5_2 == -1) {
                p8.Z();
                p8.f0();
            } else {
                if (v5_2 == null) {
                    v3_0 = ((String) this.b.a(p8));
                    if (v3_0 == null) {
                        throw g3.e.j("title", "title", p8);
                    } else {
                        v2 &= -2;
                    }
                } else {
                    if (v5_2 == 1) {
                        v4_0 = ((java.util.List) this.c.a(p8));
                        if (v4_0 == null) {
                            throw g3.e.j("subs", "subs", p8);
                        } else {
                            v2 &= -3;
                        }
                    }
                }
            }
        }
        p8.m();
        if (v2 != -4) {
            String v8_2 = this.d;
            if (v8_2 == null) {
                v8_2 = com.yunke.aivoicerecorder.domain.model.MeetSection.getDeclaredConstructor(new Class[] {String, java.util.List, Integer.TYPE, g3.e.c}));
                this.d = v8_2;
                z4.j.e("also(...)", v8_2);
            }
            G0.e v7_4 = v8_2.newInstance(new Object[] {v3_0, v4_0, Integer.valueOf(v2), 0}));
            z4.j.e("newInstance(...)", v7_4);
            return ((com.yunke.aivoicerecorder.domain.model.MeetSection) v7_4);
        } else {
            G0.e v7_6 = new com.yunke.aivoicerecorder.domain.model.MeetSection;
            z4.j.d("null cannot be cast to non-null type kotlin.String", v3_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.MeetSub>", v4_0);
            v7_6(v3_0, v4_0);
            return v7_6;
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.domain.model.MeetSection) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("title");
            this.b.e(p3, ((com.yunke.aivoicerecorder.domain.model.MeetSection) p4).a);
            p3.u("subs");
            this.c.e(p3, ((com.yunke.aivoicerecorder.domain.model.MeetSection) p4).b);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(33, "GeneratedJsonAdapter(MeetSection)");
    }
}
