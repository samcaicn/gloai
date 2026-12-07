package com.yunke.aivoicerecorder.data.remote.dto;
public final class CrmCustomerResponseJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public CrmCustomerResponseJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"code", "msg", "data", "dataTotal"}));
        l4.w v4 = l4.w.d;
        this.b = p6.b(Integer, v4, "code");
        this.c = p6.b(String, v4, "msg");
        g3.c v0_7 = new reflect.Type[1];
        v0_7[0] = com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerDto;
        this.d = p6.b(e3.E.f(java.util.List, v0_7), v4, "data");
        return;
    }

    public final Object a(e3.p p13)
    {
        z4.j.f("reader", p13);
        p13.d();
        Integer v2_0 = 0;
        String v3_0 = 0;
        java.util.List v4_2 = 0;
        Integer v5_2 = 0;
        int v0_2 = -1;
        while (p13.v()) {
            Integer v6_3 = p13.X(this.a);
            if (v6_3 == -1) {
                p13.Z();
                p13.f0();
            } else {
                if (v6_3 == null) {
                    v2_0 = ((Integer) this.b.a(p13));
                    v0_2 &= -2;
                } else {
                    if (v6_3 == 1) {
                        v3_0 = ((String) this.c.a(p13));
                        v0_2 &= -3;
                    } else {
                        if (v6_3 == 2) {
                            v4_2 = ((java.util.List) this.d.a(p13));
                            v0_2 &= -5;
                        } else {
                            if (v6_3 == 3) {
                                v5_2 = ((Integer) this.b.a(p13));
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
                Class v8 = java.util.List;
                v13_2 = com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerResponse.getDeclaredConstructor(new Class[] {Integer, g3.e.c}));
                this.e = v13_2;
                z4.j.e("also(...)", v13_2);
            }
            Integer.valueOf(v0_2);
            com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerResponse v12_3 = v13_2.newInstance(new Object[] {v2_0, 0}));
            z4.j.e("newInstance(...)", v12_3);
            return ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerResponse) v12_3);
        } else {
            com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerResponse v12_5 = new com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerResponse;
            v12_5(v2_0, v3_0, v4_2, v5_2);
            return v12_5;
        }
    }

    public final void e(e3.s p4, Object p5)
    {
        z4.j.f("writer", p4);
        if (((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerResponse) p5) == null) {
            NullPointerException v3_4 = new NullPointerException;
            v3_4("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v3_4;
        } else {
            p4.d();
            p4.u("code");
            e3.l v1 = this.b;
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerResponse) p5).a);
            p4.u("msg");
            this.c.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerResponse) p5).b);
            p4.u("data");
            this.d.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerResponse) p5).c);
            p4.u("dataTotal");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerResponse) p5).d);
            p4.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(41, "GeneratedJsonAdapter(CrmCustomerResponse)");
    }
}
