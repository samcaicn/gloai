package com.yunke.tts;
public final class TextSegmenter {
    public static final com.yunke.tts.TextSegmenter$Companion Companion;
    public static final java.util.Set a;
    public static final java.util.Set b;

    static TextSegmenter()
    {
        com.yunke.tts.TextSegmenter.Companion = new com.yunke.tts.TextSegmenter$Companion(0);
        Character v1_2 = Character.valueOf(12290);
        Character.valueOf(65281);
        Character.valueOf(65311);
        Character.valueOf(46);
        Character.valueOf(33);
        com.yunke.tts.TextSegmenter.a = kotlin.collections.k0.h(new Character[] {v1_2, Character.valueOf(63)}));
        Character v1_1 = Character.valueOf(65292);
        Character.valueOf(65307);
        Character.valueOf(65306);
        Character.valueOf(44);
        Character.valueOf(59);
        com.yunke.tts.TextSegmenter.b = kotlin.collections.k0.h(new Character[] {v1_1, Character.valueOf(58)}));
        return;
    }

    public TextSegmenter()
    {
        return;
    }

    public static synthetic java.util.List f(com.yunke.tts.TextSegmenter p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 100;
        }
        return p0.e(p1, p2);
    }

    public final java.util.List a(String p4, com.yunke.tts.TextSegmenter$SegmentType p5)
    {
        if (!kotlin.text.StringsKt__StringsKt.W(p4)) {
            kotlin.NoWhenBranchMatchedException v3_1;
            kotlin.NoWhenBranchMatchedException v3_6 = com.yunke.tts.TextSegmenter$c.a[p5.ordinal()];
            if (v3_6 == 1) {
                v3_1 = com.yunke.tts.TextSegmenter$BreakPointType.SENTENCE_END;
            } else {
                if (v3_6 == 2) {
                    v3_1 = com.yunke.tts.TextSegmenter$BreakPointType.HALF_SENTENCE_END;
                } else {
                    if (v3_6 != 3) {
                        kotlin.NoWhenBranchMatchedException v3_2 = new kotlin.NoWhenBranchMatchedException;
                        v3_2();
                        throw v3_2;
                    } else {
                        v3_1 = com.yunke.tts.TextSegmenter$BreakPointType.PARAGRAPH_END;
                    }
                }
            }
            return kotlin.collections.n.e(new com.yunke.tts.TextSegmenter$a((p4.length() - 1), v3_1, 0));
        } else {
            return kotlin.collections.o.j();
        }
    }

    public final com.yunke.tts.TextSegmenter$b b(String p13, com.yunke.tts.TextSegmenter$SegmentType p14, int p15, int p16)
    {
        return new com.yunke.tts.TextSegmenter$b(this.d(p15, p13), p13, p14, p15, (p15 + p13.length()), this.a(p13, p14), p16, 0, 0, 384, 0);
    }

    public final com.yunke.tts.TextSegmenter$SegmentType c(String p1)
    {
        if (!kotlin.text.StringsKt__StringsKt.W(p1)) {
            com.yunke.tts.TextSegmenter$SegmentType v0_9 = kotlin.text.v.c1(kotlin.text.StringsKt__StringsKt.U0(p1).toString());
            if (v0_9 == null) {
                return com.yunke.tts.TextSegmenter$SegmentType.PARAGRAPH;
            } else {
                if (!com.yunke.tts.TextSegmenter.a.contains(v0_9)) {
                    if (!com.yunke.tts.TextSegmenter.b.contains(v0_9)) {
                        return com.yunke.tts.TextSegmenter$SegmentType.PARAGRAPH;
                    } else {
                        return com.yunke.tts.TextSegmenter$SegmentType.HALF_SENTENCE;
                    }
                } else {
                    return com.yunke.tts.TextSegmenter$SegmentType.SENTENCE;
                }
            }
        } else {
            return com.yunke.tts.TextSegmenter$SegmentType.PARAGRAPH;
        }
    }

    public final String d(int p2, String p3)
    {
        String v1_4 = kotlin.text.v.d1(p3, 20);
        StringBuilder v3_4 = new StringBuilder();
        v3_4.append(p2);
        v3_4.append(v1_4);
        String v1_3 = kotlin.UInt.e(kotlin.UInt.b(v3_4.toString().hashCode()));
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("seg_");
        v3_2.append(p2);
        v3_2.append("_");
        v3_2.append(v1_3);
        return v3_2.toString();
    }

    public final java.util.List e(String p21, int p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "script");
        if (!kotlin.text.StringsKt__StringsKt.W(p21)) {
            java.util.ArrayList v0_3 = new java.util.ArrayList();
            timber.log.Timber$b v1_1 = this.g(p21).iterator();
            int v3_0 = 0;
            int v11 = 0;
            while (v1_1.hasNext()) {
                int v4_4 = ((kotlin.Pair) v1_1.next());
                int vtmp8 = ((Number) v4_4.component1()).intValue();
                int v4_6 = ((String) v4_4.component2());
                if (!kotlin.text.StringsKt__StringsKt.W(v4_6)) {
                    int v4_7 = this.h(v4_6, vtmp8);
                    int v16 = v4_7.size();
                    java.util.Iterator v17 = v4_7.iterator();
                    int v10 = v3_0;
                    int v3_6 = 0;
                    while (v17.hasNext()) {
                        Object[] v12;
                        int v18 = (v3_6 + 1);
                        int v4_9 = v17.next();
                        if (v3_6 != (v16 - 1)) {
                            v12 = 0;
                        } else {
                            v12 = 1;
                        }
                        int v19 = (v10 + 1);
                        v0_3.add(com.yunke.tts.TextSegmenter$b.b(((com.yunke.tts.TextSegmenter$b) v4_9), 0, 0, 0, 0, 0, 0, v10, v11, v12, 63, 0));
                        v3_6 = v18;
                        v10 = v19;
                    }
                    v11++;
                    v3_0 = v10;
                }
            }
            timber.log.Timber$b v1_3 = timber.log.Timber.a.v("TextSegmenter");
            int v3_2 = v0_3.size();
            int v4_2 = new StringBuilder();
            v4_2.append("总共分割为 ");
            v4_2.append(v3_2);
            v4_2.append(" 个句子，");
            v4_2.append(v11);
            v4_2.append(" 个段落");
            Object[] v2_1 = new Object[0];
            v1_3.a(v4_2.toString(), v2_1);
            return v0_3;
        } else {
            return kotlin.collections.o.j();
        }
    }

    public final java.util.List g(String p6)
    {
        this = new java.util.ArrayList;
        this();
        int v1_1 = 0;
        java.util.Iterator v6_2 = new kotlin.text.Regex("[\r\n]+").split(p6, 0).iterator();
        while (v6_2.hasNext()) {
            int v0_2 = ((String) v6_2.next());
            if (!kotlin.text.StringsKt__StringsKt.W(v0_2)) {
                this.add(new kotlin.Pair(Integer.valueOf(v1_1), kotlin.text.StringsKt__StringsKt.T0(v0_2).toString()));
            }
            v1_1 += (v0_2.length() + 1);
        }
        return this;
    }

    public final java.util.List h(String p11, int p12)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        StringBuilder v1_1 = new StringBuilder();
        int v2 = p11.length();
        int v5_2 = p12;
        int v4 = 0;
        while (v4 < v2) {
            int v8_4;
            String v6_0 = p11.charAt(v4);
            v1_1.append(v6_0);
            com.yunke.tts.TextSegmenter$SegmentType v7_1 = com.yunke.tts.TextSegmenter.a.contains(Character.valueOf(v6_0));
            String v6_2 = com.yunke.tts.TextSegmenter.b.contains(Character.valueOf(v6_0));
            if (v4 != (p11.length() - 1)) {
                v8_4 = 0;
            } else {
                v8_4 = 1;
            }
            if ((((v7_1 != null) || ((v6_2 != null) && (v1_1.length() >= 100))) || (v8_4 != 0)) && (!kotlin.text.StringsKt__StringsKt.W(v1_1))) {
                String v6_5 = v1_1.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "toString(...)");
                v0_1.add(this.b(v6_5, this.c(v6_5), v5_2, 0));
                v5_2 = ((p12 + v4) + 1);
                kotlin.text.p.i(v1_1);
            }
            v4++;
        }
        return v0_1;
    }
}
