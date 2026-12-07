package com.yunke.aivoicerecorder.data.remote.dto;
public final class AiCheckResponseJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public volatile reflect.Constructor c;

    public AiCheckResponseJsonAdapter(e3.z p4)
    {
        z4.j.f("moshi", p4);
        this.a = V1.a.n(new String[] {"code", "message", "data"}));
        this.b = p4.b(String, l4.w.d, "code");
        return;
    }

    public final Object a(e3.p p9)
    {
        z4.j.f("reader", p9);
        p9.d();
        String v3_1 = 0;
        String v4_2 = 0;
        String v5_2 = 0;
        int v2 = -1;
        while (p9.v()) {
            Class v6_3 = p9.X(this.a);
            if (v6_3 == -1) {
                p9.Z();
                p9.f0();
            } else {
                if (v6_3 == null) {
                    v3_1 = ((String) this.b.a(p9));
                    v2 &= -2;
                } else {
                    if (v6_3 == 1) {
                        v4_2 = ((String) this.b.a(p9));
                        v2 &= -3;
                    } else {
                        if (v6_3 == 2) {
                            v5_2 = ((String) this.b.a(p9));
                            v2 &= -5;
                        }
                    }
                }
            }
        }
        p9.m();
        if (v2 != -8) {
            String v9_2 = this.c;
            if (v9_2 == null) {
                v9_2 = com.yunke.aivoicerecorder.data.remote.dto.AiCheckResponse.getDeclaredConstructor(new Class[] {String, String, String, Integer.TYPE, g3.e.c}));
                this.c = v9_2;
                z4.j.e("also(...)", v9_2);
            }
            com.yunke.aivoicerecorder.data.remote.dto.AiCheckResponse v8_4 = v9_2.newInstance(new Object[] {v3_1, v4_2, v5_2, Integer.valueOf(v2), 0}));
            z4.j.e("newInstance(...)", v8_4);
            return ((com.yunke.aivoicerecorder.data.remote.dto.AiCheckResponse) v8_4);
        } else {
            com.yunke.aivoicerecorder.data.remote.dto.AiCheckResponse v8_6 = new com.yunke.aivoicerecorder.data.remote.dto.AiCheckResponse;
            v8_6(v3_1, v4_2, v5_2);
            return v8_6;
        }
    }

    public final void e(e3.s p2, Object p3)
    {
        z4.j.f("writer", p2);
        if (((com.yunke.aivoicerecorder.data.remote.dto.AiCheckResponse) p3) == null) {
            NullPointerException v1_2 = new NullPointerException;
            v1_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v1_2;
        } else {
            p2.d();
            p2.u("code");
            NullPointerException v1_1 = this.b;
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.AiCheckResponse) p3).a);
            p2.u("message");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.AiCheckResponse) p3).b);
            p2.u("data");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.AiCheckResponse) p3).c);
            p2.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(37, "GeneratedJsonAdapter(AiCheckResponse)");
    }
}
