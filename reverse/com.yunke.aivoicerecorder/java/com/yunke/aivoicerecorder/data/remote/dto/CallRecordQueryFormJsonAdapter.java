package com.yunke.aivoicerecorder.data.remote.dto;
public final class CallRecordQueryFormJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public CallRecordQueryFormJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"userId", "page", "lastConnectTimeStart", "lastConnectTimeEnd", "searchPhone"}));
        l4.w v1_0 = l4.w.d;
        this.b = p6.b(String, v1_0, "userId");
        this.c = p6.b(Integer, v1_0, "page");
        return;
    }

    public final Object a(e3.p p18)
    {
        z4.j.f("reader", p18);
        p18.d();
        com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm v4_5 = 0;
        Integer v5_4 = 0;
        String v6_2 = 0;
        String v7_0 = 0;
        String v8_0 = 0;
        int v2_0 = -1;
        while (p18.v()) {
            Integer v9_4 = p18.X(this.a);
            if (v9_4 == -1) {
                p18.Z();
                p18.f0();
            } else {
                if (v9_4 == null) {
                    v4_5 = ((String) this.b.a(p18));
                    v2_0 &= -2;
                } else {
                    if (v9_4 == 1) {
                        v5_4 = ((Integer) this.c.a(p18));
                        v2_0 &= -3;
                    } else {
                        if (v9_4 == 2) {
                            v6_2 = ((String) this.b.a(p18));
                            v2_0 &= -5;
                        } else {
                            if (v9_4 == 3) {
                                v7_0 = ((String) this.b.a(p18));
                                v2_0 &= -9;
                            } else {
                                if (v9_4 == 4) {
                                    v8_0 = ((String) this.b.a(p18));
                                    v2_0 &= -17;
                                }
                            }
                        }
                    }
                }
            }
        }
        p18.m();
        if (v2_0 != -32) {
            Integer v5_0 = v4_5;
            String v1_2 = this.d;
            if (v1_2 == null) {
                Class v12 = String;
                Class v14 = String;
                v1_2 = com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.d = v1_2;
                z4.j.e("also(...)", v1_2);
            }
            Integer v9 = Integer.valueOf(v2_0);
            com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm v0_4 = v1_2.newInstance(new Object[] {v5_0, 0}));
            z4.j.e("newInstance(...)", v0_4);
            return ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm) v0_4);
        } else {
            return new com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm(v4_5, v6_2, v7_0, v8_0, v5_4);
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm) p4) == null) {
            NullPointerException v2_8 = new NullPointerException;
            v2_8("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_8;
        } else {
            p3.d();
            p3.u("userId");
            e3.l v1 = this.b;
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm) p4).a);
            p3.u("page");
            this.c.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm) p4).b);
            p3.u("lastConnectTimeStart");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm) p4).c);
            p3.u("lastConnectTimeEnd");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm) p4).d);
            p3.u("searchPhone");
            v1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm) p4).e);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(41, "GeneratedJsonAdapter(CallRecordQueryForm)");
    }
}
