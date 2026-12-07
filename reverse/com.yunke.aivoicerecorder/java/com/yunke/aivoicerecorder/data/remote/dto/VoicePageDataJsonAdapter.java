package com.yunke.aivoicerecorder.data.remote.dto;
public final class VoicePageDataJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public VoicePageDataJsonAdapter(e3.z p10)
    {
        z4.j.f("moshi", p10);
        int v3 = "totalCount";
        String v5 = "pageIndex";
        this.a = V1.a.n(new String[] {"pageNum", "voices"}));
        l4.w v2 = l4.w.d;
        this.b = p10.b(Integer, v2, "pageNum");
        this.c = p10.b(Long, v2, "total");
        g3.c v0_8 = new reflect.Type[1];
        v0_8[0] = com.yunke.aivoicerecorder.data.remote.dto.VoiceListRow;
        this.d = p10.b(e3.E.f(java.util.List, v0_8), v2, "page");
        return;
    }

    public final Object a(e3.p p24)
    {
        z4.j.f("reader", p24);
        p24.d();
        int v3 = -1;
        com.yunke.aivoicerecorder.data.remote.dto.VoicePageData v4_1 = 0;
        Integer v5_1 = 0;
        Long v6_1 = 0;
        Long v7_0 = 0;
        Long v8_1 = 0;
        Integer v9_0 = 0;
        Integer v10_0 = 0;
        java.util.List v11_0 = 0;
        while (p24.v()) {
            switch (p24.X(this.a)) {
                case -1:
                    p24.Z();
                    p24.f0();
                    break;
                case 0:
                    v4_1 = ((Integer) this.b.a(p24));
                    v3 &= -2;
                    break;
                case 1:
                    v5_1 = ((Long) this.c.a(p24));
                    v3 &= -3;
                    break;
                case 2:
                    v6_1 = ((Long) this.c.a(p24));
                    v3 &= -5;
                    break;
                case 3:
                    v7_0 = ((Long) this.c.a(p24));
                    v3 &= -9;
                    break;
                case 4:
                    v8_1 = ((Integer) this.b.a(p24));
                    v3 &= -17;
                    break;
                case 5:
                    v9_0 = ((Integer) this.b.a(p24));
                    v3 &= -33;
                    break;
                case 6:
                    v10_0 = ((java.util.List) this.d.a(p24));
                    v3 &= -65;
                    break;
                case 7:
                    v11_0 = ((java.util.List) this.d.a(p24));
                    v3 &= -129;
                    break;
                default:
            }
        }
        p24.m();
        if (v3 != -256) {
            java.util.List v11_1 = v10_0;
            Integer v9_1 = v8_1;
            Long v7_2 = v6_1;
            Integer v5_2 = v4_1;
            String v1_2 = this.e;
            if (v1_2 == null) {
                Class v15 = Long;
                Class v17 = Integer;
                Class v19 = java.util.List;
                v1_2 = com.yunke.aivoicerecorder.data.remote.dto.VoicePageData.getDeclaredConstructor(new Class[] {Integer, g3.e.c}));
                this.e = v1_2;
                z4.j.e("also(...)", v1_2);
            }
            Long v6 = v7_2;
            Long v8 = v9_1;
            Integer v10 = v11_1;
            Integer v12 = Integer.valueOf(v3);
            com.yunke.aivoicerecorder.data.remote.dto.VoicePageData v0_4 = v1_2.newInstance(new Object[] {v5_2, 0}));
            z4.j.e("newInstance(...)", v0_4);
            return ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) v0_4);
        } else {
            return new com.yunke.aivoicerecorder.data.remote.dto.VoicePageData(v4_1, v5_1, v6_1, v7_0, v8_1, v9_0, v10_0, v11_0);
        }
    }

    public final void e(e3.s p4, Object p5)
    {
        z4.j.f("writer", p4);
        if (((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5) == null) {
            NullPointerException v3_2 = new NullPointerException;
            v3_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v3_2;
        } else {
            p4.d();
            p4.u("pageNum");
            e3.l v1 = this.b;
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).a);
            p4.u("total");
            e3.l v2 = this.c;
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).b);
            p4.u("totalCount");
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).c);
            p4.u("pages");
            v2.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).d);
            p4.u("pageIndex");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).e);
            p4.u("pageSize");
            v1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).f);
            p4.u("page");
            NullPointerException v3_1 = this.d;
            v3_1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).g);
            p4.u("voices");
            v3_1.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).h);
            p4.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(35, "GeneratedJsonAdapter(VoicePageData)");
    }
}
