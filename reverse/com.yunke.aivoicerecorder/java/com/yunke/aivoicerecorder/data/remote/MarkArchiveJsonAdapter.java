package com.yunke.aivoicerecorder.data.remote;
public final class MarkArchiveJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public MarkArchiveJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"type", "id", "timeMs", "text", "url"}));
        l4.w v2_0 = l4.w.d;
        this.b = p6.b(String, v2_0, "type");
        this.c = p6.b(Long.TYPE, v2_0, "timeMs");
        this.d = p6.b(String, v2_0, "text");
        return;
    }

    public final Object a(e3.p p21)
    {
        z4.j.f("reader", p21);
        p21.d();
        String v4_2 = 0;
        Long v5_2 = 0;
        int v6_2 = 0;
        Class v7_0 = 0;
        String v8_0 = 0;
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
                        throw g3.e.j("type", "type", p21);
                    }
                } else {
                    if (v9_4 == 1) {
                        v5_2 = ((String) this.b.a(p21));
                        if (v5_2 == null) {
                            throw g3.e.j("id", "id", p21);
                        }
                    } else {
                        if (v9_4 == 2) {
                            v6_2 = ((Long) this.c.a(p21));
                            if (v6_2 == 0) {
                                throw g3.e.j("timeMs", "timeMs", p21);
                            }
                        } else {
                            if (v9_4 == 3) {
                                v7_0 = ((String) this.d.a(p21));
                                v2_0 &= -9;
                            } else {
                                if (v9_4 == 4) {
                                    v8_0 = ((String) this.d.a(p21));
                                    v2_0 &= -17;
                                }
                            }
                        }
                    }
                }
            }
        }
        p21.m();
        if (v2_0 != -25) {
            int v3_1 = v6_2;
            Integer v9_1 = v7_0;
            int v6_3 = v5_2;
            Long v5_3 = v4_2;
            String v4_3 = this.e;
            if (v4_3 == null) {
                Class v15 = Long.TYPE;
                Class v17 = String;
                v4_3 = com.yunke.aivoicerecorder.data.remote.MarkArchive.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.e = v4_3;
                z4.j.e("also(...)", v4_3);
            }
            G0.e v0_5 = v4_3;
            if (v5_3 == null) {
                throw g3.e.e("type", "type", p21);
            } else {
                if (v6_3 == 0) {
                    throw g3.e.e("id", "id", p21);
                } else {
                    if (v3_1 == 0) {
                        throw g3.e.e("timeMs", "timeMs", p21);
                    } else {
                        Integer.valueOf(v2_0);
                        Class v7 = v9_1;
                        int v6 = v3_1;
                        G0.e v0_9 = v0_5.newInstance(new Object[] {v5_3, 0}));
                        z4.j.e("newInstance(...)", v0_9);
                        return ((com.yunke.aivoicerecorder.data.remote.MarkArchive) v0_9);
                    }
                }
            }
        } else {
            int v3_3 = v6_2;
            int v6_4 = v5_2;
            Long v5_4 = v4_2;
            if (v5_4 == null) {
                throw g3.e.e("type", "type", p21);
            } else {
                if (v6_4 == 0) {
                    throw g3.e.e("id", "id", p21);
                } else {
                    if (v3_3 == 0) {
                        throw g3.e.e("timeMs", "timeMs", p21);
                    } else {
                        return new com.yunke.aivoicerecorder.data.remote.MarkArchive(v5_4, v6_4, v3_3.longValue(), v7_0, v8_0);
                    }
                }
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.remote.MarkArchive) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("type");
            e3.l v1_0 = this.b;
            v1_0.e(p3, ((com.yunke.aivoicerecorder.data.remote.MarkArchive) p4).a);
            p3.u("id");
            v1_0.e(p3, ((com.yunke.aivoicerecorder.data.remote.MarkArchive) p4).b);
            p3.u("timeMs");
            this.c.e(p3, Long.valueOf(((com.yunke.aivoicerecorder.data.remote.MarkArchive) p4).c));
            p3.u("text");
            NullPointerException v2_1 = this.d;
            v2_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.MarkArchive) p4).d);
            p3.u("url");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.data.remote.MarkArchive) p4).e);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(33, "GeneratedJsonAdapter(MarkArchive)");
    }
}
