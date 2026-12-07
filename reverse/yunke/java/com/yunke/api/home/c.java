package com.yunke.api.home;
public final class c {
    public static final com.yunke.api.home.c a;

    static c()
    {
        com.yunke.api.home.c.a = new com.yunke.api.home.c();
        return;
    }

    private c()
    {
        return;
    }

    public final java.util.List a(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "nicknames");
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

    public final java.util.List b(String p8)
    {
        if ((p8 != null) && (!kotlin.text.StringsKt__StringsKt.W(p8))) {
            char[] v2 = new char[1];
            v2[0] = 10;
            return this.a(kotlin.text.StringsKt__StringsKt.y0(p8, v2, 0, 0, 6, 0));
        } else {
            return kotlin.collections.o.j();
        }
    }

    public final String c(java.util.List p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "nicknames");
        return kotlin.collections.CollectionsKt___CollectionsKt.k0(this.a(p11), "\n", 0, 0, 0, 0, 0, 62, 0);
    }

    public final boolean d(String p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "ignoreList");
        int v3_1 = 0;
        if ((p4 != null) && (!kotlin.text.StringsKt__StringsKt.W(p4))) {
            if (!p5.isEmpty()) {
                String v4_2 = kotlin.text.StringsKt__StringsKt.T0(p4).toString();
                String v0_4 = kotlin.text.StringsKt__StringsKt.T0(kotlin.text.StringsKt__StringsKt.m0(kotlin.text.StringsKt__StringsKt.m0(v4_2, "* "), "*")).toString();
                if (v0_4.length() != 0) {
                    if (!p5.isEmpty()) {
                        java.util.Iterator v5_1 = p5.iterator();
                        while (v5_1.hasNext()) {
                            boolean v1_5 = ((String) v5_1.next());
                            if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_5, v0_4)) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_5, v4_2))) {
                                v3_1 = 1;
                                break;
                            }
                        }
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
        return v3_1;
    }
}
