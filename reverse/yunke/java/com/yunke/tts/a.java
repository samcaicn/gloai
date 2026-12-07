package com.yunke.tts;
public final class a {
    public static final com.yunke.tts.a a;
    public static final java.util.Map b;
    public static final java.util.Map c;

    static a()
    {
        com.yunke.tts.a.a = new com.yunke.tts.a();
        kotlin.Pair v3 = "{userName}的问题很有意思，";
        java.util.List v5 = "{userName}提出了一个好问题，";
        String v7 = "感谢{userName}的互动，";
        kotlin.Pair v2_5 = kotlin.f.a(com.yunke.tts.PrefixType.THANK_USER, kotlin.collections.o.m(new String[] {"感谢{userName}的提问，", "感谢{userName}的支持，"})));
        v5 = "{userName}这个问题我来回答，";
        v7 = "让我来回应{userName}这个问题，";
        String v9 = "好的，{userName}，我来详细说明，";
        kotlin.f.a(com.yunke.tts.PrefixType.ANSWER_QUESTION, kotlin.collections.o.m(new String[] {"好的，我来回答一下{userName}的问题，", "好的，我来给{userName}讲讲，"})));
        String v6 = "稍等一会，";
        String v8 = "稍等几秒钟，";
        String v10 = "稍等，我查一下，";
        kotlin.f.a(com.yunke.tts.PrefixType.WAIT_A_MOMENT, kotlin.collections.o.m(new String[] {"稍等一下，", "稍等，我确认一下，"})));
        v7 = "欢迎{userName}的到来，";
        v9 = "欢迎新伙伴{userName}，";
        String v11 = "欢迎{userName}进入直播间，";
        kotlin.f.a(com.yunke.tts.PrefixType.GREETING, kotlin.collections.o.m(new String[] {"欢迎{userName}来到直播间，", "{userName}，热烈欢迎你，"})));
        v8 = "明白了，";
        v10 = "收到啦，";
        String v12 = "收到收到，";
        kotlin.f.a(com.yunke.tts.PrefixType.RECEIVED, kotlin.collections.o.m(new String[] {"收到，", "好的，了解，"})));
        v9 = "问题问得很棒，";
        v11 = "问得非常好，";
        String v13 = "问题问得很到位，";
        com.yunke.tts.a.b = kotlin.collections.e0.j(new kotlin.Pair[] {v2_5, kotlin.f.a(com.yunke.tts.PrefixType.GOOD_QUESTION, kotlin.collections.o.m(new String[] {"这个问题问得好，", "问得很专业，"})))}));
        v3 = "好的，继续。";
        v5 = "我们继续刚才的内容。";
        v7 = "我们继续讲下去。";
        kotlin.Pair v4 = "回到我们的话题。";
        v6 = "让我们回到正题。";
        v8 = "回到我们刚才讲的。";
        v5 = "继续往下讲。";
        v7 = "继续内容。";
        v9 = "继续我们的介绍。";
        v6 = "谢谢各位的关注。";
        v8 = "谢谢大家的陪伴。";
        v10 = "谢谢大家的参与。";
        v7 = "希望对你有用。";
        v9 = "希望有所帮助。";
        v11 = "希望对你有价值。";
        com.yunke.tts.a.c = kotlin.collections.e0.j(new kotlin.Pair[] {kotlin.f.a(com.yunke.tts.SuffixType.CONTINUE_SCRIPT, kotlin.collections.o.m(new String[] {"好，我们继续。", "好，我继续讲解。"}))), kotlin.f.a(com.yunke.tts.SuffixType.BACK_TO_TOPIC, kotlin.collections.o.m(new String[] {"回到刚才的内容。", "回到主要话题。"}))), kotlin.f.a(com.yunke.tts.SuffixType.NEXT_TOPIC, kotlin.collections.o.m(new String[] {"继续我们的讨论。", "让我们接着往下聊。"}))), kotlin.f.a(com.yunke.tts.SuffixType.THANKS, kotlin.collections.o.m(new String[] {"谢谢大家的关注。", "感谢大家的支持。"}))), kotlin.f.a(com.yunke.tts.SuffixType.HOPE_HELPFUL, kotlin.collections.o.m(new String[] {"希望对你有帮助。", "希望对你有助力。"})))}));
        return;
    }

    private a()
    {
        return;
    }

    public final java.util.List a(com.yunke.tts.PrefixType p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        switch (com.yunke.tts.a$a.a[p3.ordinal()]) {
            case 1:
                return kotlin.collections.o.j();
            case 2:
                return this.e(Integer.valueOf(com.yunke.tts.R$array.phrase_prefix_thank_user), ((java.util.List) com.yunke.tts.a.b.get(p3)));
            case 3:
                return this.e(Integer.valueOf(com.yunke.tts.R$array.phrase_prefix_answer_question), ((java.util.List) com.yunke.tts.a.b.get(p3)));
            case 4:
                return this.e(Integer.valueOf(com.yunke.tts.R$array.phrase_prefix_wait_a_moment), ((java.util.List) com.yunke.tts.a.b.get(p3)));
            case 5:
                return this.e(Integer.valueOf(com.yunke.tts.R$array.phrase_prefix_greeting), ((java.util.List) com.yunke.tts.a.b.get(p3)));
            case 6:
                return this.e(Integer.valueOf(com.yunke.tts.R$array.phrase_prefix_received), ((java.util.List) com.yunke.tts.a.b.get(p3)));
            case 7:
                return this.e(Integer.valueOf(com.yunke.tts.R$array.phrase_prefix_good_question), ((java.util.List) com.yunke.tts.a.b.get(p3)));
            default:
                java.util.List v2_8 = new kotlin.NoWhenBranchMatchedException;
                v2_8();
                throw v2_8;
        }
    }

    public final java.util.List b(com.yunke.tts.SuffixType p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        switch (com.yunke.tts.a$a.b[p3.ordinal()]) {
            case 1:
            case 2:
                return kotlin.collections.o.j();
            case 3:
                return this.e(Integer.valueOf(com.yunke.tts.R$array.phrase_suffix_continue_script), ((java.util.List) com.yunke.tts.a.c.get(p3)));
            case 4:
                return this.e(Integer.valueOf(com.yunke.tts.R$array.phrase_suffix_back_to_topic), ((java.util.List) com.yunke.tts.a.c.get(p3)));
            case 5:
                return this.e(Integer.valueOf(com.yunke.tts.R$array.phrase_suffix_next_topic), ((java.util.List) com.yunke.tts.a.c.get(p3)));
            case 6:
                return this.e(Integer.valueOf(com.yunke.tts.R$array.phrase_suffix_thanks), ((java.util.List) com.yunke.tts.a.c.get(p3)));
            case 7:
                return this.e(Integer.valueOf(com.yunke.tts.R$array.phrase_suffix_hope_helpful), ((java.util.List) com.yunke.tts.a.c.get(p3)));
            default:
                java.util.List v2_7 = new kotlin.NoWhenBranchMatchedException;
                v2_7();
                throw v2_7;
        }
    }

    public final String c(com.yunke.tts.PrefixType p2, java.util.Map p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "variables");
        String v2_3 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.t0(this.a(p2), kotlin.random.Random.Default));
        if (v2_3 != null) {
            return this.f(v2_3, p3);
        } else {
            return "";
        }
    }

    public final String d(com.yunke.tts.SuffixType p2, java.util.Map p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "variables");
        String v2_3 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.t0(this.b(p2), kotlin.random.Random.Default));
        if (v2_3 != null) {
            return this.f(v2_3, p3);
        } else {
            return "";
        }
    }

    public final java.util.List e(Integer p3, java.util.List p4)
    {
        java.util.List v3_2;
        java.util.List v2_0 = 0;
        if (p3 == null) {
            v3_2 = 0;
        } else {
            android.content.res.Resources v0_2 = com.yunke.tts.TTSConfig.a;
            if (v0_2.e() == null) {
                p3 = 0;
            }
            if (p3 == null) {
            } else {
                java.util.List v3_3 = p3.intValue();
                android.content.res.Resources v0_0 = v0_2.e();
                if (v0_0 == null) {
                } else {
                    android.content.res.Resources v0_1 = v0_0.getResources();
                    if (v0_1 == null) {
                    } else {
                        java.util.List v3_1 = v0_1.getStringArray(v3_3);
                        if (v3_1 == null) {
                        } else {
                            v3_2 = kotlin.collections.i.X(v3_1);
                        }
                    }
                }
            }
        }
        if ((v3_2 != null) && (!v3_2.isEmpty())) {
            v2_0 = v3_2;
        }
        if (v2_0 != null) {
            return v2_0;
        } else {
            if (p4 != null) {
                return p4;
            } else {
                return kotlin.collections.o.j();
            }
        }
    }

    public final String f(String p7, java.util.Map p8)
    {
        String v6_2 = p8.entrySet().iterator();
        String v0 = p7;
        while (v6_2.hasNext()) {
            String v7_3 = ((java.util.Map$Entry) v6_2.next());
            String v8_2 = ((String) v7_3.getKey());
            String v2_1 = ((String) v7_3.getValue());
            String v7_6 = new StringBuilder();
            v7_6.append("{");
            v7_6.append(v8_2);
            v7_6.append("}");
            v0 = kotlin.text.t.B(v0, v7_6.toString(), v2_1, 0, 4, 0);
        }
        String v6_3 = new kotlin.text.Regex;
        v6_3("\\{\\w+\\}");
        return v6_3.replace(v0, "");
    }
}
