package com.yunke.aivoicerecorder.data.remote.dto;
public final class CallRecordPageDataJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public CallRecordPageDataJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"callRecordlist", "dataCount", "totalPage"}));
        Class v0_2 = new reflect.Type[1];
        v0_2[0] = com.yunke.aivoicerecorder.data.remote.dto.CallRecordRow;
        l4.w v3_2 = l4.w.d;
        this.b = p6.b(e3.E.f(java.util.List, v0_2), v3_2, "callRecordlist");
        this.c = p6.b(Integer, v3_2, "dataCount");
        return;
    }

    public final Object a(e3.p p9)
    {
        z4.j.f("reader", p9);
        p9.d();
        java.util.List v3_1 = 0;
        Integer v4_2 = 0;
        Integer v5_2 = 0;
        int v2 = -1;
        while (p9.v()) {
            Class v6_3 = p9.X(this.a);
            if (v6_3 == -1) {
                p9.Z();
                p9.f0();
            } else {
                if (v6_3 == null) {
                    v3_1 = ((java.util.List) this.b.a(p9));
                    v2 &= -2;
                } else {
                    if (v6_3 == 1) {
                        v4_2 = ((Integer) this.c.a(p9));
                        v2 &= -3;
                    } else {
                        if (v6_3 == 2) {
                            v5_2 = ((Integer) this.c.a(p9));
                            v2 &= -5;
                        }
                    }
                }
            }
        }
        p9.m();
        if (v2 != -8) {
            String v9_2 = this.d;
            if (v9_2 == null) {
                v9_2 = com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData.getDeclaredConstructor(new Class[] {java.util.List, Integer, Integer, Integer.TYPE, g3.e.c}));
                this.d = v9_2;
                z4.j.e("also(...)", v9_2);
            }
            com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData v8_4 = v9_2.newInstance(new Object[] {v3_1, v4_2, v5_2, Integer.valueOf(v2), 0}));
            z4.j.e("newInstance(...)", v8_4);
            return ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData) v8_4);
        } else {
            com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData v8_6 = new com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData;
            v8_6(v3_1, v4_2, v5_2);
            return v8_6;
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("callRecordlist");
            this.b.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData) p4).a);
            p3.u("dataCount");
            NullPointerException v2_1 = this.c;
            v2_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData) p4).b);
            p3.u("totalPage");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordPageData) p4).c);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(40, "GeneratedJsonAdapter(CallRecordPageData)");
    }
}
