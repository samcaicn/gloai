package com.yunke.aivoicerecorder.data.remote;
public final class AiShareSegJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;

    public AiShareSegJsonAdapter(e3.z p4)
    {
        z4.j.f("moshi", p4);
        this.a = V1.a.n(new String[] {"speaker", "time", "text"}));
        this.b = p4.b(String, l4.w.d, "speaker");
        return;
    }

    public final Object a(e3.p p9)
    {
        z4.j.f("reader", p9);
        p9.d();
        String v0_1 = 0;
        String v1_0 = 0;
        String v2_0 = 0;
        while (p9.v()) {
            int v3_1 = p9.X(this.a);
            if (v3_1 == -1) {
                p9.Z();
                p9.f0();
            } else {
                e3.l v7_1 = this.b;
                if (v3_1 == 0) {
                    v0_1 = ((String) v7_1.a(p9));
                    if (v0_1 == null) {
                        throw g3.e.j("speaker", "speaker", p9);
                    }
                } else {
                    if (v3_1 == 1) {
                        v1_0 = ((String) v7_1.a(p9));
                        if (v1_0 == null) {
                            throw g3.e.j("time", "time", p9);
                        }
                    } else {
                        if (v3_1 == 2) {
                            v2_0 = ((String) v7_1.a(p9));
                            if (v2_0 == null) {
                                throw g3.e.j("text", "text", p9);
                            }
                        }
                    }
                }
            }
        }
        p9.m();
        G0.e v8_1 = new com.yunke.aivoicerecorder.data.remote.AiShareSeg;
        if (v0_1 == null) {
            throw g3.e.e("speaker", "speaker", p9);
        } else {
            if (v1_0 == null) {
                throw g3.e.e("time", "time", p9);
            } else {
                if (v2_0 == null) {
                    throw g3.e.e("text", "text", p9);
                } else {
                    v8_1(v0_1, v1_0, v2_0);
                    return v8_1;
                }
            }
        }
    }

    public final void e(e3.s p2, Object p3)
    {
        z4.j.f("writer", p2);
        if (((com.yunke.aivoicerecorder.data.remote.AiShareSeg) p3) == null) {
            NullPointerException v1_2 = new NullPointerException;
            v1_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v1_2;
        } else {
            p2.d();
            p2.u("speaker");
            NullPointerException v1_1 = this.b;
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.AiShareSeg) p3).a);
            p2.u("time");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.AiShareSeg) p3).b);
            p2.u("text");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.AiShareSeg) p3).c);
            p2.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(32, "GeneratedJsonAdapter(AiShareSeg)");
    }
}
