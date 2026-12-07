package com.yunke.aivoicerecorder.data.remote;
public final class AiChaptersStatusDataJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public AiChaptersStatusDataJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"status", "taskId", "failReason", "chapters"}));
        l4.w v4 = l4.w.d;
        this.b = p6.b(String, v4, "status");
        this.c = p6.b(Long, v4, "taskId");
        g3.c v0_5 = new reflect.Type[1];
        v0_5[0] = com.yunke.aivoicerecorder.data.remote.AiChapterDto;
        this.d = p6.b(e3.E.f(java.util.List, v0_5), v4, "chapters");
        return;
    }

    public final Object a(e3.p p13)
    {
        z4.j.f("reader", p13);
        p13.d();
        String v2_0 = 0;
        Long v3_0 = 0;
        String v4_2 = 0;
        java.util.List v5_2 = 0;
        int v0_2 = -1;
        while (p13.v()) {
            Integer v6_3 = p13.X(this.a);
            if (v6_3 == -1) {
                p13.Z();
                p13.f0();
            } else {
                if (v6_3 == null) {
                    v2_0 = ((String) this.b.a(p13));
                    v0_2 &= -2;
                } else {
                    if (v6_3 == 1) {
                        v3_0 = ((Long) this.c.a(p13));
                        v0_2 &= -3;
                    } else {
                        if (v6_3 == 2) {
                            v4_2 = ((String) this.b.a(p13));
                            v0_2 &= -5;
                        } else {
                            if (v6_3 == 3) {
                                v5_2 = ((java.util.List) this.d.a(p13));
                                v0_2 &= -9;
                            }
                        }
                    }
                }
            }
        }
        p13.m();
        if (v0_2 != -16) {
            String v13_2 = this.e;
            if (v13_2 == null) {
                Class v8 = String;
                v13_2 = com.yunke.aivoicerecorder.data.remote.AiChaptersStatusData.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.e = v13_2;
                z4.j.e("also(...)", v13_2);
            }
            Integer.valueOf(v0_2);
            com.yunke.aivoicerecorder.data.remote.AiChaptersStatusData v12_3 = v13_2.newInstance(new Object[] {v2_0, 0}));
            z4.j.e("newInstance(...)", v12_3);
            return ((com.yunke.aivoicerecorder.data.remote.AiChaptersStatusData) v12_3);
        } else {
            com.yunke.aivoicerecorder.data.remote.AiChaptersStatusData v12_5 = new com.yunke.aivoicerecorder.data.remote.AiChaptersStatusData;
            v12_5(v2_0, v3_0, v4_2, v5_2);
            return v12_5;
        }
    }

    public final void e(e3.s p4, Object p5)
    {
        z4.j.f("writer", p4);
        if (((com.yunke.aivoicerecorder.data.remote.AiChaptersStatusData) p5) == null) {
            NullPointerException v3_2 = new NullPointerException;
            v3_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v3_2;
        } else {
            p4.d();
            p4.u("status");
            e3.l v1 = this.b;
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.AiChaptersStatusData) p5).a);
            p4.u("taskId");
            this.c.e(p4, ((com.yunke.aivoicerecorder.data.remote.AiChaptersStatusData) p5).b);
            p4.u("failReason");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.AiChaptersStatusData) p5).c);
            p4.u("chapters");
            this.d.e(p4, ((com.yunke.aivoicerecorder.data.remote.AiChaptersStatusData) p5).d);
            p4.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(42, "GeneratedJsonAdapter(AiChaptersStatusData)");
    }
}
