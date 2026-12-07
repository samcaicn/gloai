package com.yunke.aivoicerecorder.data.remote.dto;
public final class ComCustomerValueJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public final e3.l e;
    public volatile reflect.Constructor f;

    public ComCustomerValueJsonAdapter(e3.z p8)
    {
        z4.j.f("moshi", p8);
        String v3 = "ft";
        this.a = V1.a.n(new String[] {"fn", "t"}));
        l4.w v2 = l4.w.d;
        this.b = p8.b(String, v2, "fn");
        this.c = p8.b(Integer.TYPE, v2, "id");
        String v0_8 = new reflect.Type[1];
        v0_8[0] = String;
        this.d = p8.b(e3.E.f(java.util.List, v0_8), v2, "v");
        this.e = p8.b(String, v2, "t");
        return;
    }

    public final Object a(e3.p p26)
    {
        z4.j.f("reader", p26);
        p26.d();
        int v3 = -1;
        com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue v4_2 = 0;
        String v5_1 = 0;
        java.util.List v6_2 = 0;
        Class v7_0 = 0;
        java.util.List v8_0 = 0;
        String v9_1 = 0;
        while (p26.v()) {
            switch (p26.X(this.a)) {
                case -1:
                    p26.Z();
                    p26.f0();
                    break;
                case 0:
                    v4_2 = ((String) this.b.a(p26));
                    if (v4_2 == null) {
                        throw g3.e.j("fn", "fn", p26);
                    }
                    break;
                case 1:
                    v5_1 = ((Integer) this.c.a(p26));
                    if (v5_1 == null) {
                        throw g3.e.j("id", "id", p26);
                    }
                    break;
                case 2:
                    v6_2 = ((Integer) this.c.a(p26));
                    if (v6_2 == null) {
                        throw g3.e.j("ft", "ft", p26);
                    }
                    break;
                case 3:
                    v7_0 = ((Integer) this.c.a(p26));
                    if (v7_0 == null) {
                        throw g3.e.j("type", "type", p26);
                    }
                    break;
                case 4:
                    v8_0 = ((java.util.List) this.d.a(p26));
                    if (v8_0 == null) {
                        throw g3.e.j("v", "v", p26);
                    }
                    break;
                case 5:
                    v9_1 = ((String) this.e.a(p26));
                    v3 = -33;
                    break;
                default:
            }
        }
        p26.m();
        if (v3 != -33) {
            String v2_16 = v5_1;
            Integer v10_2 = v6_2;
            Class v16_1 = v7_0;
            String v5_2 = v4_2;
            String v9_3 = v8_0;
            java.util.List v6_3 = this.f;
            if (v6_3 == null) {
                Class v18 = Integer.TYPE;
                Class v19 = v18;
                Class v23 = v18;
                v6_3 = com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.f = v6_3;
                z4.j.e("also(...)", v6_3);
            }
            if (v5_2 == null) {
                throw g3.e.e("fn", "fn", p26);
            } else {
                if (v2_16 == null) {
                    throw g3.e.e("id", "id", p26);
                } else {
                    if (v10_2 == null) {
                        throw g3.e.e("ft", "ft", p26);
                    } else {
                        if (v16_1 == null) {
                            throw g3.e.e("type", "type", p26);
                        } else {
                            if (v9_3 == null) {
                                throw g3.e.e("v", "v", p26);
                            } else {
                                java.util.List v6 = v10_2;
                                Integer v10 = Integer.valueOf(v3);
                                G0.e v0_16 = v6_3.newInstance(new Object[] {v5_2, 0}));
                                z4.j.e("newInstance(...)", v0_16);
                                return ((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) v0_16);
                            }
                        }
                    }
                }
            }
        } else {
            String v2_18 = v5_1;
            String v5_3 = v4_2;
            if (v5_3 == null) {
                throw g3.e.e("fn", "fn", p26);
            } else {
                if (v2_18 == null) {
                    throw g3.e.e("id", "id", p26);
                } else {
                    Integer v10_3 = v6_2;
                    java.util.List v6_0 = v2_18.intValue();
                    if (v10_3 == null) {
                        throw g3.e.e("ft", "ft", p26);
                    } else {
                        Class v16_0 = v7_0;
                        Class v7_1 = v10_3.intValue();
                        if (v16_0 == null) {
                            throw g3.e.e("type", "type", p26);
                        } else {
                            Integer v10_0 = v9_1;
                            String v9_0 = v8_0;
                            java.util.List v8_1 = v16_0.intValue();
                            if (v9_0 == null) {
                                throw g3.e.e("v", "v", p26);
                            } else {
                                return new com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue(v5_3, v6_0, v7_1, v8_1, v9_0, v10_0);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p4) == null) {
            NullPointerException v2_1 = new NullPointerException;
            v2_1("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_1;
        } else {
            p3.d();
            p3.u("fn");
            this.b.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p4).a);
            p3.u("id");
            java.util.List v1_1 = this.c;
            v1_1.e(p3, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p4).b));
            p3.u("ft");
            v1_1.e(p3, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p4).c));
            p3.u("type");
            v1_1.e(p3, Integer.valueOf(((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p4).d));
            p3.u("v");
            this.d.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p4).e);
            p3.u("t");
            this.e.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p4).f);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(38, "GeneratedJsonAdapter(ComCustomerValue)");
    }
}
