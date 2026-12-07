package com.yunke.aivoicerecorder.domain.model;
public final class CallAnalysisJsonAdapter extends e3.l {
    public final V1.a a;
    public final e3.l b;
    public final e3.l c;
    public final e3.l d;
    public final e3.l e;
    public final e3.l f;
    public volatile reflect.Constructor g;

    public CallAnalysisJsonAdapter(e3.z p21)
    {
        z4.j.f("moshi", p21);
        com.yunke.aivoicerecorder.domain.model.CallAnalysisJsonAdapter v0_1 = ;
Class v5 = "riskLevel";
        String v7 = "kwPain";
        String v9 = "digest";
        String v11 = "noQuestion";
        String v13 = "risksOpportunities";
        String v15 = "loseWarnAnalysis";
        String v17 = "customerQuestions";
        v0_1.a = V1.a.n(new String[] {"intentLevel", "competitor"}));
        l4.w v4 = l4.w.d;
        v0_1.b = p21.b(String, v4, "intentLevel");
        Class v5_0 = new reflect.Type[1];
        v5_0[0] = String;
        v0_1.c = p21.b(e3.E.f(java.util.List, v5_0), v4, "kwPain");
        Class v5_3 = new reflect.Type[1];
        v5_3[0] = com.yunke.aivoicerecorder.domain.model.CallKv;
        v0_1.d = p21.b(e3.E.f(java.util.List, v5_3), v4, "digest");
        v0_1.e = p21.b(Boolean.TYPE, v4, "noQuestion");
        g3.c v2_6 = new reflect.Type[1];
        v2_6[0] = com.yunke.aivoicerecorder.domain.model.CallQCard;
        v0_1.f = p21.b(e3.E.f(java.util.List, v2_6), v4, "customerQuestions");
        return;
    }

    public final Object a(e3.p p52)
    {
        z4.j.f("reader", p52);
        p52.d();
        String v3_2 = 0;
        String v16_2 = Boolean.FALSE;
        Class v2_3 = 0;
        String v5_0 = 0;
        String v6_0 = 0;
        String v7_0 = 0;
        String v8_0 = 0;
        java.util.List v9_0 = 0;
        java.util.List v10_0 = 0;
        java.util.List v11_0 = 0;
        String v12_0 = 0;
        com.yunke.aivoicerecorder.domain.model.CallAnalysis v14_2 = 0;
        String v15_0 = 0;
        java.util.List v29_1 = 0;
        Class v32_1 = 0;
        Class v33_1 = 0;
        int v13_1 = -1;
        String v4_2 = 0;
        while (p52.v()) {
            String v5_7;
            int v28_0 = v5_0;
            switch (p52.X(this.a)) {
                case -1:
                    p52.Z();
                    p52.f0();
                    break;
                case 0:
                    v15_0 = ((String) this.b.a(p52));
                    if (v15_0 == null) {
                        throw g3.e.j("intentLevel", "intentLevel", p52);
                    } else {
                        v13_1 &= -2;
                    }
                    break;
                case 1:
                    v6_0 = ((String) this.b.a(p52));
                    if (v6_0 == null) {
                        throw g3.e.j("intentAnalysis", "intentAnalysis", p52);
                    } else {
                        v13_1 &= -3;
                    }
                    break;
                case 2:
                    v7_0 = ((String) this.b.a(p52));
                    if (v7_0 == null) {
                        throw g3.e.j("riskLevel", "riskLevel", p52);
                    } else {
                        v13_1 &= -5;
                    }
                    break;
                case 3:
                    v8_0 = ((String) this.b.a(p52));
                    if (v8_0 == null) {
                        throw g3.e.j("riskAnalysis", "riskAnalysis", p52);
                    } else {
                        v13_1 &= -9;
                    }
                    break;
                case 4:
                    v9_0 = ((java.util.List) this.c.a(p52));
                    if (v9_0 == null) {
                        throw g3.e.j("kwPain", "kwPain", p52);
                    } else {
                        v13_1 &= -17;
                    }
                    break;
                case 5:
                    v10_0 = ((java.util.List) this.c.a(p52));
                    if (v10_0 == null) {
                        throw g3.e.j("kwNeed", "kwNeed", p52);
                    } else {
                        v13_1 &= -33;
                    }
                    break;
                case 6:
                    v11_0 = ((java.util.List) this.d.a(p52));
                    if (v11_0 == null) {
                        throw g3.e.j("digest", "digest", p52);
                    } else {
                        v13_1 &= -65;
                    }
                    break;
                case 7:
                    v12_0 = ((String) this.b.a(p52));
                    if (v12_0 == null) {
                        throw g3.e.j("persona", "persona", p52);
                    } else {
                        v13_1 &= -129;
                    }
                    break;
                case 8:
                    v16_2 = ((Boolean) this.e.a(p52));
                    if (v16_2 == null) {
                        throw g3.e.j("noQuestion", "noQuestion", p52);
                    } else {
                        v13_1 &= -257;
                    }
                    break;
                case 9:
                    v14_2 = ((String) this.b.a(p52));
                    if (v14_2 == null) {
                        throw g3.e.j("nextActions", "nextActions", p52);
                    } else {
                        v13_1 &= -513;
                    }
                    break;
                case 10:
                    v3_2 = ((String) this.b.a(p52));
                    if (v3_2 == null) {
                        throw g3.e.j("risksOpportunities", "risksOpportunities", p52);
                    } else {
                        v13_1 &= -1025;
                    }
                    break;
                case 11:
                    v2_3 = ((String) this.b.a(p52));
                    if (v2_3 == null) {
                        throw g3.e.j("loseWarnReason", "loseWarnReason", p52);
                    } else {
                        v13_1 &= -2049;
                    }
                    break;
                case 12:
                    v4_2 = ((String) this.b.a(p52));
                    if (v4_2 == null) {
                        throw g3.e.j("loseWarnAnalysis", "loseWarnAnalysis", p52);
                    } else {
                        v13_1 &= -4097;
                    }
                    break;
                case 13:
                    v5_0 = ((String) this.b.a(p52));
                    if (v5_0 == null) {
                        throw g3.e.j("riskTopic", "riskTopic", p52);
                    } else {
                        v13_1 &= -8193;
                    }
                    break;
                case 14:
                    v29_1 = ((java.util.List) this.f.a(p52));
                    if (v29_1 == null) {
                        throw g3.e.j("customerQuestions", "customerQuestions", p52);
                    } else {
                        v13_1 &= -16385;
                    }
                    break;
                case 15:
                    v32_1 = ((java.util.List) this.f.a(p52));
                    if (v32_1 == null) {
                        throw g3.e.j("staffQuestions", "staffQuestions", p52);
                    } else {
                        v5_7 = -32769;
                        v13_1 &= v5_7;
                    }
                    break;
                case 16:
                    v33_1 = ((java.util.List) this.d.a(p52));
                    if (v33_1 == null) {
                        throw g3.e.j("competitor", "competitor", p52);
                    } else {
                        v5_7 = -65537;
                    }
                    break;
                default:
            }
            v5_0 = v28_0;
        }
        int v28_1 = v5_0;
        p52.m();
        if (v13_1 != -131072) {
            String v25_1 = v3_2;
            String v27_1 = v4_2;
            String v17_2 = v7_0;
            java.util.List v19_1 = v9_0;
            java.util.List v21_1 = v11_0;
            java.util.List v31_1 = v33_1;
            String v1_5 = this.g;
            if (v1_5 == null) {
                Class v34 = String;
                Class v36 = java.util.List;
                Class v38 = java.util.List;
                Class v40 = Boolean.TYPE;
                Class v42 = String;
                Class v44 = String;
                Class v46 = java.util.List;
                Class v48 = java.util.List;
                v1_5 = com.yunke.aivoicerecorder.domain.model.CallAnalysis.getDeclaredConstructor(new Class[] {String, g3.e.c}));
                this.g = v1_5;
                z4.j.e("also(...)", v1_5);
            }
            Integer.valueOf(v13_1);
            String v7 = v17_2;
            java.util.List v9 = v19_1;
            java.util.List v11 = v21_1;
            String v15 = v25_1;
            String v17 = v27_1;
            java.util.List v19 = v29_1;
            java.util.List v21 = v31_1;
            com.yunke.aivoicerecorder.domain.model.CallAnalysis v0_40 = v1_5.newInstance(new Object[] {v15_0, 0}));
            z4.j.e("newInstance(...)", v0_40);
            return ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) v0_40);
        } else {
            z4.j.d("null cannot be cast to non-null type kotlin.String", v15_0);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v6_0);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v7_0);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v8_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v9_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", v10_0);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.CallKv>", v11_0);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v12_0);
            int v23_0 = v16_2.booleanValue();
            z4.j.d("null cannot be cast to non-null type kotlin.String", v14_2);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v3_2);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v2_3);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v4_2);
            z4.j.d("null cannot be cast to non-null type kotlin.String", v28_1);
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.CallQCard>", v29_1);
            com.yunke.aivoicerecorder.domain.model.CallAnalysis v0_2 = v32_1;
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.CallQCard>", v0_2);
            String v1_3 = v33_1;
            z4.j.d("null cannot be cast to non-null type kotlin.collections.List<com.yunke.aivoicerecorder.domain.model.CallKv>", v1_3);
            return new com.yunke.aivoicerecorder.domain.model.CallAnalysis(v15_0, v6_0, v7_0, v8_0, v9_0, v10_0, v11_0, v12_0, v23_0, v14_2, v3_2, v2_3, v4_2, v28_1, v29_1, v0_2, v1_3);
        }
    }

    public final void e(e3.s p5, Object p6)
    {
        z4.j.f("writer", p5);
        if (((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6) == null) {
            NullPointerException v4_1 = new NullPointerException;
            v4_1("value_ was null! Wrap in .nullSafe() to write nullable values.");
            throw v4_1;
        } else {
            p5.d();
            p5.u("intentLevel");
            e3.l v1 = this.b;
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).a);
            p5.u("intentAnalysis");
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).b);
            p5.u("riskLevel");
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).c);
            p5.u("riskAnalysis");
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).d);
            p5.u("kwPain");
            e3.l v2_0 = this.c;
            v2_0.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).e);
            p5.u("kwNeed");
            v2_0.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).f);
            p5.u("digest");
            e3.l v2_1 = this.d;
            v2_1.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).g);
            p5.u("persona");
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).h);
            p5.u("noQuestion");
            this.e.e(p5, Boolean.valueOf(((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).i));
            p5.u("nextActions");
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).j);
            p5.u("risksOpportunities");
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).k);
            p5.u("loseWarnReason");
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).l);
            p5.u("loseWarnAnalysis");
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).m);
            p5.u("riskTopic");
            v1.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).n);
            p5.u("customerQuestions");
            NullPointerException v4_2 = this.f;
            v4_2.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).o);
            p5.u("staffQuestions");
            v4_2.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).p);
            p5.u("competitor");
            v2_1.e(p5, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p6).q);
            p5.f();
            return;
        }
    }

    public final String toString()
    {
        return R.Z.j(34, "GeneratedJsonAdapter(CallAnalysis)");
    }
}
