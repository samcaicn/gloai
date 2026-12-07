package com.yunke.aivoicerecorder.data.remote;
public final class AiAckJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public AiAckJsonAdapter(e3.z p5)
    {
        z4.j.f("moshi", p5);
        this.a = V1.a.n(new String[] {"success", "message"}));
        l4.w v3 = l4.w.d;
        this.b = p5.b(Boolean.TYPE, v3, "success");
        this.c = p5.b(String, v3, "message");
        return;
    }

    public final Object a(e3.p p8)
    {
        z4.j.f("reader", p8);
        Boolean v0_1 = Boolean.FALSE;
        p8.d();
        String v4_0 = 0;
        int v3 = -1;
        while (p8.v()) {
            Class v5_2 = p8.X(this.a);
            if (v5_2 == -1) {
                p8.Z();
                p8.f0();
            } else {
                if (v5_2 == null) {
                    v0_1 = ((Boolean) this.b.a(p8));
                    if (v0_1 == null) {
                        throw g3.e.j("success", "success", p8);
                    } else {
                        v3 &= -2;
                    }
                } else {
                    if (v5_2 == 1) {
                        v4_0 = ((String) this.c.a(p8));
                        v3 &= -3;
                    }
                }
            }
        }
        p8.m();
        if (v3 != -4) {
            String v8_2 = this.d;
            if (v8_2 == null) {
                v8_2 = com.yunke.aivoicerecorder.data.remote.AiAck.getDeclaredConstructor(new Class[] {Boolean.TYPE, String, Integer.TYPE, g3.e.c}));
                this.d = v8_2;
                z4.j.e("also(...)", v8_2);
            }
            G0.e v7_4 = v8_2.newInstance(new Object[] {v0_1, v4_0, Integer.valueOf(v3), 0}));
            z4.j.e("newInstance(...)", v7_4);
            return ((com.yunke.aivoicerecorder.data.remote.AiAck) v7_4);
        } else {
            G0.e v7_6 = new com.yunke.aivoicerecorder.data.remote.AiAck;
            v7_6(v4_0, v0_1.booleanValue());
            return v7_6;
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.AiAck) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("success");
            this.b.e(p3, Boolean.valueOf(((com.yunke.aivoicerecorder.data.remote.AiAck) p4).a));
            p3.u("message");
            this.c.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiAck) p4).b);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(27, "GeneratedJsonAdapter(AiAck)");
    }
}
