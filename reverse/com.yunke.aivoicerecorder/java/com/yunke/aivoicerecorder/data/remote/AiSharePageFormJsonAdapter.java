package com.yunke.aivoicerecorder.data.remote;
public final class AiSharePageFormJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public final e3.l e;
    public volatile reflect.Constructor f;

    public AiSharePageFormJsonAdapter(e3.z p11)
    {
        z4.j.f("moshi", p11);
        int v3 = "startTime";
        String v5 = "source";
        String v7 = "audioUrl";
        this.a = V1.a.n(new String[] {"recordingId", "chapters"}));
        l4.w v2 = l4.w.d;
        this.b = p11.b(String, v2, "recordingId");
        this.c = p11.b(String, v2, "startTime");
        String v1_1 = new reflect.Type[1];
        v1_1[0] = com.yunke.aivoicerecorder.data.remote.AiShareSeg;
        this.d = p11.b(e3.E.f(java.util.List, v1_1), v2, "transcript");
        g3.c v0_8 = new reflect.Type[1];
        v0_8[0] = com.yunke.aivoicerecorder.data.remote.AiShareChapter;
        this.e = p11.b(e3.E.f(java.util.List, v0_8), v2, "chapters");
        return;
    }

    public final Object a(e3.p p27)
    {
        z4.j.f("reader", p27);
        p27.d();
        int v3 = -1;
        com.yunke.aivoicerecorder.data.remote.AiSharePageForm v4_2 = 0;
        String v5_1 = 0;
        String v6_1 = 0;
        String v7_0 = 0;
        String v8_0 = 0;
        String v9_0 = 0;
        String v10_1 = 0;
        String v11_1 = 0;
        java.util.List v12_1 = 0;
        while (p27.v()) {
            switch (p27.X(this.a)) {
                case -1:
                    p27.Z();
                    p27.f0();
                    break;
                case 0:
                    v4_2 = ((String) this.b.a(p27));
                    if (v4_2 == null) {
                        throw g3.e.j("recordingId", "recordingId", p27);
                    }
                    break;
                case 1:
                    v5_1 = ((String) this.b.a(p27));
                    if (v5_1 == null) {
                        throw g3.e.j("title", "title", p27);
                    }
                    break;
                case 2:
                    v6_1 = ((String) this.c.a(p27));
                    v3 &= -5;
                    break;
                case 3:
                    v7_0 = ((String) this.c.a(p27));
                    v3 &= -9;
                    break;
                case 4:
                    v8_0 = ((String) this.c.a(p27));
                    v3 &= -17;
                    break;
                case 5:
                    v9_0 = ((String) this.c.a(p27));
                    v3 &= -33;
                    break;
                case 6:
                    v10_1 = ((String) this.c.a(p27));
                    v3 &= -65;
                    break;
                case 7:
                    v11_1 = ((java.util.List) this.d.a(p27));
                    v3 &= -129;
                    break;
                case 8:
                    v12_1 = ((java.util.List) this.e.a(p27));
                    v3 &= -257;
                    break;
                default:
            }
        }
        p27.m();
        if (v3 != -509) {
            Integer v13_1 = v12_1;
            String v11_2 = v10_1;
            String v9_2 = v8_0;
            String v7_2 = v6_1;
            String v6_2 = v5_1;
            String v5_2 = v4_2;
            com.yunke.aivoicerecorder.data.remote.AiSharePageForm v4_3 = this.f;
            if (v4_3 == null) {
                Class v17 = String;
                Class v19 = String;
                Class v21 = String;
                Class v23 = java.util.List;
                v4_3 = com.yunke.aivoicerecorder.data.remote.AiSharePageForm.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.f = v4_3;
                z4.j.e("also(...)", v4_3);
            }
            G0.e v0_5 = v4_3;
            if (v5_2 == null) {
                throw g3.e.e("recordingId", "recordingId", p27);
            } else {
                if (v6_2 == null) {
                    throw g3.e.e("title", "title", p27);
                } else {
                    Integer.valueOf(v3);
                    String v6 = v7_2;
                    String v8 = v9_2;
                    String v10 = v11_2;
                    java.util.List v12 = v13_1;
                    G0.e v0_8 = v0_5.newInstance(new Object[] {v5_2, 0}));
                    z4.j.e("newInstance(...)", v0_8);
                    return ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) v0_8);
                }
            }
        } else {
            String v6_3 = v5_1;
            String v5_3 = v4_2;
            if (v5_3 == null) {
                throw g3.e.e("recordingId", "recordingId", p27);
            } else {
                if (v6_3 == null) {
                    throw g3.e.e("title", "title", p27);
                } else {
                    return new com.yunke.aivoicerecorder.data.remote.AiSharePageForm(v5_3, v6_3, v6_1, v7_0, v8_0, v9_0, v10_1, v11_1, v12_1);
                }
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p4) == null) {
            NullPointerException v2_1 = new NullPointerException;
            v2_1("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_1;
        } else {
            p3.d();
            p3.u("recordingId");
            java.util.List v1_0 = this.b;
            v1_0.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p4).a);
            p3.u("title");
            v1_0.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p4).b);
            p3.u("startTime");
            java.util.List v1_1 = this.c;
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p4).c);
            p3.u("duration");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p4).d);
            p3.u("source");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p4).e);
            p3.u("minutesUrl");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p4).f);
            p3.u("audioUrl");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p4).g);
            p3.u("transcript");
            this.d.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p4).h);
            p3.u("chapters");
            this.e.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p4).i);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(37, "GeneratedJsonAdapter(AiSharePageForm)");
    }
}
