package com.yunke.aivoicerecorder.data.remote.dto;
public final class CrmCustomerRequestJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public CrmCustomerRequestJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"userId", "pageIndex", "pageSize", "keyword", "sort"}));
        l4.w v2_0 = l4.w.d;
        this.b = p6.b(String, v2_0, "userId");
        this.c = p6.b(String, v2_0, "keyword");
        this.d = p6.b(com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort, v2_0, "sort");
        return;
    }

    public final Object a(e3.p p21)
    {
        z4.j.f("reader", p21);
        p21.d();
        String v4_2 = 0;
        String v5_2 = 0;
        String v6_2 = 0;
        int v7_0 = 0;
        com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort v8_0 = 0;
        int v2_0 = -1;
        while (p21.v()) {
            Integer v9_4 = p21.X(this.a);
            if (v9_4 == -1) {
                p21.Z();
                p21.f0();
            } else {
                if (v9_4 == null) {
                    v4_2 = ((String) this.b.a(p21));
                    if (v4_2 == null) {
                        throw g3.e.j("userId", "userId", p21);
                    }
                } else {
                    if (v9_4 == 1) {
                        v5_2 = ((String) this.b.a(p21));
                        if (v5_2 == null) {
                            throw g3.e.j("pageIndex", "pageIndex", p21);
                        }
                    } else {
                        if (v9_4 == 2) {
                            v6_2 = ((String) this.b.a(p21));
                            if (v6_2 == null) {
                                throw g3.e.j("pageSize", "pageSize", p21);
                            }
                        } else {
                            if (v9_4 == 3) {
                                v7_0 = ((String) this.c.a(p21));
                                v2_0 &= -9;
                            } else {
                                if (v9_4 == 4) {
                                    v8_0 = ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort) this.d.a(p21));
                                    if (v8_0 == null) {
                                        throw g3.e.j("sort", "sort", p21);
                                    } else {
                                        v2_0 &= -17;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        p21.m();
        if (v2_0 != -25) {
            int v7_3 = v6_2;
            String v6_3 = v5_2;
            String v5_3 = v4_2;
            String v4_3 = this.e;
            if (v4_3 == null) {
                Class v15 = String;
                Class v17 = com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort;
                v4_3 = com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.e = v4_3;
                z4.j.e("also(...)", v4_3);
            }
            G0.e v0_7 = v4_3;
            if (v5_3 == null) {
                throw g3.e.e("userId", "userId", p21);
            } else {
                if (v6_3 == null) {
                    throw g3.e.e("pageIndex", "pageIndex", p21);
                } else {
                    if (v7_3 == 0) {
                        throw g3.e.e("pageSize", "pageSize", p21);
                    } else {
                        Integer.valueOf(v2_0);
                        String v6 = v7_3;
                        G0.e v0_11 = v0_7.newInstance(new Object[] {v5_3, 0}));
                        z4.j.e("newInstance(...)", v0_11);
                        return ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest) v0_11);
                    }
                }
            }
        } else {
            int v3_3 = v7_0;
            int v7_4 = v6_2;
            String v6_4 = v5_2;
            String v5_4 = v4_2;
            if (v5_4 == null) {
                throw g3.e.e("userId", "userId", p21);
            } else {
                if (v6_4 == null) {
                    throw g3.e.e("pageIndex", "pageIndex", p21);
                } else {
                    if (v7_4 == 0) {
                        throw g3.e.e("pageSize", "pageSize", p21);
                    } else {
                        z4.j.d("null cannot be cast to non-null type com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerSort", v8_0);
                        return new com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest(v5_4, v6_4, v7_4, v3_3, v8_0);
                    }
                }
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("userId");
            String v1_0 = this.b;
            v1_0.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest) p4).a);
            p3.u("pageIndex");
            v1_0.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest) p4).b);
            p3.u("pageSize");
            v1_0.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest) p4).c);
            p3.u("keyword");
            this.c.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest) p4).d);
            p3.u("sort");
            this.d.e(p3, ((com.yunke.aivoicerecorder.data.remote.dto.CrmCustomerRequest) p4).e);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(40, "GeneratedJsonAdapter(CrmCustomerRequest)");
    }
}
