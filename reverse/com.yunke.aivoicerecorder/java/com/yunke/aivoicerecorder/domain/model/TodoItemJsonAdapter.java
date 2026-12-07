package com.yunke.aivoicerecorder.domain.model;
public final class TodoItemJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public final e3.l e;
    public final e3.l f;
    public volatile reflect.Constructor g;

    public TodoItemJsonAdapter(e3.z p11)
    {
        z4.j.f("moshi", p11);
        String v3 = "content";
        String v5 = "suggestedDueMs";
        String v7 = "sourceQuote";
        this.a = V1.a.n(new String[] {"id", "status"}));
        l4.w v2 = l4.w.d;
        this.b = p11.b(String, v2, "id");
        this.c = p11.b(String, v2, "suggestedOwner");
        this.d = p11.b(Long, v2, "suggestedDueMs");
        this.e = p11.b(com.yunke.aivoicerecorder.domain.model.Quote, v2, "sourceQuote");
        this.f = p11.b(y3.I, v2, "status");
        return;
    }

    public final Object a(e3.p p28)
    {
        z4.j.f("reader", p28);
        p28.d();
        int v3 = -1;
        com.yunke.aivoicerecorder.domain.model.TodoItem v4_2 = 0;
        String v5_1 = 0;
        String v6_1 = 0;
        String v7_0 = 0;
        String v8_0 = 0;
        Long v9_0 = 0;
        String v10_0 = 0;
        Class v11_1 = 0;
        Class v12_2 = 0;
        while (p28.v()) {
            switch (p28.X(this.a)) {
                case -1:
                    p28.Z();
                    p28.f0();
                    break;
                case 0:
                    v4_2 = ((String) this.b.a(p28));
                    if (v4_2 == null) {
                        throw g3.e.j("id", "id", p28);
                    }
                    break;
                case 1:
                    v5_1 = ((String) this.b.a(p28));
                    if (v5_1 == null) {
                        throw g3.e.j("recordingId", "recordingId", p28);
                    }
                    break;
                case 2:
                    v6_1 = ((String) this.b.a(p28));
                    if (v6_1 == null) {
                        throw g3.e.j("content", "content", p28);
                    }
                    break;
                case 3:
                    v7_0 = ((String) this.c.a(p28));
                    v3 &= -9;
                    break;
                case 4:
                    v8_0 = ((Long) this.d.a(p28));
                    v3 &= -17;
                    break;
                case 5:
                    v9_0 = ((String) this.c.a(p28));
                    v3 &= -33;
                    break;
                case 6:
                    v10_0 = ((com.yunke.aivoicerecorder.domain.model.Quote) this.e.a(p28));
                    v3 &= -65;
                    break;
                case 7:
                    v11_1 = ((String) this.c.a(p28));
                    v3 &= -129;
                    break;
                case 8:
                    v12_2 = ((y3.I) this.f.a(p28));
                    if (v12_2 == null) {
                        throw g3.e.j("status", "status", p28);
                    } else {
                        v3 &= -257;
                    }
                    break;
                default:
            }
        }
        p28.m();
        if (v3 != -505) {
            Class v11_2 = v10_0;
            Long v9_2 = v8_0;
            String v7_2 = v6_1;
            String v6_2 = v5_1;
            String v5_2 = v4_2;
            com.yunke.aivoicerecorder.domain.model.TodoItem v4_3 = this.g;
            if (v4_3 == null) {
                Class v18 = String;
                Class v20 = Long;
                Class v22 = com.yunke.aivoicerecorder.domain.model.Quote;
                Class v24 = y3.I;
                v4_3 = com.yunke.aivoicerecorder.domain.model.TodoItem.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.g = v4_3;
                z4.j.e("also(...)", v4_3);
            }
            G0.e v0_10 = v4_3;
            if (v5_2 == null) {
                throw g3.e.e("id", "id", p28);
            } else {
                if (v6_2 == null) {
                    throw g3.e.e("recordingId", "recordingId", p28);
                } else {
                    if (v7_2 == null) {
                        throw g3.e.e("content", "content", p28);
                    } else {
                        Integer.valueOf(v3);
                        String v6 = v7_2;
                        String v8 = v9_2;
                        String v10 = v11_2;
                        G0.e v0_14 = v0_10.newInstance(new Object[] {v5_2, 0}));
                        z4.j.e("newInstance(...)", v0_14);
                        return ((com.yunke.aivoicerecorder.domain.model.TodoItem) v0_14);
                    }
                }
            }
        } else {
            Class v2_26 = v11_1;
            Class v11_3 = v10_0;
            String v10_3 = v9_0;
            Long v9_3 = v8_0;
            String v8_3 = v7_0;
            String v7_3 = v6_1;
            String v6_3 = v5_1;
            String v5_3 = v4_2;
            if (v5_3 == null) {
                throw g3.e.e("id", "id", p28);
            } else {
                if (v6_3 == null) {
                    throw g3.e.e("recordingId", "recordingId", p28);
                } else {
                    if (v7_3 == null) {
                        throw g3.e.e("content", "content", p28);
                    } else {
                        z4.j.d("null cannot be cast to non-null type com.yunke.aivoicerecorder.domain.model.TodoStatus", v12_2);
                        return new com.yunke.aivoicerecorder.domain.model.TodoItem(v5_3, v6_3, v7_3, v8_3, v9_3, v10_3, v11_3, v2_26, v12_2);
                    }
                }
            }
        }
    }

    public final void e(e3.s p4, Object p5)
    {
        z4.j.f("writer", p4);
        if (((com.yunke.aivoicerecorder.domain.model.TodoItem) p5) == null) {
            NullPointerException v3_1 = new NullPointerException;
            v3_1("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v3_1;
        } else {
            p4.d();
            p4.u("id");
            e3.l v1_0 = this.b;
            v1_0.e(p4, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).a);
            p4.u("recordingId");
            v1_0.e(p4, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).b);
            p4.u("content");
            v1_0.e(p4, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).c);
            p4.u("suggestedOwner");
            e3.l v1_1 = this.c;
            v1_1.e(p4, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).d);
            p4.u("suggestedDueMs");
            this.d.e(p4, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).e);
            p4.u("suggestedWhen");
            v1_1.e(p4, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).f);
            p4.u("sourceQuote");
            this.e.e(p4, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).g);
            p4.u("customerId");
            v1_1.e(p4, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).h);
            p4.u("status");
            this.f.e(p4, ((com.yunke.aivoicerecorder.domain.model.TodoItem) p5).i);
            p4.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(30, "GeneratedJsonAdapter(TodoItem)");
    }
}
