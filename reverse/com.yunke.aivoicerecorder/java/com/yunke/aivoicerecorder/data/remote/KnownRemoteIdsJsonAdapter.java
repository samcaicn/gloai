package com.yunke.aivoicerecorder.data.remote;
public final class KnownRemoteIdsJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public KnownRemoteIdsJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"userId", "ids"}));
        l4.w v3 = l4.w.d;
        this.b = p6.b(String, v3, "userId");
        g3.c v0_3 = new reflect.Type[1];
        v0_3[0] = String;
        this.c = p6.b(e3.E.f(java.util.List, v0_3), v3, "ids");
        return;
    }

    public final Object a(e3.p p8)
    {
        z4.j.f("reader", p8);
        p8.d();
        String v3_0 = 0;
        java.util.List v4_2 = 0;
        int v2 = -1;
        while (p8.v()) {
            Class v5_2 = p8.X(this.a);
            if (v5_2 == -1) {
                p8.Z();
                p8.f0();
            } else {
                if (v5_2 == null) {
                    v3_0 = ((String) this.b.a(p8));
                    v2 &= -2;
                } else {
                    if (v5_2 == 1) {
                        v4_2 = ((java.util.List) this.c.a(p8));
                        if (v4_2 == null) {
                            throw g3.e.j("ids", "ids", p8);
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
                v8_2 = com.yunke.aivoicerecorder.data.remote.KnownRemoteIds.getDeclaredConstructor(new Class[] {String, java.util.List, Integer.TYPE, g3.e.c}));
                this.d = v8_2;
                z4.j.e("also(...)", v8_2);
            }
            G0.e v7_4 = v8_2.newInstance(new Object[] {v3_0, v4_2, Integer.valueOf(v2), 0}));
            z4.j.e("newInstance(...)", v7_4);
            return ((com.yunke.aivoicerecorder.data.remote.KnownRemoteIds) v7_4);
        } else {
            G0.e v7_6 = new com.yunke.aivoicerecorder.data.remote.KnownRemoteIds;
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v4_2);
            v7_6(v3_0, v4_2);
            return v7_6;
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.KnownRemoteIds) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("userId");
            this.b.e(p3, ((com.yunke.aivoicerecorder.data.remote.KnownRemoteIds) p4).a);
            p3.u("ids");
            this.c.e(p3, ((com.yunke.aivoicerecorder.data.remote.KnownRemoteIds) p4).b);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(36, "GeneratedJsonAdapter(KnownRemoteIds)");
    }
}
