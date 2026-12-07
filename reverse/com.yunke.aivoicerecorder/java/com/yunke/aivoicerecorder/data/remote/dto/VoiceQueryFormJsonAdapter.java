package com.yunke.aivoicerecorder.data.remote.dto;
public final class VoiceQueryFormJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public VoiceQueryFormJsonAdapter(e3.z p11)
    {
        z4.j.f("moshi", p11);
        int v3 = "pageSize";
        String v5 = "startCreateTime";
        String v7 = "customer_Id";
        this.a = V1.a.n(new String[] {"pageNum", "isTranslate"}));
        l4.w v2 = l4.w.d;
        this.b = p11.b(Integer, v2, "pageNum");
        this.c = p11.b(String, v2, "someWhere");
        g3.c v0_8 = new reflect.Type[1];
        v0_8[0] = Integer;
        this.d = p11.b(e3.E.f(java.util.List, v0_8), v2, "deviceTypes");
        return;
    }

    public final Object a(e3.p p26)
    {
        z4.j.f("reader", p26);
        p26.d();
        int v3 = -1;
        com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm v4_1 = 0;
        Integer v5_1 = 0;
        Integer v6_1 = 0;
        Integer v7_0 = 0;
        String v8_0 = 0;
        String v9_1 = 0;
        String v10_1 = 0;
        String v11_0 = 0;
        java.util.List v12_0 = 0;
        while (p26.v()) {
            switch (p26.X(this.a)) {
                case -1:
                    p26.Z();
                    p26.f0();
                    break;
                case 0:
                    v4_1 = ((Integer) this.b.a(p26));
                    v3 &= -2;
                    break;
                case 1:
                    v5_1 = ((Integer) this.b.a(p26));
                    v3 &= -3;
                    break;
                case 2:
                    v6_1 = ((Integer) this.b.a(p26));
                    v3 &= -5;
                    break;
                case 3:
                    v7_0 = ((String) this.c.a(p26));
                    v3 &= -9;
                    break;
                case 4:
                    v8_0 = ((String) this.c.a(p26));
                    v3 &= -17;
                    break;
                case 5:
                    v9_1 = ((String) this.c.a(p26));
                    v3 &= -33;
                    break;
                case 6:
                    v10_1 = ((String) this.c.a(p26));
                    v3 &= -65;
                    break;
                case 7:
                    v11_0 = ((java.util.List) this.d.a(p26));
                    v3 &= -129;
                    break;
                case 8:
                    v12_0 = ((Integer) this.b.a(p26));
                    v3 &= -257;
                    break;
                default:
            }
        }
        p26.m();
        if (v3 != -512) {
            Integer v13_0 = v12_0;
            String v11_1 = v10_1;
            String v9_2 = v8_0;
            Integer v7_2 = v6_1;
            Integer v5_2 = v4_1;
            String v1_2 = this.e;
            if (v1_2 == null) {
                Class v16 = Integer;
                Class v18 = String;
                Class v20 = String;
                Class v22 = Integer;
                v1_2 = com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm.getDeclaredConstructor(new Class[] {Integer, g3.e.c}));
                this.e = v1_2;
                z4.j.e("also(...)", v1_2);
            }
            Integer.valueOf(v3);
            Integer v6 = v7_2;
            String v8 = v9_2;
            String v10 = v11_1;
            java.util.List v12 = v13_0;
            com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm v0_4 = v1_2.newInstance(new Object[] {v5_2, 0}));
            z4.j.e("newInstance(...)", v0_4);
            return ((com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm) v0_4);
        } else {
            return new com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm(v4_1, v5_1, v6_1, v7_0, v8_0, v9_1, v10_1, v11_0, v12_0);
        }
    }

    public final void e(e3.s p4, Object p5)
    {
        z4.j.f("writer", p4);
        if (((com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm) p5) == null) {
            NullPointerException v3_1 = new NullPointerException;
            v3_1("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v3_1;
        } else {
            p4.d();
            p4.u("pageNum");
            e3.l v1 = this.b;
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm) p5).a);
            p4.u("pageIndex");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm) p5).b);
            p4.u("pageSize");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm) p5).c);
            p4.u("someWhere");
            e3.l v2 = this.c;
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm) p5).d);
            p4.u("startCreateTime");
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm) p5).e);
            p4.u("endCreateTime");
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm) p5).f);
            p4.u("customer_Id");
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm) p5).g);
            p4.u("deviceTypes");
            this.d.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm) p5).h);
            p4.u("isTranslate");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoiceQueryForm) p5).i);
            p4.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(36, "GeneratedJsonAdapter(VoiceQueryForm)");
    }
}
