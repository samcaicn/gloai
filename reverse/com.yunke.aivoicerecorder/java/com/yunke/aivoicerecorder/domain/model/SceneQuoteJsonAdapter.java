package com.yunke.aivoicerecorder.domain.model;
public final class SceneQuoteJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public SceneQuoteJsonAdapter(e3.z p5)
    {
        z4.j.f("moshi", p5);
        this.a = V1.a.n(new String[] {"speakerName", "timeMs", "text"}));
        l4.w v3 = l4.w.d;
        this.b = p5.b(String, v3, "speakerName");
        this.c = p5.b(Long.TYPE, v3, "timeMs");
        return;
    }

    public final Object a(e3.p p9)
    {
        z4.j.f("reader", p9);
        Long v0_2 = Long.valueOf(0);
        p9.d();
        String v4_2 = 0;
        String v5_2 = 0;
        int v3 = -1;
        while (p9.v()) {
            Class v6_3 = p9.X(this.a);
            if (v6_3 == -1) {
                p9.Z();
                p9.f0();
            } else {
                if (v6_3 == null) {
                    v4_2 = ((String) this.b.a(p9));
                    if (v4_2 == null) {
                        throw g3.e.j("speakerName", "speakerName", p9);
                    } else {
                        v3 &= -2;
                    }
                } else {
                    if (v6_3 == 1) {
                        v0_2 = ((Long) this.c.a(p9));
                        if (v0_2 == null) {
                            throw g3.e.j("timeMs", "timeMs", p9);
                        } else {
                            v3 &= -3;
                        }
                    } else {
                        if (v6_3 == 2) {
                            v5_2 = ((String) this.b.a(p9));
                            if (v5_2 == null) {
                                throw g3.e.j("text", "text", p9);
                            } else {
                                v3 &= -5;
                            }
                        }
                    }
                }
            }
        }
        p9.m();
        if (v3 != -8) {
            String v9_2 = this.d;
            if (v9_2 == null) {
                v9_2 = com.yunke.aivoicerecorder.domain.model.SceneQuote.getDeclaredConstructor(new Class[] {String, Long.TYPE, String, Integer.TYPE, g3.e.c}));
                this.d = v9_2;
                z4.j.e("also(...)", v9_2);
            }
            G0.e v8_4 = v9_2.newInstance(new Object[] {v4_2, v0_2, v5_2, Integer.valueOf(v3), 0}));
            z4.j.e("newInstance(...)", v8_4);
            return ((com.yunke.aivoicerecorder.domain.model.SceneQuote) v8_4);
        } else {
            G0.e v8_6 = new com.yunke.aivoicerecorder.domain.model.SceneQuote;
            z4.j.d("null cannot be cast to non-null type kotlin.String", v4_2);
            Long v0_3 = v0_2.longValue();
            z4.j.d("null cannot be cast to non-null type kotlin.String", v5_2);
            v8_6(v4_2, v5_2, v0_3);
            return v8_6;
        }
    }

    public final void e(e3.s p5, Object p6)
    {
        z4.j.f("writer", p5);
        if (((com.yunke.aivoicerecorder.domain.model.SceneQuote) p6) == null) {
            NullPointerException v4_4 = new NullPointerException;
            v4_4("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v4_4;
        } else {
            p5.d();
            p5.u("speakerName");
            e3.l v1 = this.b;
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.SceneQuote) p6).a);
            p5.u("timeMs");
            this.c.e(p5, Long.valueOf(((com.yunke.aivoicerecorder.domain.model.SceneQuote) p6).b));
            p5.u("text");
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.SceneQuote) p6).c);
            p5.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(32, "GeneratedJsonAdapter(SceneQuote)");
    }
}
