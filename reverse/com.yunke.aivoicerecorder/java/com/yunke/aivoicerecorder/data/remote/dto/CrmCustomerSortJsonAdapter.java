package com.yunke.aivoicerecorder.data.remote.dto;
public final class CrmCustomerSortJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public volatile reflect.Constructor c;

    public CrmCustomerSortJsonAdapter(e3.z p4)
    {
        z4.j.f("moshi", p4);
        this.a = V1.a.n(new String[] {"field", "order"}));
        this.b = p4.b(String, l4.w.d, "field");
        return;
    }

    public final Object a(e3.p p8)
    {
        z4.j.f("reader", p8);
        p8.d();
        String v3_0 = 0;
        String v4_0 = 0;
        int v2 = -1;
        while (p8.v()) {
            Class v5_2 = p8.X(this.a);
            if (v5_2 == -1) {
                p8.Z();
                p8.f0();
            } else {
                if (v5_2 == null) {
                    v3_0 = ((String) this.b.a(p8));
                    if (v3_0 == null) {
                        throw g3.e.j("field_", "field", p8);
                    } else {
                        v2 &= -2;
                    }
                } else {
                    if (v5_2 == 1) {
                        v4_0 = ((String) this.b.a(p8));
                        if (v4_0 == null) {
                            throw g3.e.j("order", "order", p8);
                        } else {
                            v2 &= -3;
                        }
                    }
                }
            }
        }
        p8.m();
        if (v2 != -4) {
            String v8_2 = this.c;
            if (v8_2 == null) {
                v8_2 = com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort.getDeclaredConstructor(new Class[] {String, String, Integer.TYPE, g3.e.c}));
                this.c = v8_2;
                z4.j.e("also(...)", v8_2);
            }
            G0.e v7_4 = v8_2.newInstance(new Object[] {v3_0, v4_0, Integer.valueOf(v2), 0}));
            z4.j.e("newInstance(...)", v7_4);
            return ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort) v7_4);
        } else {
            G0.e v7_6 = new com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort;
            z4.j.d("null cannot be cast to non-null type kotlin.String", v3_0);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v4_0);
            v7_6(v3_0, v4_0);
            return v7_6;
        }
    }

    public final void e(e3.s p2, Object p3)
    {
        z4.j.f("writer", p2);
        if (((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort) p3) == null) {
            NullPointerException v1_2 = new NullPointerException;
            v1_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v1_2;
        } else {
            p2.d();
            p2.u("field");
            NullPointerException v1_1 = this.b;
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort) p3).a);
            p2.u("order");
            v1_1.e(p2, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort) p3).b);
            p2.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(37, "GeneratedJsonAdapter(CrmCustomerSort)");
    }
}
