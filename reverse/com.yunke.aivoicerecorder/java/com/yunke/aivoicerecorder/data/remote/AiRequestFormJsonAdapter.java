package com.yunke.aivoicerecorder.data.remote;
public final class AiRequestFormJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public AiRequestFormJsonAdapter(e3.z p5)
    {
        z4.j.f("moshi", p5);
        this.a = V1.a.n(new String[] {"recordingId", "source", "callActionId"}));
        l4.w v3 = l4.w.d;
        this.b = p5.b(String, v3, "recordingId");
        this.c = p5.b(String, v3, "callActionId");
        return;
    }

    public final Object a(e3.p p11)
    {
        z4.j.f("reader", p11);
        p11.d();
        String v3_0 = 0;
        String v4_0 = 0;
        String v5_0 = 0;
        Class v2_0 = -1;
        while (p11.v()) {
            Class v6_4 = p11.X(this.a);
            if (v6_4 == -1) {
                p11.Z();
                p11.f0();
            } else {
                if (v6_4 == null) {
                    v3_0 = ((String) this.b.a(p11));
                    if (v3_0 == null) {
                        throw g3.e.j("recordingId", "recordingId", p11);
                    }
                } else {
                    if (v6_4 == 1) {
                        v4_0 = ((String) this.b.a(p11));
                        if (v4_0 == null) {
                            throw g3.e.j("source", "source", p11);
                        }
                    } else {
                        if (v6_4 == 2) {
                            v5_0 = ((String) this.c.a(p11));
                            v2_0 = -5;
                        }
                    }
                }
            }
        }
        p11.m();
        if (v2_0 != -5) {
            reflect.Constructor v1_0 = this.d;
            if (v1_0 == null) {
                v1_0 = com.yunke.aivoicerecorder.data.remote.AiRequestForm.getDeclaredConstructor(new Class[] {String, String, String, Integer.TYPE, g3.e.c}));
                this.d = v1_0;
                z4.j.e("also(...)", v1_0);
            }
            if (v3_0 == null) {
                throw g3.e.e("recordingId", "recordingId", p11);
            } else {
                if (v4_0 == null) {
                    throw g3.e.e("source", "source", p11);
                } else {
                    G0.e v10_6 = v1_0.newInstance(new Object[] {v3_0, v4_0, v5_0, Integer.valueOf(v2_0), 0}));
                    z4.j.e("newInstance(...)", v10_6);
                    return ((com.yunke.aivoicerecorder.data.remote.AiRequestForm) v10_6);
                }
            }
        } else {
            G0.e v10_8 = new com.yunke.aivoicerecorder.data.remote.AiRequestForm;
            if (v3_0 == null) {
                throw g3.e.e("recordingId", "recordingId", p11);
            } else {
                if (v4_0 == null) {
                    throw g3.e.e("source", "source", p11);
                } else {
                    v10_8(v3_0, v4_0, v5_0);
                    return v10_8;
                }
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.AiRequestForm) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("recordingId");
            e3.l v1 = this.b;
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiRequestForm) p4).a);
            p3.u("source");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiRequestForm) p4).b);
            p3.u("callActionId");
            this.c.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiRequestForm) p4).c);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(35, "GeneratedJsonAdapter(AiRequestForm)");
    }
}
