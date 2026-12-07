package com.yunke.live.interaction;
public final class e {
    public static final com.yunke.live.interaction.e a;

    static e()
    {
        com.yunke.live.interaction.e.a = new com.yunke.live.interaction.e();
        return;
    }

    private e()
    {
        return;
    }

    public final String a(String p12)
    {
        int v1_2 = kotlin.f.a(Character.valueOf(48), Character.valueOf(38646));
        kotlin.f.a(Character.valueOf(49), Character.valueOf(19968));
        kotlin.f.a(Character.valueOf(50), Character.valueOf(20108));
        kotlin.f.a(Character.valueOf(51), Character.valueOf(19977));
        kotlin.f.a(Character.valueOf(52), Character.valueOf(22235));
        kotlin.f.a(Character.valueOf(53), Character.valueOf(20116));
        kotlin.f.a(Character.valueOf(54), Character.valueOf(20845));
        kotlin.f.a(Character.valueOf(55), Character.valueOf(19971));
        kotlin.f.a(Character.valueOf(56), Character.valueOf(20843));
        String v11_22 = kotlin.collections.e0.j(new kotlin.Pair[] {v1_2, kotlin.f.a(Character.valueOf(57), Character.valueOf(20061))}));
        String v12_1 = kotlin.text.v.d1(p12, Math.min(p12.length(), 5));
        java.util.ArrayList v0_23 = new java.util.ArrayList(v12_1.length());
        int v1_1 = 0;
        while (v1_1 < v12_1.length()) {
            Character v2_1 = v12_1.charAt(v1_1);
            int v3_3 = ((Character) v11_22.get(Character.valueOf(v2_1)));
            if (v3_3 != 0) {
                v2_1 = v3_3.charValue();
            }
            v0_23.add(Character.valueOf(v2_1));
            v1_1++;
        }
        return kotlin.collections.CollectionsKt___CollectionsKt.k0(v0_23, "", 0, 0, 0, 0, 0, 62, 0);
    }

    public final String b(String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "nickname");
        String v0_4 = com.yunke.base.YKAppContext.Companion.getContext().getString(com.yunke.live.R$string.dm_default_nickname);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "getString(...)");
        if (!kotlin.text.StringsKt__StringsKt.W(p11)) {
            int v1_2 = new StringBuilder();
            String v2_0 = p11.length();
            int v3 = 0;
            int v4_0 = 0;
            while (v4_0 < v2_0) {
                int v5_1 = p11.charAt(v4_0);
                if ((19968 <= v5_1) && (v5_1 < 40870)) {
                    v1_2.append(v5_1);
                }
                v4_0++;
            }
            int v1_3 = v1_2.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "toString(...)");
            if (v1_3.length() <= 0) {
                int v1_5 = new StringBuilder();
                int v4_2 = p11.length();
                int v5_0 = 0;
                while (v5_0 < v4_2) {
                    char v8 = p11.charAt(v5_0);
                    if (((97 <= v8) && (v8 < 123)) || (((65 <= v8) && (v8 < 91)) || (((48 <= v8) && (v8 < 58)) || ((v8 == 95) || (v8 == 45))))) {
                        v1_5.append(v8);
                    }
                    v5_0++;
                }
                String v11_1 = v1_5.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "toString(...)");
                if (v11_1.length() == 0) {
                    return v0_4;
                }
                while (v3 < v11_1.length()) {
                    int v1_8 = v11_1.charAt(v3);
                    if ((48 > v1_8) || (v1_8 >= 58)) {
                        if (v11_1.length() > 3) {
                            v11_1 = kotlin.text.v.d1(v11_1, 3);
                        }
                        String v10_3 = new StringBuilder;
                        v10_3();
                        v10_3.append(v0_4);
                        v10_3.append(" ");
                        v10_3.append(v11_1);
                        return v10_3.toString();
                    } else {
                        v3++;
                    }
                }
                return this.a(v11_1);
            } else {
                if (v1_3.length() <= 5) {
                    return v1_3;
                } else {
                    return kotlin.text.v.d1(v1_3, 5);
                }
            }
        }
        return v0_4;
    }
}
