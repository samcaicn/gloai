package com.yunke.helper.newScript.core;
final class ScriptStep$Loop$Companion$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic java.util.List a;

    ScriptStep$Loop$Companion$a(java.util.List p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final String a(Object p2, int p3, Integer p4)
    {
        String v2_2;
        String v3_1 = (p3 + 1);
        if (p4 == null) {
            v2_2 = this.a.size();
        } else {
            v2_2 = p4.intValue();
        }
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append("处理 ");
        v4_2.append(v3_1);
        v4_2.append("/");
        v4_2.append(v2_2);
        return v4_2.toString();
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(p1, ((Number) p2).intValue(), ((Integer) p3));
    }
}
