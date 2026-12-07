package com.yunke.aivoicerecorder.data.remote.dto;
public final class ShowFieldsDataJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public volatile reflect.Constructor c;

    public ShowFieldsDataJsonAdapter(e3.z p5)
    {
        z4.j.f("moshi", p5);
        this.a = V1.a.n(new String[] {"customerResult", "companyResult"}));
        g3.c v0_2 = new reflect.Type[1];
        v0_2[0] = com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem;
        this.b = p5.b(e3.E.f(java.util.List, v0_2), l4.w.d, "customerResult");
        return;
    }

    public final Object a(e3.p p8)
    {
        z4.j.f("reader", p8);
        p8.d();
        java.util.List v3_2 = 0;
        java.util.List v4_2 = 0;
        int v2 = -1;
        while (p8.v()) {
            Class v5_2 = p8.X(this.a);
            if (v5_2 == -1) {
                p8.Z();
                p8.f0();
            } else {
                if (v5_2 == null) {
                    v3_2 = ((java.util.List) this.b.a(p8));
                    v2 &= -2;
                } else {
                    if (v5_2 == 1) {
                        v4_2 = ((java.util.List) this.b.a(p8));
                        v2 &= -3;
                    }
                }
            }
        }
        p8.m();
        if (v2 != -4) {
            String v8_2 = this.c;
            if (v8_2 == null) {
                v8_2 = com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsData.getDeclaredConstructor(new Class[] {java.util.List, java.util.List, Integer.TYPE, g3.e.c}));
                this.c = v8_2;
                z4.j.e("also(...)", v8_2);
            }
            com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsData v7_4 = v8_2.newInstance(new Object[] {v3_2, v4_2, Integer.valueOf(v2), 0}));
            z4.j.e("newInstance(...)", v7_4);
            return ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsData) v7_4);
        } else {
            com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsData v7_6 = new com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsData;
            v7_6(v3_2, v4_2);
            return v7_6;
        }
    }

    public final void e(e3.s p2, Object p3)
    {
        z4.j.f("writer", p2);
        if (((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsData) p3) == null) {
            NullPointerException v1_2 = new NullPointerException;
            v1_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v1_2;
        } else {
            p2.d();
            p2.u("customerResult");
            NullPointerException v1_1 = this.b;
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsData) p3).a);
            p2.u("companyResult");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldsData) p3).b);
            p2.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(36, "GeneratedJsonAdapter(ShowFieldsData)");
    }
}
