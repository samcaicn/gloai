package com.yunke.aivoicerecorder.data.remote;
public final class AiSharePageUrlDataJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public volatile reflect.Constructor c;

    public AiSharePageUrlDataJsonAdapter(e3.z p4)
    {
        z4.j.f("moshi", p4);
        this.a = V1.a.n(new String[] {"url"}));
        this.b = p4.b(String, l4.w.d, "url");
        return;
    }

    public final Object a(e3.p p7)
    {
        z4.j.f("reader", p7);
        p7.d();
        String v3_1 = 0;
        int v2_2 = -1;
        while (p7.v()) {
            Class v4_2 = p7.X(this.a);
            if (v4_2 == -1) {
                p7.Z();
                p7.f0();
            } else {
                if (v4_2 == null) {
                    v3_1 = ((String) this.b.a(p7));
                    v2_2 = -2;
                }
            }
        }
        p7.m();
        if (v2_2 != -2) {
            String v7_1 = this.c;
            if (v7_1 == null) {
                v7_1 = com.yunke.aivoicerecorder.data.remote.AiSharePageUrlData.getDeclaredConstructor(new Class[] {String, Integer.TYPE, g3.e.c}));
                this.c = v7_1;
                z4.j.e("also(...)", v7_1);
            }
            com.yunke.aivoicerecorder.data.remote.AiSharePageUrlData v6_4 = v7_1.newInstance(new Object[] {v3_1, Integer.valueOf(v2_2), 0}));
            z4.j.e("newInstance(...)", v6_4);
            return ((com.yunke.aivoicerecorder.data.remote.AiSharePageUrlData) v6_4);
        } else {
            com.yunke.aivoicerecorder.data.remote.AiSharePageUrlData v6_6 = new com.yunke.aivoicerecorder.data.remote.AiSharePageUrlData;
            v6_6(v3_1);
            return v6_6;
        }
    }

    public final void e(e3.s p2, Object p3)
    {
        z4.j.f("writer", p2);
        if (((com.yunke.aivoicerecorder.data.remote.AiSharePageUrlData) p3) == null) {
            NullPointerException v1_2 = new NullPointerException;
            v1_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v1_2;
        } else {
            p2.d();
            p2.u("url");
            this.b.e(p2, ((com.yunke.aivoicerecorder.data.remote.AiSharePageUrlData) p3).a);
            p2.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(40, "GeneratedJsonAdapter(AiSharePageUrlData)");
    }
}
