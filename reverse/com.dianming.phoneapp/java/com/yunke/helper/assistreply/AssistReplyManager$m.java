package com.yunke.helper.assistreply;
final class AssistReplyManager$m extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.assistreply.AssistReplyManager$m a;

    static AssistReplyManager$m()
    {
        com.yunke.helper.assistreply.AssistReplyManager$m.a = new com.yunke.helper.assistreply.AssistReplyManager$m();
        return;
    }

    AssistReplyManager$m()
    {
        super(1);
        return;
    }

    public final void a(com.yunke.helper.assistreply.aggregate.GenerationTrigger p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "trigger");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k(), 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$m$a(p8, 0), 3, 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.assistreply.aggregate.GenerationTrigger) p1));
        return kotlin.Unit.INSTANCE;
    }
}
