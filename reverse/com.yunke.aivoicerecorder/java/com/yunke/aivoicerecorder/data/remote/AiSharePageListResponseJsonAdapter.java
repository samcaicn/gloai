package com.yunke.aivoicerecorder.data.remote;
public final class AiSharePageListResponseJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public AiSharePageListResponseJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"success", "message", "data"}));
        l4.w v4 = l4.w.d;
        this.b = p6.b(Boolean.TYPE, v4, "success");
        this.c = p6.b(String, v4, "message");
        g3.c v0_5 = new reflect.Type[1];
        v0_5[0] = com.yunke.aivoicerecorder.data.remote.AiSharePageItem;
        this.d = p6.b(e3.E.f(java.util.List, v0_5), v4, "data");
        return;
    }

    public final Object a(e3.p p10)
    {
        z4.j.f("reader", p10);
        String v0_1 = Boolean.FALSE;
        p10.d();
        String v4_0 = 0;
        java.util.List v5_0 = 0;
        int v3 = -1;
        while (p10.v()) {
            Class v6_3 = p10.X(this.a);
            if (v6_3 == -1) {
                p10.Z();
                p10.f0();
            } else {
                if (v6_3 == null) {
                    v0_1 = ((Boolean) this.b.a(p10));
                    if (v0_1 == null) {
                        throw g3.e.j("success", "success", p10);
                    } else {
                        v3 &= -2;
                    }
                } else {
                    if (v6_3 == 1) {
                        v4_0 = ((String) this.c.a(p10));
                        v3 &= -3;
                    } else {
                        if (v6_3 == 2) {
                            v5_0 = ((java.util.List) this.d.a(p10));
                            if (v5_0 == null) {
                                throw g3.e.j("data_", "data", p10);
                            } else {
                                v3 &= -5;
                            }
                        }
                    }
                }
            }
        }
        p10.m();
        if (v3 != -8) {
            String v10_2 = this.e;
            if (v10_2 == null) {
                v10_2 = com.yunke.aivoicerecorder.data.remote.AiSharePageListResponse.getDeclaredConstructor(new Class[] {Boolean.TYPE, String, java.util.List, Integer.TYPE, g3.e.c}));
                this.e = v10_2;
                z4.j.e("also(...)", v10_2);
            }
            G0.e v9_4 = v10_2.newInstance(new Object[] {v0_1, v4_0, v5_0, Integer.valueOf(v3), 0}));
            z4.j.e("newInstance(...)", v9_4);
            return ((com.yunke.aivoicerecorder.data.remote.AiSharePageListResponse) v9_4);
        } else {
            G0.e v9_6 = new com.yunke.aivoicerecorder.data.remote.AiSharePageListResponse;
            String v10_6 = v0_1.booleanValue();
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.data.remote.AiSharePageItem>", v5_0);
            v9_6(v10_6, v4_0, v5_0);
            return v9_6;
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.AiSharePageListResponse) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("success");
            this.b.e(p3, Boolean.valueOf(((com.yunke.aivoicerecorder.data.remote.AiSharePageListResponse) p4).a));
            p3.u("message");
            this.c.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiSharePageListResponse) p4).b);
            p3.u("data");
            this.d.e(p3, ((com.yunke.aivoicerecorder.data.remote.AiSharePageListResponse) p4).c);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(45, "GeneratedJsonAdapter(AiSharePageListResponse)");
    }
}
