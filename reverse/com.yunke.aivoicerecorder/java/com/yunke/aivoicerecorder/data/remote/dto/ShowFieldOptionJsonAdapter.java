package com.yunke.aivoicerecorder.data.remote.dto;
public final class ShowFieldOptionJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public ShowFieldOptionJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"id", "n", "optionName", "ht"}));
        l4.w v4 = l4.w.d;
        this.b = p6.b(Integer.TYPE, v4, "id");
        this.c = p6.b(String, v4, "n");
        this.d = p6.b(Boolean.TYPE, v4, "ht");
        return;
    }

    public final Object a(e3.p p15)
    {
        z4.j.f("reader", p15);
        int v0_3 = Integer.valueOf(0);
        p15.d();
        Integer v4_1 = v0_3;
        Boolean v7_0 = Boolean.FALSE;
        String v5_0 = 0;
        String v6_0 = 0;
        int v0_1 = -1;
        while (p15.v()) {
            Object v1_4 = p15.X(this.a);
            if (v1_4 == -1) {
                p15.Z();
                p15.f0();
            } else {
                if (v1_4 == null) {
                    v4_1 = ((Integer) this.b.a(p15));
                    if (v4_1 == null) {
                        throw g3.e.j("id", "id", p15);
                    } else {
                        v0_1 &= -2;
                    }
                } else {
                    if (v1_4 == 1) {
                        v5_0 = ((String) this.c.a(p15));
                        v0_1 &= -3;
                    } else {
                        if (v1_4 == 2) {
                            v6_0 = ((String) this.c.a(p15));
                            v0_1 &= -5;
                        } else {
                            if (v1_4 == 3) {
                                v7_0 = ((Boolean) this.d.a(p15));
                                if (v7_0 == null) {
                                    throw g3.e.j("ht", "ht", p15);
                                } else {
                                    v0_1 &= -9;
                                }
                            }
                        }
                    }
                }
            }
        }
        p15.m();
        if (v0_1 != -16) {
            String v15_2 = this.e;
            if (v15_2 == null) {
                Class v10 = String;
                v15_2 = com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption.getDeclaredConstructor(new Class[] {Integer.TYPE, g3.e.c}));
                this.e = v15_2;
                z4.j.e("also(...)", v15_2);
            }
            Integer.valueOf(v0_1);
            G0.e v14_3 = v15_2.newInstance(new Object[] {v4_1, 0}));
            z4.j.e("newInstance(...)", v14_3);
            return ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption) v14_3);
        } else {
            G0.e v14_5 = new com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption;
            v14_5(v4_1.intValue(), v5_0, v6_0, v7_0.booleanValue());
            return v14_5;
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("id");
            this.b.e(p3, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption) p4).a));
            p3.u("n");
            e3.l v1_1 = this.c;
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption) p4).b);
            p3.u("optionName");
            v1_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption) p4).c);
            p3.u("ht");
            this.d.e(p3, Boolean.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption) p4).d));
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(37, "GeneratedJsonAdapter(ShowFieldOption)");
    }
}
