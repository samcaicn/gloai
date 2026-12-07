package com.yunke.aivoicerecorder.data.remote.dto;
public final class ProgressItemJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public ProgressItemJsonAdapter(e3.z p5)
    {
        z4.j.f("moshi", p5);
        this.a = V1.a.n(new String[] {"id", "name"}));
        l4.w v3 = l4.w.d;
        this.b = p5.b(Integer, v3, "id");
        this.c = p5.b(String, v3, "name");
        return;
    }

    public final Object a(e3.p p8)
    {
        z4.j.f("reader", p8);
        p8.d();
        Integer v3_1 = 0;
        String v4_2 = 0;
        int v2 = -1;
        while (p8.v()) {
            Class v5_2 = p8.X(this.a);
            if (v5_2 == -1) {
                p8.Z();
                p8.f0();
            } else {
                if (v5_2 == null) {
                    v3_1 = ((Integer) this.b.a(p8));
                    v2 &= -2;
                } else {
                    if (v5_2 == 1) {
                        v4_2 = ((String) this.c.a(p8));
                        v2 &= -3;
                    }
                }
            }
        }
        p8.m();
        if (v2 != -4) {
            String v8_2 = this.d;
            if (v8_2 == null) {
                v8_2 = com.yunke.aivoicerecorder.data.remote.dto.ProgressItem.getDeclaredConstructor(new Class[] {Integer, String, Integer.TYPE, g3.e.c}));
                this.d = v8_2;
                z4.j.e("also(...)", v8_2);
            }
            com.yunke.aivoicerecorder.data.remote.dto.ProgressItem v7_4 = v8_2.newInstance(new Object[] {v3_1, v4_2, Integer.valueOf(v2), 0}));
            z4.j.e("newInstance(...)", v7_4);
            return ((com.yunke.aivoicerecorder.data.remote.dto.ProgressItem) v7_4);
        } else {
            com.yunke.aivoicerecorder.data.remote.dto.ProgressItem v7_6 = new com.yunke.aivoicerecorder.data.remote.dto.ProgressItem;
            v7_6(v3_1, v4_2);
            return v7_6;
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.dto.ProgressItem) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("id");
            this.b.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.ProgressItem) p4).a);
            p3.u("name");
            this.c.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.ProgressItem) p4).b);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(34, "GeneratedJsonAdapter(ProgressItem)");
    }
}
