package com.yunke.aivoicerecorder.domain.model;
public final class XyConversationRecordJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public volatile reflect.Constructor e;

    public XyConversationRecordJsonAdapter(e3.z p6)
    {
        z4.j.f("moshi", p6);
        this.a = V1.a.n(new String[] {"conversationId", "title", "updatedAtMs", "messages"}));
        l4.w v4 = l4.w.d;
        this.b = p6.b(String, v4, "conversationId");
        this.c = p6.b(Long.TYPE, v4, "updatedAtMs");
        g3.c v0_5 = new reflect.Type[1];
        v0_5[0] = com.yunke.aivoicerecorder.domain.model.XyChatLine;
        this.d = p6.b(e3.E.f(java.util.List, v0_5), v4, "messages");
        return;
    }

    public final Object a(e3.p p20)
    {
        z4.j.f("reader", p20);
        p20.d();
        String v4_1 = 0;
        Long v5_2 = 0;
        int v6_2 = 0;
        java.util.List v7_0 = 0;
        int v2_0 = -1;
        while (p20.v()) {
            Integer v8_3 = p20.X(this.a);
            if (v8_3 == -1) {
                p20.Z();
                p20.f0();
            } else {
                if (v8_3 == null) {
                    v4_1 = ((String) this.b.a(p20));
                    if (v4_1 == null) {
                        throw g3.e.j("conversationId", "conversationId", p20);
                    }
                } else {
                    if (v8_3 == 1) {
                        v5_2 = ((String) this.b.a(p20));
                        if (v5_2 == null) {
                            throw g3.e.j("title", "title", p20);
                        }
                    } else {
                        if (v8_3 == 2) {
                            v6_2 = ((Long) this.c.a(p20));
                            if (v6_2 == 0) {
                                throw g3.e.j("updatedAtMs", "updatedAtMs", p20);
                            }
                        } else {
                            if (v8_3 == 3) {
                                v7_0 = ((java.util.List) this.d.a(p20));
                                if (v7_0 == null) {
                                    throw g3.e.j("messages", "messages", p20);
                                } else {
                                    v2_0 = -9;
                                }
                            }
                        }
                    }
                }
            }
        }
        p20.m();
        if (v2_0 != -9) {
            int v3_0 = v6_2;
            int v6_3 = v5_2;
            Long v5_3 = v4_1;
            String v4_2 = this.e;
            if (v4_2 == null) {
                Class v15 = Long.TYPE;
                v4_2 = com.yunke.aivoicerecorder.domain.model.XyConversationRecord.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.e = v4_2;
                z4.j.e("also(...)", v4_2);
            }
            G0.e v0_7 = v4_2;
            if (v5_3 == null) {
                throw g3.e.e("conversationId", "conversationId", p20);
            } else {
                if (v6_3 == 0) {
                    throw g3.e.e("title", "title", p20);
                } else {
                    if (v3_0 == 0) {
                        throw g3.e.e("updatedAtMs", "updatedAtMs", p20);
                    } else {
                        Integer.valueOf(v2_0);
                        int v6 = v3_0;
                        G0.e v0_11 = v0_7.newInstance(new Object[] {v5_3, 0}));
                        z4.j.e("newInstance(...)", v0_11);
                        return ((com.yunke.aivoicerecorder.domain.model.XyConversationRecord) v0_11);
                    }
                }
            }
        } else {
            int v3_2 = v6_2;
            int v6_4 = v5_2;
            Long v5_4 = v4_1;
            if (v5_4 == null) {
                throw g3.e.e("conversationId", "conversationId", p20);
            } else {
                if (v6_4 == 0) {
                    throw g3.e.e("title", "title", p20);
                } else {
                    if (v3_2 == 0) {
                        throw g3.e.e("updatedAtMs", "updatedAtMs", p20);
                    } else {
                        G0.e v0_16 = v3_2.longValue();
                        z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.XyChatLine>", v7_0);
                        return new com.yunke.aivoicerecorder.domain.model.XyConversationRecord(v5_4, v6_4, v0_16, v7_0);
                    }
                }
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.domain.model.XyConversationRecord) p4) == null) {
            NullPointerException v2_2 = new NullPointerException;
            v2_2("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_2;
        } else {
            p3.d();
            p3.u("conversationId");
            e3.l v1_0 = this.b;
            v1_0.e(p3, ((com.yunke.aivoicerecorder.domain.model.XyConversationRecord) p4).a);
            p3.u("title");
            v1_0.e(p3, ((com.yunke.aivoicerecorder.domain.model.XyConversationRecord) p4).b);
            p3.u("updatedAtMs");
            this.c.e(p3, Long.valueOf(((com.yunke.aivoicerecorder.domain.model.XyConversationRecord) p4).c));
            p3.u("messages");
            this.d.e(p3, ((com.yunke.aivoicerecorder.domain.model.XyConversationRecord) p4).d);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(42, "GeneratedJsonAdapter(XyConversationRecord)");
    }
}
