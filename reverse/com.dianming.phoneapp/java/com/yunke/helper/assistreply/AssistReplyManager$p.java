package com.yunke.helper.assistreply;
final class AssistReplyManager$p extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.assistreply.AssistReplyManager$p a;

    static AssistReplyManager$p()
    {
        com.yunke.helper.assistreply.AssistReplyManager$p.a = new com.yunke.helper.assistreply.AssistReplyManager$p();
        return;
    }

    AssistReplyManager$p()
    {
        super(1);
        return;
    }

    public final CharSequence a(com.yunke.helper.accessibility.chatdetect.VisibleMessage p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        String v0_2 = p4.m();
        String v4_2 = p4.j();
        if (v4_2 == null) {
            v4_2 = "（空）";
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("  [turn] ");
        v1_1.append(v0_2);
        v1_1.append(" ");
        v1_1.append(v4_2);
        return v1_1.toString();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) p1));
    }
}
