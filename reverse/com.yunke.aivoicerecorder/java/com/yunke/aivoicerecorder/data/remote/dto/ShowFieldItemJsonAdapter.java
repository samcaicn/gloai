package com.yunke.aivoicerecorder.data.remote.dto;
public final class ShowFieldItemJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public final e3.l e;
    public volatile reflect.Constructor f;

    public ShowFieldItemJsonAdapter(e3.z p9)
    {
        z4.j.f("moshi", p9);
        int v3 = "id";
        String v5 = "options";
        this.a = V1.a.n(new String[] {"fn", "limitSize"}));
        l4.w v2 = l4.w.d;
        this.b = p9.b(String, v2, "fn");
        this.c = p9.b(Integer.TYPE, v2, "ft");
        this.d = p9.b(com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig, v2, "showField");
        g3.c v0_10 = new reflect.Type[1];
        v0_10[0] = com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption;
        this.e = p9.b(e3.E.f(java.util.List, v0_10), v2, "options");
        return;
    }

    public final Object a(e3.p p28)
    {
        z4.j.f("reader", p28);
        Class v2_11 = Integer.valueOf(0);
        p28.d();
        int v4 = -1;
        Integer v6_0 = v2_11;
        Integer v7_1 = v6_0;
        Integer v10_0 = v7_1;
        Integer v11_0 = v10_0;
        String v5_1 = 0;
        com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig v16_1 = 0;
        java.util.List v17_0 = 0;
        while (p28.v()) {
            switch (p28.X(this.a)) {
                case -1:
                    p28.Z();
                    p28.f0();
                    break;
                case 0:
                    v5_1 = ((String) this.b.a(p28));
                    v4 &= -2;
                    break;
                case 1:
                    v6_0 = ((Integer) this.c.a(p28));
                    if (v6_0 == null) {
                        throw g3.e.j("ft", "ft", p28);
                    } else {
                        v4 &= -3;
                    }
                    break;
                case 2:
                    v7_1 = ((Integer) this.c.a(p28));
                    if (v7_1 == null) {
                        throw g3.e.j("id", "id", p28);
                    } else {
                        v4 &= -5;
                    }
                    break;
                case 3:
                    v16_1 = ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig) this.d.a(p28));
                    v4 &= -9;
                    break;
                case 4:
                    v17_0 = ((java.util.List) this.e.a(p28));
                    v4 &= -17;
                    break;
                case 5:
                    v10_0 = ((Integer) this.c.a(p28));
                    if (v10_0 == null) {
                        throw g3.e.j("showHms", "showHms", p28);
                    } else {
                        v4 &= -33;
                    }
                    break;
                case 6:
                    v11_0 = ((Integer) this.c.a(p28));
                    if (v11_0 == null) {
                        throw g3.e.j("limitSize", "limitSize", p28);
                    } else {
                        v4 &= -65;
                    }
                    break;
                default:
            }
        }
        p28.m();
        if (v4 != -128) {
            String v1_2 = this.f;
            if (v1_2 == null) {
                Class v19_0 = Integer.TYPE;
                Class v20 = v19_0;
                Class v24 = v19_0;
                v1_2 = com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.f = v1_2;
                z4.j.e("also(...)", v1_2);
            }
            Integer.valueOf(v4);
            java.util.List v9 = v17_0;
            com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem v0_7 = v1_2.newInstance(new Object[] {v5_1, 0}));
            z4.j.e("newInstance(...)", v0_7);
            return ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) v0_7);
        } else {
            return new com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem(v5_1, v6_0.intValue(), v7_1.intValue(), v16_1, v17_0, v10_0.intValue(), v11_0.intValue());
        }
    }

    public final void e(e3.s p4, Object p5)
    {
        z4.j.f("writer", p4);
        if (((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5) == null) {
            NullPointerException v3_4 = new NullPointerException;
            v3_4("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v3_4;
        } else {
            p4.d();
            p4.u("fn");
            this.b.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).a);
            p4.u("ft");
            e3.l v1_1 = this.c;
            v1_1.e(p4, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).b));
            p4.u("id");
            v1_1.e(p4, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).c));
            p4.u("showField");
            this.d.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).d);
            p4.u("options");
            this.e.e(p4, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).e);
            p4.u("showHms");
            v1_1.e(p4, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).f));
            p4.u("limitSize");
            v1_1.e(p4, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).g));
            p4.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(35, "GeneratedJsonAdapter(ShowFieldItem)");
    }
}
