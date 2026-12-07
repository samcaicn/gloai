package com.yunke.aivoicerecorder.domain.model;
public final class RecordingDetailJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public final e3.l e;
    public final e3.l f;
    public final e3.l g;
    public final e3.l h;
    public final e3.l i;
    public final e3.l j;
    public final e3.l k;
    public final e3.l l;
    public final e3.l m;
    public final e3.l n;
    public volatile reflect.Constructor o;

    public RecordingDetailJsonAdapter(e3.z p15)
    {
        z4.j.f("moshi", p15);
        int v3 = "chapters";
        Class v5 = "marks";
        String v7 = "customerLink";
        String v9 = "sceneDoc";
        String v11 = "todoExtras";
        this.a = V1.a.n(new String[] {"recording", "summaryHtmlUrl"}));
        l4.w v2 = l4.w.d;
        this.b = p15.b(com.yunke.aivoicerecorder.domain.model.Recording, v2, "recording");
        this.c = p15.b(com.yunke.aivoicerecorder.domain.model.Summary, v2, "summary");
        String v1_4 = new reflect.Type[1];
        v1_4[0] = com.yunke.aivoicerecorder.domain.model.Chapter;
        this.d = p15.b(e3.E.f(java.util.List, v1_4), v2, "chapters");
        String v1_7 = new reflect.Type[1];
        v1_7[0] = com.yunke.aivoicerecorder.domain.model.TranscriptSegment;
        this.e = p15.b(e3.E.f(java.util.List, v1_7), v2, "transcript");
        String v1_11 = new reflect.Type[1];
        v1_11[0] = y3.y;
        this.f = p15.b(e3.E.f(java.util.List, v1_11), v2, "marks");
        String v1_14 = new reflect.Type[1];
        v1_14[0] = com.yunke.aivoicerecorder.domain.model.TodoItem;
        this.g = p15.b(e3.E.f(java.util.List, v1_14), v2, "todos");
        this.h = p15.b(com.yunke.aivoicerecorder.domain.model.CustomerLink, v2, "customerLink");
        this.i = p15.b(com.yunke.aivoicerecorder.domain.model.CallAnalysis, v2, "callAnalysis");
        this.j = p15.b(com.yunke.aivoicerecorder.domain.model.SceneDoc, v2, "sceneDoc");
        this.k = p15.b(com.yunke.aivoicerecorder.domain.model.MeetDoc, v2, "meetDoc");
        e3.l v4_8 = new reflect.Type[2];
        v4_8[0] = String;
        v4_8[1] = com.yunke.aivoicerecorder.domain.model.TodoExtra;
        this.l = p15.b(e3.E.f(java.util.Map, v4_8), v2, "todoExtras");
        String v1_0 = new reflect.Type[2];
        v1_0[0] = String;
        v1_0[1] = String;
        this.m = p15.b(e3.E.f(java.util.Map, v1_0), v2, "photoCaptions");
        this.n = p15.b(String, v2, "summaryHtmlUrl");
        return;
    }

    public final Object a(e3.p p34)
    {
        z4.j.f("reader", p34);
        p34.d();
        Class v2_2 = 0;
        int v3 = -1;
        java.util.Map v4_24 = 0;
        int v5_2 = 0;
        com.yunke.aivoicerecorder.domain.model.Summary v6_2 = 0;
        java.util.List v7_0 = 0;
        java.util.List v8_1 = 0;
        java.util.List v9_1 = 0;
        java.util.List v10_1 = 0;
        com.yunke.aivoicerecorder.domain.model.CustomerLink v11_1 = 0;
        com.yunke.aivoicerecorder.domain.model.CallAnalysis v12_1 = 0;
        java.util.Map v14_1 = 0;
        String v15_1 = 0;
        Class v16_2 = 0;
        while(true) {
            Integer v17_1 = v4_24;
            if (!p34.v()) {
                break;
            }
            switch (p34.X(this.a)) {
                case -1:
                    p34.Z();
                    p34.f0();
                    break;
                case 0:
                    com.yunke.aivoicerecorder.domain.model.MeetDoc v13_5 = ((com.yunke.aivoicerecorder.domain.model.Recording) this.b.a(p34));
                    if (v13_5 == null) {
                        throw g3.e.j("recording", "recording", p34);
                    } else {
                        v4_24 = v13_5;
                    }
                    break;
                case 1:
                    v5_2 = ((com.yunke.aivoicerecorder.domain.model.Summary) this.c.a(p34));
                    v3 &= -3;
                    break;
                case 2:
                    v6_2 = ((java.util.List) this.d.a(p34));
                    if (v6_2 == null) {
                        throw g3.e.j("chapters", "chapters", p34);
                    } else {
                        v3 &= -5;
                    }
                    break;
                case 3:
                    v7_0 = ((java.util.List) this.e.a(p34));
                    if (v7_0 == null) {
                        throw g3.e.j("transcript", "transcript", p34);
                    } else {
                        v3 &= -9;
                    }
                    break;
                case 4:
                    v8_1 = ((java.util.List) this.f.a(p34));
                    if (v8_1 == null) {
                        throw g3.e.j("marks", "marks", p34);
                    } else {
                        v3 &= -17;
                    }
                    break;
                case 5:
                    v9_1 = ((java.util.List) this.g.a(p34));
                    if (v9_1 == null) {
                        throw g3.e.j("todos", "todos", p34);
                    } else {
                        v3 &= -33;
                    }
                    break;
                case 6:
                    v10_1 = ((com.yunke.aivoicerecorder.domain.model.CustomerLink) this.h.a(p34));
                    v3 &= -65;
                    break;
                case 7:
                    v11_1 = ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) this.i.a(p34));
                    v3 &= -129;
                    break;
                case 8:
                    v12_1 = ((com.yunke.aivoicerecorder.domain.model.SceneDoc) this.j.a(p34));
                    v3 &= -257;
                    break;
                case 9:
                    v14_1 = ((com.yunke.aivoicerecorder.domain.model.MeetDoc) this.k.a(p34));
                    v3 &= -513;
                    break;
                case 10:
                    v15_1 = ((java.util.Map) this.l.a(p34));
                    if (v15_1 == null) {
                        throw g3.e.j("todoExtras", "todoExtras", p34);
                    } else {
                        v3 &= -1025;
                    }
                    break;
                case 11:
                    v2_2 = ((java.util.Map) this.m.a(p34));
                    if (v2_2 == null) {
                        throw g3.e.j("photoCaptions", "photoCaptions", p34);
                    } else {
                        v3 &= -2049;
                    }
                    break;
                case 12:
                    v16_2 = ((String) this.n.a(p34));
                    v3 &= -4097;
                    break;
                default:
            }
            v4_24 = v17_1;
        }
        p34.m();
        if (v3 != -8191) {
            int v18_0;
            Class v2_4 = v16_2;
            java.util.Map v4_25 = this.o;
            if (v4_25 != null) {
                v18_0 = v2_4;
            } else {
                Class v20 = java.util.List;
                Class v22 = java.util.List;
                Class v24 = com.yunke.aivoicerecorder.domain.model.CustomerLink;
                Class v26 = com.yunke.aivoicerecorder.domain.model.SceneDoc;
                Class v28 = java.util.Map;
                Class v30 = String;
                v18_0 = v2_4;
                v4_25 = com.yunke.aivoicerecorder.domain.model.RecordingDetail.getDeclaredConstructor(new Class[] {com.yunke.aivoicerecorder.domain.model.Recording, g3.e.c}));
                this.o = v4_25;
                z4.j.e("also(...)", v4_25);
            }
            G0.e v0_15 = v4_25;
            if (v17_1 == null) {
                throw g3.e.e("recording", "recording", p34);
            } else {
                Integer.valueOf(v3);
                java.util.Map v14 = v15_1;
                Class v16 = v18_0;
                G0.e v0_17 = v0_15.newInstance(new Object[] {v17_1, 0}));
                z4.j.e("newInstance(...)", v0_17);
                return ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) v0_17);
            }
        } else {
            if (v17_1 == null) {
                throw g3.e.e("recording", "recording", p34);
            } else {
                z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.Chapter>", v6_2);
                z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.TranscriptSegment>", v7_0);
                z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.TimelineMark>", v8_1);
                z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.TodoItem>", v9_1);
                z4.j.d("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.yunke.aivoicerecorder.domain.model.TodoExtra>", v15_1);
                z4.j.d("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>", v2_2);
                return new com.yunke.aivoicerecorder.domain.model.RecordingDetail(v17_1, v5_2, v6_2, v7_0, v8_1, v9_1, v10_1, v11_1, v12_1, v14_1, v15_1, v2_2, v16_2);
            }
        }
    }

    public final void e(e3.s p3, Object p4)
    {
        z4.j.f("writer", p3);
        if (((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4) == null) {
            NullPointerException v2_1 = new NullPointerException;
            v2_1("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v2_1;
        } else {
            p3.d();
            p3.u("recording");
            this.b.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).a);
            p3.u("summary");
            this.c.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).b);
            p3.u("chapters");
            this.d.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).c);
            p3.u("transcript");
            this.e.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).d);
            p3.u("marks");
            this.f.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).e);
            p3.u("todos");
            this.g.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).f);
            p3.u("customerLink");
            this.h.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).g);
            p3.u("callAnalysis");
            this.i.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).h);
            p3.u("sceneDoc");
            this.j.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).i);
            p3.u("meetDoc");
            this.k.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).j);
            p3.u("todoExtras");
            this.l.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).k);
            p3.u("photoCaptions");
            this.m.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).l);
            p3.u("summaryHtmlUrl");
            this.n.e(p3, ((com.yunke.aivoicerecorder.domain.model.RecordingDetail) p4).m);
            p3.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(37, "GeneratedJsonAdapter(RecordingDetail)");
    }
}
