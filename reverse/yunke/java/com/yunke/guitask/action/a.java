package com.yunke.guitask.action;
public final class a {
    public static final com.yunke.guitask.action.a a;
    public static final java.util.Set b;

    static a()
    {
        com.yunke.guitask.action.a.a = new com.yunke.guitask.action.a();
        String v3 = "type";
        String v5 = "open_app";
        String v7 = "force_stop_app";
        String v9 = "press_home";
        com.yunke.guitask.action.a.b = kotlin.collections.k0.h(new String[] {"click", "finished"}));
        return;
    }

    private a()
    {
        return;
    }

    public final kotlin.Pair a(int p5, int p6, int p7, int p8)
    {
        return new kotlin.Pair(Integer.valueOf(((int) ((((double) p5) / 4652007308841189376) * ((double) p7)))), Integer.valueOf(((int) ((((double) p6) / 4652007308841189376) * ((double) p8)))));
    }

    public final com.yunke.guitask.api.ParsedAction b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        com.yunke.guitask.api.ParsedAction v0_1 = this.d(p2);
        if (v0_1 == null) {
            int v1_1 = this.c(p2);
            if (v1_1 == 0) {
                return 0;
            } else {
                return v1_1;
            }
        } else {
            return v0_1;
        }
    }

    public final com.yunke.guitask.api.ParsedAction c(String p11)
    {
        com.yunke.guitask.api.ParsedAction v0_2;
        com.yunke.guitask.api.ParsedAction v0_10 = java.util.regex.Pattern.compile("Action:\\s*([^\\n]+)", 2).matcher(p11);
        if (!v0_10.find()) {
            v0_2 = p11;
        } else {
            com.yunke.guitask.api.ParsedAction v0_3 = v0_10.group(1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "group(...)");
            v0_2 = kotlin.text.StringsKt__StringsKt.T0(v0_3).toString();
        }
        com.yunke.guitask.api.ParsedAction v0_5 = java.util.regex.Pattern.compile("(?<![\一-\龥a-zA-Z0-9_])([a-zA-Z_][a-zA-Z0-9_]*)\\s*\\(([^)]*)\\)").matcher(v0_2);
        java.util.regex.MatchResult v2_0 = 0;
        while (v0_5.find()) {
            v2_0 = v0_5.toMatchResult();
        }
        if (v2_0 == null) {
            String v11_2 = java.util.regex.Pattern.compile("([a-zA-Z_][a-zA-Z0-9_]*)\\s*\\(([^)]*)\\)").matcher(p11);
            com.yunke.guitask.api.ParsedAction v0_1 = 0;
            while (v11_2.find()) {
                v0_1 = v11_2.toMatchResult();
            }
            if (v0_1 != null) {
                v2_0 = v0_1;
            }
        }
        if (v2_0 != null) {
            String v11_3 = v2_0.group(1);
            com.yunke.guitask.api.ParsedAction v0_9 = v2_0.group(2);
            if (com.yunke.guitask.action.a.b.contains(v11_3)) {
                java.util.regex.MatchResult v2_6 = new java.util.LinkedHashMap();
                String v5_4 = java.util.regex.Pattern.compile("(\\w+)\\s*=\\s*[\'\"]([^\'\"]+)[\'\"]").matcher(v0_9);
                while (v5_4.find()) {
                    String v6_4 = v5_4.group(1);
                    boolean v7_1 = v5_4.group(2);
                    java.util.regex.Matcher v8_2 = java.util.regex.Pattern.compile("<point>([^<]+)</point>").matcher(v7_1);
                    if (v8_2.find()) {
                        boolean v7_3 = v8_2.group(1);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "group(...)");
                        v7_1 = kotlin.text.StringsKt__StringsKt.T0(v7_3).toString();
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_4);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v7_1);
                    v2_6.put(v6_4, v7_1);
                }
                com.yunke.guitask.api.ParsedAction v0_11 = java.util.regex.Pattern.compile("(\\w+)\\s*=\\s*([^,)\'\"]+)").matcher(v0_9);
                while (v0_11.find()) {
                    String v5_8 = v0_11.group(1);
                    String v6_1 = v0_11.group(2);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "group(...)");
                    String v6_3 = kotlin.text.StringsKt__StringsKt.T0(v6_1).toString();
                    if (!v2_6.containsKey(v5_8)) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_8);
                        v2_6.put(v5_8, v6_3);
                    }
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(v11_3);
                return new com.yunke.guitask.api.ParsedAction(v11_3, v2_6);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final com.yunke.guitask.api.ParsedAction d(String p7)
    {
        com.yunke.guitask.api.ParsedAction v7_7 = java.util.regex.Pattern.compile("\\{[^}]*\"action\"[^}]*\\}", 32).matcher(p7);
        if (v7_7.find()) {
            com.yunke.guitask.api.ParsedAction v7_1 = v7_7.group();
            String v0_3 = java.util.regex.Pattern.compile("\"action\"\\s*:\\s*\"([^\"]+)\"").matcher(v7_1);
            if (v0_3.find()) {
                String v0_4 = v0_3.group(1);
                java.util.LinkedHashMap v2_1 = new java.util.LinkedHashMap();
                String v3_15 = java.util.regex.Pattern.compile("\"point\"\\s*:\\s*\"<point>([^<]+)</point>\"").matcher(v7_1);
                if (v3_15.find()) {
                    String v3_16 = v3_15.group(1);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_16, "group(...)");
                    v2_1.put("point", kotlin.text.StringsKt__StringsKt.T0(v3_16).toString());
                }
                String v3_21 = java.util.regex.Pattern.compile("\"start_box\"\\s*:\\s*\"<point>([^<]+)</point>\"").matcher(v7_1);
                if (v3_21.find()) {
                    String v3_22 = v3_21.group(1);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_22, "group(...)");
                    v2_1.put("start_box", kotlin.text.StringsKt__StringsKt.T0(v3_22).toString());
                }
                String v3_27 = java.util.regex.Pattern.compile("\"start_point\"\\s*:\\s*\"<point>([^<]+)</point>\"").matcher(v7_1);
                if (v3_27.find()) {
                    String v3_28 = v3_27.group(1);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_28, "group(...)");
                    v2_1.put("start_point", kotlin.text.StringsKt__StringsKt.T0(v3_28).toString());
                }
                String v3_33 = java.util.regex.Pattern.compile("\"end_point\"\\s*:\\s*\"<point>([^<]+)</point>\"").matcher(v7_1);
                if (v3_33.find()) {
                    String v3_34 = v3_33.group(1);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_34, "group(...)");
                    v2_1.put("end_point", kotlin.text.StringsKt__StringsKt.T0(v3_34).toString());
                }
                String v3_39 = java.util.regex.Pattern.compile("\"content\"\\s*:\\s*\"([^\"]+)\"").matcher(v7_1);
                if (v3_39.find()) {
                    String v3_0 = v3_39.group(1);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "group(...)");
                    v2_1.put("content", v3_0);
                }
                String v3_3 = java.util.regex.Pattern.compile("\"app_name\"\\s*:\\s*\"([^\"]+)\"").matcher(v7_1);
                if (v3_3.find()) {
                    String v3_4 = v3_3.group(1);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "group(...)");
                    v2_1.put("app_name", v3_4);
                }
                String v3_7 = java.util.regex.Pattern.compile("\"direction\"\\s*:\\s*\"([^\"]+)\"").matcher(v7_1);
                if (v3_7.find()) {
                    String v3_8 = v3_7.group(1);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "group(...)");
                    v2_1.put("direction", v3_8);
                }
                com.yunke.guitask.api.ParsedAction v7_2 = java.util.regex.Pattern.compile("\"distance\"\\s*:\\s*\"([^\"]+)\"").matcher(v7_1);
                if (v7_2.find()) {
                    com.yunke.guitask.api.ParsedAction v7_3 = v7_2.group(1);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "group(...)");
                    v2_1.put("distance", v7_3);
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
                return new com.yunke.guitask.api.ParsedAction(v0_4, v2_1);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final kotlin.Pair e(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pointStr");
        try {
            Integer v4_1 = new kotlin.text.Regex("\\s+").split(kotlin.text.StringsKt__StringsKt.T0(p4).toString(), 0);
        } catch (Exception) {
            return 0;
        }
        if (v4_1.size() < 2) {
            return 0;
        } else {
            return new kotlin.Pair(Integer.valueOf(Integer.parseInt(((String) v4_1.get(0)))), Integer.valueOf(Integer.parseInt(((String) v4_1.get(1)))));
        }
    }
}
