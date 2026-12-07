package com.yunke.aivoicerecorder.domain.model;
public final class CallQCardJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public volatile reflect.Constructor d;

    public CallQCardJsonAdapter(e3.z p8)
    {
        z4.j.f("moshi", p8);
        String v3 = "question";
        this.a = V1.a.n(new String[] {"isCustomer", "resolved"}));
        l4.w v2 = l4.w.d;
        this.b = p8.b(Boolean.TYPE, v2, "isCustomer");
        this.c = p8.b(String, v2, "type");
        return;
    }

    public final Object a(e3.p p26)
    {
        z4.j.f("reader", p26);
        p26.d();
        int v4 = -1;
        Boolean v5_1 = Boolean.FALSE;
        Boolean v10_1 = v5_1;
        String v6_0 = 0;
        String v9_0 = 0;
        String v14_1 = 0;
        String v15_0 = 0;
        while (p26.v()) {
            switch (p26.X(this.a)) {
                case -1:
                    p26.Z();
                    p26.f0();
                    break;
                case 0:
                    v5_1 = ((Boolean) this.b.a(p26));
                    if (v5_1 == null) {
                        throw g3.e.j("isCustomer", "isCustomer", p26);
                    } else {
                        v4 &= -2;
                    }
                    break;
                case 1:
                    v6_0 = ((String) this.c.a(p26));
                    if (v6_0 == null) {
                        throw g3.e.j("type", "type", p26);
                    } else {
                        v4 &= -3;
                    }
                    break;
                case 2:
                    v14_1 = ((String) this.c.a(p26));
                    if (v14_1 == null) {
                        throw g3.e.j("question", "question", p26);
                    } else {
                        v4 &= -5;
                    }
                    break;
                case 3:
                    v15_0 = ((String) this.c.a(p26));
                    if (v15_0 == null) {
                        throw g3.e.j("answer", "answer", p26);
                    } else {
                        v4 &= -9;
                    }
                    break;
                case 4:
                    v9_0 = ((String) this.c.a(p26));
                    if (v9_0 == null) {
                        throw g3.e.j("analysis", "analysis", p26);
                    } else {
                        v4 &= -17;
                    }
                    break;
                case 5:
                    v10_1 = ((Boolean) this.b.a(p26));
                    if (v10_1 == null) {
                        throw g3.e.j("resolved", "resolved", p26);
                    } else {
                        v4 &= -33;
                    }
                    break;
                default:
            }
        }
        p26.m();
        if (v4 != -64) {
            String v1_2 = this.d;
            if (v1_2 == null) {
                Class v19 = String;
                Class v21 = String;
                v1_2 = com.yunke.aivoicerecorder.domain.model.CallQCard.getDeclaredConstructor(new Class[] {Boolean.TYPE, g3.e.c}));
                this.d = v1_2;
                z4.j.e("also(...)", v1_2);
            }
            Integer.valueOf(v4);
            String v8 = v15_0;
            com.yunke.aivoicerecorder.domain.model.CallQCard v0_10 = v1_2.newInstance(new Object[] {v5_1, 0}));
            z4.j.e("newInstance(...)", v0_10);
            return ((com.yunke.aivoicerecorder.domain.model.CallQCard) v0_10);
        } else {
            int v12_1 = v5_1.booleanValue();
            z4.j.d("null cannot be cast to non-null type kotlin.String", v6_0);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v14_1);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v15_0);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v9_0);
            return new com.yunke.aivoicerecorder.domain.model.CallQCard(v12_1, v6_0, v14_1, v15_0, v9_0, v10_1.booleanValue());
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.domain.model.CallQCard) p4) == null) {
            NullPointerException v2_5 = new NullPointerException;
            v2_5("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_5;
        } else {
            p3.d();
            p3.u("isCustomer");
            e3.l v1 = this.b;
            v1.e(p3, Boolean.valueOf(((com.yunke.aivoicerecorder.domain.model.CallQCard) p4).a));
            p3.u("type");
            NullPointerException v2_1 = this.c;
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.CallQCard) p4).b);
            p3.u("question");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.CallQCard) p4).c);
            p3.u("answer");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.CallQCard) p4).d);
            p3.u("analysis");
            v2_1.e(p3, ((com.yunke.aivoicerecorder.domain.model.CallQCard) p4).e);
            p3.u("resolved");
            v1.e(p3, Boolean.valueOf(((com.yunke.aivoicerecorder.domain.model.CallQCard) p4).f));
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(31, "GeneratedJsonAdapter(CallQCard)");
    }
}
