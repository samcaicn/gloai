package com.yunke.helper.assistreply;
final class AssistReplyManager$o extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.assistreply.AssistReplyManager$o a;

    static AssistReplyManager$o()
    {
        com.yunke.helper.assistreply.AssistReplyManager$o.a = new com.yunke.helper.assistreply.AssistReplyManager$o();
        return;
    }

    AssistReplyManager$o()
    {
        super(1);
        return;
    }

    public final CharSequence a(com.yunke.helper.accessibility.chatdetect.VisibleMessage p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "m");
        String v3_2 = p3.j();
        if (v3_2 == null) {
            v3_2 = "（空）";
        }
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("  [basis] ");
        v0_2.append(v3_2);
        return v0_2.toString();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) p1));
    }
}
