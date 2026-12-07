package com.yunke.api.home.model;
public final class PublicVoiceKt {
    private static final java.util.Map PUBLIC_VOICE_LANGUAGE_LABELS;

    static PublicVoiceKt()
    {
        kotlin.Pair v2 = kotlin.f.a("zh-cn", "中文");
        kotlin.f.a("en", "英语");
        kotlin.f.a("ja", "日语");
        kotlin.f.a("id", "印尼语");
        kotlin.f.a("es-mx", "西班牙语(墨西哥)");
        kotlin.f.a("ko", "韩语");
        kotlin.f.a("vi", "越南语");
        kotlin.f.a("th", "泰语");
        com.yunke.api.home.model.PublicVoiceKt.PUBLIC_VOICE_LANGUAGE_LABELS = kotlin.collections.e0.j(new kotlin.Pair[] {v2, kotlin.f.a("pt-br", "葡萄牙语(巴西)")}));
        return;
    }

    public static final String formatPublicVoiceLanguages(String p18)
    {
        if ((p18 != null) && (!kotlin.text.StringsKt__StringsKt.W(p18))) {
            String v3_3 = new char[1];
            int v8 = 0;
            v3_3[0] = 44;
            String v1_0 = kotlin.text.StringsKt__StringsKt.y0(p18, v3_3, 0, 0, 6, 0);
            boolean v2_2 = new java.util.ArrayList(kotlin.collections.p.t(v1_0, 10));
            String v1_1 = v1_0.iterator();
            while (v1_1.hasNext()) {
                v2_2.add(kotlin.text.StringsKt__StringsKt.T0(((String) v1_1.next())).toString());
            }
            String v1_3 = new java.util.ArrayList();
            String v4_3 = v2_2.size();
            String v5_1 = 0;
            while (v5_1 < v4_3) {
                String v6_2 = v2_2.get(v5_1);
                v5_1++;
                if (((String) v6_2).length() > 0) {
                    v1_3.add(v6_2);
                }
            }
            java.util.ArrayList v9_1 = new java.util.ArrayList(kotlin.collections.p.t(v1_3, 10));
            boolean v2_4 = v1_3.size();
            while (v8 < v2_4) {
                String v3_1 = v1_3.get(v8);
                v8++;
                String v3_2 = ((String) v3_1);
                String v5_3 = v3_2.toLowerCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "toLowerCase(...)");
                String v4_6 = ((String) com.yunke.api.home.model.PublicVoiceKt.PUBLIC_VOICE_LANGUAGE_LABELS.get(v5_3));
                if (v4_6 != null) {
                    v3_2 = v4_6;
                }
                v9_1.add(v3_2);
            }
            String v1_5 = kotlin.collections.CollectionsKt___CollectionsKt.k0(v9_1, "、", 0, 0, 0, 0, 0, 62, 0);
            if (!kotlin.text.StringsKt__StringsKt.W(v1_5)) {
                return v1_5;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
