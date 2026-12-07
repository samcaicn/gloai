package com.yunke.aivoicerecorder.data.fake;
public final class StoreSnapshotJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public StoreSnapshotJsonAdapter(e3.z p9)
    {
        z4.j.f("moshi", p9);
        this.a = V1.a.n(new String[] {"recordings", "details", "folders"}));
        Class v4_0 = new reflect.Type[1];
        v4_0[0] = com.yunke.aivoicerecorder.domain.model.Recording;
        l4.w v7 = l4.w.d;
        this.b = p9.b(e3.E.f(java.util.List, v4_0), v7, "recordings");
        g3.c v0_3 = new reflect.Type[2];
        v0_3[0] = String;
        v0_3[1] = com.yunke.aivoicerecorder.domain.model.RecordingDetail;
        this.c = p9.b(e3.E.f(java.util.Map, v0_3), v7, "details");
        g3.c v0_7 = new reflect.Type[1];
        v0_7[0] = com.yunke.aivoicerecorder.domain.model.Folder;
        this.d = p9.b(e3.E.f(java.util.List, v0_7), v7, "folders");
        return;
    }

    public final Object a(e3.p p9)
    {
        z4.j.f("reader", p9);
        p9.d();
        java.util.List v3_0 = 0;
        java.util.Map v4_0 = 0;
        java.util.List v5_0 = 0;
        int v2 = -1;
        while (p9.v()) {
            Class v6_3 = p9.X(this.a);
            if (v6_3 == -1) {
                p9.Z();
                p9.f0();
            } else {
                if (v6_3 == null) {
                    v3_0 = ((java.util.List) this.b.a(p9));
                    if (v3_0 == null) {
                        throw g3.e.j("recordings", "recordings", p9);
                    } else {
                        v2 &= -2;
                    }
                } else {
                    if (v6_3 == 1) {
                        v4_0 = ((java.util.Map) this.c.a(p9));
                        if (v4_0 == null) {
                            throw g3.e.j("details", "details", p9);
                        } else {
                            v2 &= -3;
                        }
                    } else {
                        if (v6_3 == 2) {
                            v5_0 = ((java.util.List) this.d.a(p9));
                            if (v5_0 == null) {
                                throw g3.e.j("folders", "folders", p9);
                            } else {
                                v2 &= -5;
                            }
                        }
                    }
                }
            }
        }
        p9.m();
        if (v2 != -8) {
            String v9_2 = this.e;
            if (v9_2 == null) {
                v9_2 = com.yunke.aivoicerecorder.data.fake.StoreSnapshot.getDeclaredConstructor(new Class[] {java.util.List, java.util.Map, java.util.List, Integer.TYPE, g3.e.c}));
                this.e = v9_2;
                z4.j.e("also(...)", v9_2);
            }
            G0.e v8_4 = v9_2.newInstance(new Object[] {v3_0, v4_0, v5_0, Integer.valueOf(v2), 0}));
            z4.j.e("newInstance(...)", v8_4);
            return ((com.yunke.aivoicerecorder.data.fake.StoreSnapshot) v8_4);
        } else {
            G0.e v8_6 = new com.yunke.aivoicerecorder.data.fake.StoreSnapshot;
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.Recording>", v3_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.yunke.aivoicerecorder.domain.model.RecordingDetail>", v4_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.Folder>", v5_0);
            v8_6(v3_0, v4_0, v5_0);
            return v8_6;
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.data.fake.StoreSnapshot) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("recordings");
            this.b.e(p3, ((com.yunke.aivoicerecorder.data.fake.StoreSnapshot) p4).a);
            p3.u("details");
            this.c.e(p3, ((com.yunke.aivoicerecorder.data.fake.StoreSnapshot) p4).b);
            p3.u("folders");
            this.d.e(p3, ((com.yunke.aivoicerecorder.data.fake.StoreSnapshot) p4).c);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(35, "GeneratedJsonAdapter(StoreSnapshot)");
    }
}
