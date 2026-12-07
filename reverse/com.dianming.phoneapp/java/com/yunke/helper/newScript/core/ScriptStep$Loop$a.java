package com.yunke.helper.newScript.core;
final class ScriptStep$Loop$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.newScript.core.ScriptStep$Loop$a a;

    static ScriptStep$Loop$a()
    {
        com.yunke.helper.newScript.core.ScriptStep$Loop$a.a = new com.yunke.helper.newScript.core.ScriptStep$Loop$a();
        return;
    }

    ScriptStep$Loop$a()
    {
        super(3);
        return;
    }

    public final String a(Object p2, int p3, Integer p4)
    {
        String v2_2;
        String v3_1 = (p3 + 1);
        String v2_0 = new StringBuilder;
        if (p4 == null) {
            v2_2 = v2_0();
            v2_2.append("处理第 ");
            v2_2.append(v3_1);
            v2_2.append(" 个");
        } else {
            v2_2 = v2_0();
            v2_2.append("处理 ");
            v2_2.append(v3_1);
            v2_2.append("/");
            v2_2.append(p4);
        }
        return v2_2.toString();
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(p1, ((Number) p2).intValue(), ((Integer) p3));
    }
}
