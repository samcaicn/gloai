package com.yunke.aivoicerecorder.data.remote.dto;
public final class CallAsrResponseJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public CallAsrResponseJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"success", "message", "data"}));
        l4.w v4 = l4.w.d;
        this.b = p6.b(Boolean, v4, "success");
        this.c = p6.b(String, v4, "message");
        this.d = p6.b(com.yunke.aivoicerecorder.data.remote.dto.CallAsrData, v4, "data");
        return;
    }

    public final Object a(e3.p p10)
    {
        z4.j.f("reader", p10);
        p10.d();
        Boolean v3_0 = 0;
        String v4_2 = 0;
        com.yunke.aivoicerecorder.data.remote.dto.CallAsrData v5_2 = 0;
        int v2 = -1;
        while (p10.v()) {
            Class v6_3 = p10.X(this.a);
            if (v6_3 == -1) {
                p10.Z();
                p10.f0();
            } else {
                if (v6_3 == null) {
                    v3_0 = ((Boolean) this.b.a(p10));
                    v2 &= -2;
                } else {
                    if (v6_3 == 1) {
                        v4_2 = ((String) this.c.a(p10));
                        v2 &= -3;
                    } else {
                        if (v6_3 == 2) {
                            v5_2 = ((com.yunke.aivoicerecorder.data.remote.dto.CallAsrData) this.d.a(p10));
                            v2 &= -5;
                        }
                    }
                }
            }
        }
        p10.m();
        if (v2 != -8) {
            String v10_2 = this.e;
            if (v10_2 == null) {
                v10_2 = com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse.getDeclaredConstructor(new Class[] {Boolean, String, com.yunke.aivoicerecorder.data.remote.dto.CallAsrData, Integer.TYPE, g3.e.c}));
                this.e = v10_2;
                z4.j.e("also(...)", v10_2);
            }
            com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse v9_4 = v10_2.newInstance(new Object[] {v3_0, v4_2, v5_2, Integer.valueOf(v2), 0}));
            z4.j.e("newInstance(...)", v9_4);
            return ((com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse) v9_4);
        } else {
            com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse v9_6 = new com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse;
            v9_6(v3_0, v4_2, v5_2);
            return v9_6;
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("success");
            this.b.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse) p4).a);
            p3.u("message");
            this.c.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse) p4).b);
            p3.u("data");
            this.d.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallAsrResponse) p4).c);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(37, "GeneratedJsonAdapter(CallAsrResponse)");
    }
}
