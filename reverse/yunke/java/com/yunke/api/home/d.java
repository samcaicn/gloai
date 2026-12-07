package com.yunke.api.home;
public final class d {
    public static final com.yunke.api.home.d a;

    static d()
    {
        com.yunke.api.home.d.a = new com.yunke.api.home.d();
        return;
    }

    private d()
    {
        return;
    }

    public final java.util.List a(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "words");
        java.util.List v4_2 = new java.util.ArrayList;
        v4_2(kotlin.collections.p.t(p5, 10));
        java.util.ArrayList v5_3 = p5.iterator();
        while (v5_3.hasNext()) {
            v4_2.add(kotlin.text.StringsKt__StringsKt.T0(((String) v5_3.next())).toString());
        }
        java.util.ArrayList v5_2 = new java.util.ArrayList();
        int v0_1 = v4_2.size();
        int v1 = 0;
        while (v1 < v0_1) {
            Object v2 = v4_2.get(v1);
            v1++;
            if (((String) v2).length() > 0) {
                v5_2.add(v2);
            }
        }
        return kotlin.collections.CollectionsKt___CollectionsKt.U(v5_2);
    }

    public final String b(String p4)
    {
        if ((p4 != null) && (p4.length() != 0)) {
            StringBuilder v0_1 = new StringBuilder(p4.length());
            int v3_2 = 0;
            while (v3_2 < p4.length()) {
                char v1_1 = p4.charAt(v3_2);
                if ((65281 > v1_1) || (v1_1 >= 65375)) {
                    if (v1_1 == 12288) {
                        v1_1 = 32;
                    }
                } else {
                    v1_1 = ((char) (v1_1 - 65248));
                }
                if (Character.isLetterOrDigit(v1_1)) {
                    v0_1.append(Character.toLowerCase(v1_1));
                }
                v3_2++;
            }
            int v3_0 = v0_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "toString(...)");
            return v3_0;
        } else {
            return "";
        }
    }

    public final java.util.List c(String p8)
    {
        if ((p8 != null) && (!kotlin.text.StringsKt__StringsKt.W(p8))) {
            char[] v2 = new char[1];
            v2[0] = 10;
            return this.a(kotlin.text.StringsKt__StringsKt.y0(p8, v2, 0, 0, 6, 0));
        } else {
            return kotlin.collections.o.j();
        }
    }

    public final String d(java.util.List p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "words");
        return kotlin.collections.CollectionsKt___CollectionsKt.k0(this.a(p11), "\n", 0, 0, 0, 0, 0, 62, 0);
    }

    public final boolean e(String p6, java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "ignoreWords");
        if (!p7.isEmpty()) {
            int v5_2 = this.b(p6);
            if (v5_2.length() != 0) {
                int v6_2 = new java.util.ArrayList(kotlin.collections.p.t(p7, 10));
                java.util.ArrayList v7_1 = p7.iterator();
                while (v7_1.hasNext()) {
                    v6_2.add(com.yunke.api.home.d.a.b(((String) v7_1.next())));
                }
                java.util.ArrayList v7_3 = new java.util.ArrayList();
                int v0_4 = v6_2.size();
                boolean v2_0 = 0;
                while (v2_0 < v0_4) {
                    int v3_1 = v6_2.get(v2_0);
                    v2_0++;
                    if (((String) v3_1).length() > 0) {
                        v7_3.add(v3_1);
                    }
                }
                if (!v7_3.isEmpty()) {
                    int v6_4 = v7_3.size();
                    int v0_6 = 0;
                    while (v0_6 < v6_4) {
                        boolean v2_1 = v7_3.get(v0_6);
                        v0_6++;
                        if (kotlin.text.StringsKt__StringsKt.K(v5_2, ((String) v2_1), 0, 2, 0)) {
                            return 1;
                        }
                    }
                    return 0;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
