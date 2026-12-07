package com.yunke.helper.assistreply.context;
public final class ContextBuilder {
    public static final com.yunke.helper.assistreply.context.ContextBuilder a = None;
    public static final int b = 100;
    public static final int c;

    static ContextBuilder()
    {
        com.yunke.helper.assistreply.context.ContextBuilder.a = new com.yunke.helper.assistreply.context.ContextBuilder();
        return;
    }

    private ContextBuilder()
    {
        return;
    }

    public final com.yunke.helper.assistreply.context.AiContext a(String p11, com.yunke.helper.assistreply.context.SessionContext p12, com.yunke.helper.assistreply.aggregate.GenerationTrigger p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "agentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "trigger");
        if (!p12.f().isEmpty()) {
            if (!p13.g().isEmpty()) {
                java.util.Iterator v12_3 = p13.g();
                if ((v12_3 == null) || (!v12_3.isEmpty())) {
                    java.util.Iterator v12_4 = v12_3.iterator();
                    while (v12_4.hasNext()) {
                        boolean v1_4 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v12_4.next()).j();
                        if ((v1_4) && (!kotlin.text.StringsKt.isBlank(v1_4))) {
                            return new com.yunke.helper.assistreply.context.AiContext(0, kotlin.collections.CollectionsKt.emptyList(), kotlin.collections.CollectionsKt.emptyList(), p11, p13.g(), p13.j(), 100);
                        }
                    }
                }
                return 0;
            }
            return new com.yunke.helper.assistreply.context.AiContext(0, kotlin.collections.CollectionsKt.emptyList(), kotlin.collections.CollectionsKt.emptyList(), p11, p13.g(), p13.j(), 100);
        } else {
            return 0;
        }
    }
}
