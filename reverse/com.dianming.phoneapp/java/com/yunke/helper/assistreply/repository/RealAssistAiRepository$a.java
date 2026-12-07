package com.yunke.helper.assistreply.repository;
final class RealAssistAiRepository$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.assistreply.repository.RealAssistAiRepository$a a;

    static RealAssistAiRepository$a()
    {
        com.yunke.helper.assistreply.repository.RealAssistAiRepository$a.a = new com.yunke.helper.assistreply.repository.RealAssistAiRepository$a();
        return;
    }

    RealAssistAiRepository$a()
    {
        super(1);
        return;
    }

    public final CharSequence a(kotlin.Pair p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        String v0_1 = p3.getFirst();
        String v3_2 = p3.getSecond();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_1);
        v1_1.append("=");
        v1_1.append(v3_2);
        return v1_1.toString();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((kotlin.Pair) p1));
    }
}
