package com.yunke.aivoicerecorder.data.remote;
public final class AiShareChapterJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;

    public AiShareChapterJsonAdapter(e3.z p4)
    {
        z4.j.f("moshi", p4);
        this.a = V1.a.n(new String[] {"time", "title"}));
        this.b = p4.b(String, l4.w.d, "time");
        return;
    }

    public final Object a(e3.p p7)
    {
        z4.j.f("reader", p7);
        p7.d();
        String v0_1 = 0;
        String v1_0 = 0;
        while (p7.v()) {
            int v2_1 = p7.X(this.a);
            if (v2_1 == -1) {
                p7.Z();
                p7.f0();
            } else {
                e3.l v5_1 = this.b;
                if (v2_1 == 0) {
                    v0_1 = ((String) v5_1.a(p7));
                    if (v0_1 == null) {
                        throw g3.e.j("time", "time", p7);
                    }
                } else {
                    if (v2_1 == 1) {
                        v1_0 = ((String) v5_1.a(p7));
                        if (v1_0 == null) {
                            throw g3.e.j("title", "title", p7);
                        }
                    }
                }
            }
        }
        p7.m();
        G0.e v6_1 = new com.yunke.aivoicerecorder.data.remote.AiShareChapter;
        if (v0_1 == null) {
            throw g3.e.e("time", "time", p7);
        } else {
            if (v1_0 == null) {
                throw g3.e.e("title", "title", p7);
            } else {
                v6_1(v0_1, v1_0);
                return v6_1;
            }
        }
    }

    public final void e(e3.s p2, Object p3)
    {
        z4.j.f("writer", p2);
        if (((com.yunke.aivoicerecorder.data.remote.AiShareChapter) p3) == null) {
            NullPointerException v1_2 = new NullPointerException;
            v1_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v1_2;
        } else {
            p2.d();
            p2.u("time");
            NullPointerException v1_1 = this.b;
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.AiShareChapter) p3).a);
            p2.u("title");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.AiShareChapter) p3).b);
            p2.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(36, "GeneratedJsonAdapter(AiShareChapter)");
    }
}
